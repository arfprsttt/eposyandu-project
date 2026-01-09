<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Anak;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Validator;
use Carbon\Carbon;

class AnakController extends Controller
{
    public function index()
    {
        // Mengambil semua data anak beserta nama ibu
        $anaks = Anak::with('user')->get();
        
        return view('admin.anak.view', compact('anaks'));
    }
    // public function view()
    // {
    //     // Mengambil semua data anak beserta nama ibu
    //     $anaks = Anak::with('user')->get();
        
    //     return view('home', compact('anaks'));
    // }

    public function insertChild(Request $request)
    {
        // Validasi data input
        $validatedData = $request->validate([
            'nama_anak' => 'required|string|max:255',
            'tempat_lahir' => 'required|string|max:255',
            'tanggal_lahir' => 'required|date',
            'jenis_kelamin' => 'required|in:Laki-laki,Perempuan',
        ]);

        // Dapatkan user yang sedang login
        $user = Auth::user();

        // Buat data anak baru yang terkait dengan user yang sedang login
        $anaks = Anak::create([
            'users_id' => $user->users_id,
            'nama_anak' => $validatedData['nama_anak'],
            'tempat_lahir' => $validatedData['tempat_lahir'],
            'tanggal_lahir' => $validatedData['tanggal_lahir'],
            'jenis_kelamin' => $validatedData['jenis_kelamin'],
        ]);

        // Kembalikan response berhasil
        return response()->json([
            'success' => true,
            'message' => 'Data anak berhasil ditambahkan',
            'data' => $anaks,
        ], 201);
    }

    public function fetchChildrenByUser(Request $request)
    {
        // Ambil pengguna yang sedang login
        $user = Auth::user();

        // Ambil semua data anak yang terkait dengan pengguna tersebut
        $children = Anak::where('users_id', $user->users_id)->get();

        // Periksa apakah data anak ditemukan
        if ($children->isEmpty()) {
            return response()->json([
                'success' => false,
                'message' => 'No children data found for this user',
            ], 404);
        }

        return response()->json([
            'success' => true,
            'data' => $children,
        ], 200);
    }

    public function update(Request $request, $id)
    {
        // Validasi input, menggunakan format d/m/Y untuk tanggal lahir
        $validator = Validator::make($request->all(), [
            'nama_anak' => 'required|string|max:255',
            'tempat_lahir' => 'required|string|max:255',
            'tanggal_lahir' => 'required|date_format:d/m/Y',
            'jenis_kelamin' => 'required|string|in:Laki-laki,Perempuan',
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

        // Temukan data anak berdasarkan ID dan update
        $child = Anak::findOrFail($id);
        $child->nama_anak = $request->input('nama_anak');
        $child->tempat_lahir = $request->input('tempat_lahir');
        $child->tanggal_lahir = $formattedTanggalLahir;
        $child->jenis_kelamin = $request->input('jenis_kelamin');
        $child->save();

        return response()->json([
            'success' => true,
            'message' => 'Child data updated successfully',
            'data' => $child
        ], 200);
    }

    public function destroy($id)
    {
        // Temukan data anak berdasarkan ID
        $child = Anak::findOrFail($id);

        // Hapus data anak
        $child->delete();

        return response()->json([
            'success' => true,
            'message' => 'Child data deleted successfully'
        ], 200);
    }
}
