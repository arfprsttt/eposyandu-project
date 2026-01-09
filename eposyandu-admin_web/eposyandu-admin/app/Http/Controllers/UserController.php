<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use Illuminate\Support\Str;
use App\Http\Controllers\Controller;
use App\Models\User;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Log;
use Illuminate\Validation\ValidationException;
use App\Http\Controller\Exception;
use Illuminate\Support\Facades\Hash;
use Illuminate\Support\Facades\Validator;
use Carbon\Carbon;


class UserController extends Controller
{
    //
    public function index()
    {
        $users = User::all(); // Mendapatkan semua data user dari database
        return view('admin.ibu.view', ['users' => $users]); // Mengirimkan data user ke view
    }

    public function registerUser(Request $request)
    {
        $request->validate([
            'nama_user' => 'required|string|max:255',
            'email' => 'required|string|email|max:255|unique:users',
            'password' => 'required|string|min:6',
            'tanggal_lahir' => 'required|date',
            'hp' => 'required|string|max:15',
            'pekerjaan' => 'required|string|max:255',
            'alamat' => 'required|string|max:255',
        ]);

        try {
            $user = User::create([
                'nama_user' => $request->nama_user,
                'email' => $request->email,
                'password' => Hash::make($request->password),
                'tanggal_lahir' => $request->tanggal_lahir,
                'hp' => $request->hp,
                'pekerjaan' => $request->pekerjaan,
                'alamat' => $request->alamat,
            ]);

            return response()->json(['success' => true, 'data' => $user], 201);
        } catch (ValidationException $e) {
            Log::error('Validation Exception: ', $e->errors());
            return response()->json(['success' => false, 'data' => 'User sudah terdaftar dengan email tersebut'], 422);
        } catch (\Exception $e) {
            Log::error('Exception: ', ['message' => $e->getMessage()]);
            return response()->json(['success' => false, 'data' => $e->getMessage()], 500);
        }
    }

    public function loginUser(Request $request)
    {
        // Validasi input
        $validator = Validator::make($request->all(), [
            'email' => 'required|email',
            'password' => 'required|min:6',
        ]);
        
        if ($validator->fails()) {
            return response()->json([
                'success' => false,
                'message' => 'Email atau Password Salah',
                'errors' => $validator->errors()
            ], 422); // HTTP status 422 Unprocessable Entity
        }

        $credentials = $request->only('email', 'password');

        // Cek apakah opsi "remember me" dipilih
        $remember = $request->input('remember_token') === 'true'; 

        // Autentikasi pengguna
        if (Auth::attempt($credentials)) {
            $user = Auth::user();

            // Simpan atau hapus remember token berdasarkan opsi "remember me"
            if ($remember) {
                $user->remember_token = Str::random(60);
                $user->save();
            } 
            
            // Membuat token sederhana
            $token = $user->createToken('Personal Access Token')->plainTextToken;

            // Struktur response sesuai dengan ekspektasi aplikasi Android
            return response()->json([
                'success' => true,
                'message' => 'Login successful',
                'data' => [
                    'user' => $user,
                    'access_token' => $token,
                    'remember_token' => $remember ? $user->remember_token : null,
                ],
            ], 200); // HTTP status 200 OK
        }

        return response()->json([
            'success' => false,
            'message' => 'Email atau Password Salah',
            'data' => null
        ], 401); // HTTP status 401 Unauthorized
    }


    // public function logoutUser(Request $request)
    // {
    //     $request->user()->currentAccessToken()->delete();

    //     return response()->json([
    //         'status' => 'success',
    //         'message' => 'Logged out successfully'
    //     ], 200, [], JSON_UNESCAPED_UNICODE);
    // }
    
    public function getUser(Request $request)
    {
        // Ambil pengguna yang sedang login dari token yang diberikan
        $user = Auth::user();

        if ($user) {
            return response()->json([
                'success' => true,
                'data' => $user
            ], 200); // Status 200 OK
        } else {
            return response()->json([
                'success' => false,
                'message' => 'User not found'
            ], 404); // Status 404 Not Found
        }
    }

    public function fetchUserIdByEmail(Request $request)
    {
        $request->validate([
            'email' => 'required|email',
        ]);
    
        $email = $request->input('email');
        $user = User::where('email', $email)->first();
    
        if ($user) {
            return response()->json([
                'success' => true,
                'data' => [
                    'users_id' => $user->users_id,
                ],
            ]);
        } else {
            return response()->json([
                'success' => false,
                'message' => 'User not found',
            ], 404);
        }
    }

    public function updateUser(Request $request)
    {
        $user = Auth::user();

        // Validasi input, tanpa validasi email karena email tidak diubah
        $validator = Validator::make($request->all(), [
            'nama_user' => 'required|string|max:255',
            'tanggal_lahir' => 'required|date_format:d/m/Y',
            'hp' => 'required|string|max:15',
            'pekerjaan' => 'required|string|max:255',
            'alamat' => 'required|string|max:255',
        ]);

        if ($validator->fails()) {
            return response()->json([
                'success' => false,
                'message' => 'Validation Error.',
                'errors' => $validator->errors()
            ], 422);
        }

        // Konversi format tanggal ke format yang bisa diterima database (YYYY-MM-DD)
        $formattedTanggalLahir = Carbon::createFromFormat('d/m/Y', $request->input('tanggal_lahir'))->format('Y-m-d');

        $user->nama_user = $request->input('nama_user');
        $user->tanggal_lahir = $formattedTanggalLahir;
        $user->hp = $request->input('hp');
        $user->pekerjaan = $request->input('pekerjaan');
        $user->alamat = $request->input('alamat');
        $user->save();

        return response()->json([
            'success' => true,
            'message' => 'Profile updated successfully.',
            'data' => $user
        ], 200);
    }
}
