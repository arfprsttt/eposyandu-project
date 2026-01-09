<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\CatatanPerkembanganMotorik;
use Illuminate\Support\Facades\Auth;
use App\Models\Anak;
use Illuminate\Support\Facades\Log;

class CatatanMotorikController extends Controller
{
    public function insertCatatan(Request $request)
    {
        try {
            $request->validate([
                'anaks_id' => 'required|exists:anaks,anaks_id',
                'tanggal_catatan' => 'required|date',
                'catatan' => 'required|string'
            ]);
    
            // Buat catatan baru menggunakan model
            $catatan = new CatatanPerkembanganMotorik();
            $catatan->anaks_id = $request->input('anaks_id'); // Mengisi foreign key
            $catatan->tanggal_catatan = $request->input('tanggal_catatan'); // Mengisi tanggal catatan
            $catatan->catatan = $request->input('catatan'); // Mengisi catatan
            $catatan->save(); // Simpan catatan ke database

            return response()->json([
                'success' => true,
                'message' => 'Catatan berhasil ditambahkan.',
                'data' => $catatan,
            ]);
        } catch (\Exception $e) {
            return response()->json([
                'success' => false,
                'message' => 'Terjadi kesalahan: ' . $e->getMessage(),
            ], 500);
        }
    }
    public function updateCatatan(Request $request, $id)
    {
        $request->validate([
            'tanggal_catatan' => 'required|date',
            'catatan' => 'required|string',
        ]);

        // Cari catatan berdasarkan ID
        $catatan = CatatanPerkembanganMotorik::find($id);

        if (!$catatan) {
            return response()->json([
                'success' => false,
                'message' => 'Catatan tidak ditemukan',
            ], 404);
        }

        // Update data catatan
        $catatan->tanggal_catatan = $request->input('tanggal_catatan');
        $catatan->catatan = $request->input('catatan');
        $catatan->save();

        return response()->json([
            'success' => true,
            'message' => 'Catatan berhasil diperbarui',
            'data' => $catatan,
        ], 200);
    }

    public function deleteCatatan($id)
    {
        try {
            $catatan = CatatanPerkembanganMotorik::find($id);

            if (!$catatan) {
                return response()->json([
                    'success' => false,
                    'message' => 'Catatan tidak ditemukan.',
                ], 404);
            }

            $catatan->delete();

            // Kembalikan respons sukses
            return response()->json([
                'success' => true,
                'message' => 'Catatan berhasil dihapus.',
            ], 200);

        } catch (\Exception $e) {
            // Log error dan kembalikan respons dengan status 500
            Log::error('Error saat menghapus catatan dengan ID: ' . $id . ' | Error: ' . $e->getMessage());

            return response()->json([
                'success' => false,
                'message' => 'Terjadi kesalahan saat menghapus catatan.',
            ], 500);
        }
    }


    public function getCatatanByAnak($anakId)
    {
        try {
            // Mencoba untuk mengambil catatan perkembangan motorik berdasarkan anak_id
            $catatan = CatatanPerkembanganMotorik::where('anaks_id', $anakId)->get();
    
            // Jika tidak ada catatan ditemukan
            if ($catatan->isEmpty()) {
                return response()->json([
                    'success' => false,
                    'message' => 'Tidak ada catatan untuk anak ini.'
                ]);
            }
    
            // Jika catatan ditemukan, kirim respons sukses dengan data
            return response()->json([
                'success' => true,
                'data' => $catatan
            ]);
    
        } catch (\Exception $e) {
            // Menangkap exception dan log error-nya
            Log::error('Error saat mengambil catatan untuk anak dengan ID: ' . $anakId . ' | Error: ' . $e->getMessage());
    
            // Mengirimkan respons error dengan status code 500 (Internal Server Error)
            return response()->json([
                'success' => false,
                'message' => 'Terjadi kesalahan saat mengambil catatan anak.',
            ], 500);
        }
    }
}
