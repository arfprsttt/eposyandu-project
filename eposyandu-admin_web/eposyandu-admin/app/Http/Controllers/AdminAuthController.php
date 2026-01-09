<?php

namespace App\Http\Controllers;

use App\Models\Admin;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Hash;
use Illuminate\Support\Str;
use Illuminate\Validation\ValidationException;
use App\Models\User;
use App\Models\Anak;

class AdminAuthController extends Controller
{
    //
    public function home()
    {
        $jumlahIbu = User::count();
        $jumlahAnak = Anak::count();
        $jumlahAdmin = Admin::count();

        $anaks = Anak::with('user')->get();

        return view ('home', compact('jumlahIbu', 'jumlahAnak', 'jumlahAdmin', 'anaks'));
    }

    public function showLoginForm()
    {
        return view('auth.login');
    }

    public function loginAdmin(Request $request)
    {
        // Validasi input
        $request->validate([
            'email' => 'required|email',
            'password' => 'required|min:6',
        ]);

        // Ambil email dan password dari request
        $credentials = $request->only('email', 'password');
        $remember = $request->has('remember');

        // Coba autentikasi user dengan kredensial yang diberikan
        if (Auth::guard('admin')->attempt($credentials, $remember)) {
            // Redirect ke halaman home jika login berhasil
            return redirect()->route('home')->with('success', 'Login successful');
        }

        // Jika autentikasi gagal, kembalikan ke halaman login dengan pesan error
        return redirect()->back()->withInput($request->only('email', 'remember'))->withErrors([
            'email' => 'Email or password is incorrect',
        ]);
    }

    public function showRegisterForm()
    {
        return view('auth.register');
    }

    public function register(Request $request)
    {
        $this->validate($request, [
            'nama' => 'required|string|max:30',
            'email' => 'required|string|email|max:30|unique:admins',
            'password' => 'required|string|min:6|confirmed',
            'nomor_telepon' => 'required|string|max:15', // Menambahkan validasi untuk nomor telepon
            'alamat' => 'required', // Menambahkan validasi untuk alamat
        ]);

        $admin = Admin::create([
            'nama' => $request->nama,
            'email' => $request->email,
            'password' => Hash::make($request->password),
            'nomor_telepon' => $request->nomor_telepon,
            'alamat' => $request->alamat,
        ]);

        Auth::guard('admin')->login($admin);

        return redirect()->route('auth.login')->with('success', 'Registrasi berhasil. Silakan login.');
    }


    public function index()
    {
        $admin = Auth::guard('admin')->user();
        return view('admin.profile.view', compact('admin'));
    }

    public function updateProfile(Request $request)
    {
        // Validasi input dari pengguna
        $request->validate([
            'nama_admin' => 'required|string|max:255',
            'hp_admin' => 'required|string|max:20',
            'alamat_admin' => 'required|string|max:1000',
        ]);

        // Ambil admin yang sedang login
        $admin = Auth::guard('admin')->user();

        // Perbarui data admin
        $admin->update([
            'nama' => $request->input('nama_admin'),
            'nomor_telepon' => $request->input('hp_admin'),
            'alamat' => $request->input('alamat_admin'),
        ]);

        // Redirect kembali dengan pesan sukses
        return redirect()->route('admin.profile')->with('success', 'Profil berhasil diperbarui.');
    }

    public function changePassword(Request $request)
    {
        // Validasi input dari pengguna
        $request->validate([
            'current_password' => 'required|string',
            'new_password' => 'required|string|min:6|confirmed',
        ]);

        $admin = Auth::guard('admin')->user();

        // Periksa apakah password saat ini benar
        if (!Hash::check($request->input('current_password'), $admin->password)) {
            return back()->withErrors([
                'current_password' => 'Password saat ini tidak cocok.',
            ]);
        }

        // Perbarui password
        $admin->password = Hash::make($request->input('new_password'));
        $admin->save();

        // Redirect kembali dengan pesan sukses
        return redirect()->route('admin.profile')->with('success', 'Password berhasil diperbarui.');
    }

    public function logout(Request $request)
    {
        // Mendapatkan user yang sedang login
        $user = Auth::guard('admin')->user();

        // Menghapus token "Remember Me" di tabel admin
        if ($user) {
            $user->remember_token = null;
            $user->save();
        }
        Auth::guard('admin')->logout();
        // Menghapus sesi dan token CSRF
        $request->session()->invalidate();
        $request->session()->regenerateToken();

        // Menghapus cookie "Remember Me" dengan cara mengatur kedaluwarsa ke waktu lampau
        $cookie = cookie()->forget('remember_token');  // Pastikan 'remember_token' adalah nama cookie yang benar

        return redirect()->route('auth.login')->withCookie($cookie);
    }
}
