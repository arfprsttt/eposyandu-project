<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Perkembangan;

class LaporanController extends Controller
{
    //
    public function index()
    {
        // Ambil daftar tanggal unik dari tabel perkembangan
        $tanggalList = Perkembangan::select('tanggal_perkembangan')->distinct()->get()->pluck('tanggal_perkembangan');

        return view('admin.laporan.view', compact('tanggalList'));
    }

    public function getPerkembanganByTanggal(Request $request)
    {
        // Mengambil data perkembangan dengan relasi ke tabel anak
        $perkembangan = Perkembangan::with('anak')
            ->where('tanggal_perkembangan', $request->tanggal_perkembangan)
            ->get();

        return response()->json($perkembangan);
    }

    public function getStuntingCountByDate(Request $request)
    {
        $tanggal_perkembangan = $request->input('tanggal_perkembangan');

        // Menghitung jumlah anak dengan status mengandung kata "Stunting"
        $jumlahStuntingBerat = Perkembangan::where('status_stunting', 'LIKE', '%Konsultasikan%')
            ->whereDate('tanggal_perkembangan', $tanggal_perkembangan)
            ->count();

            // Menghitung jumlah anak dengan status mengandung kata "Stunting"
        $jumlahStunting = Perkembangan::where('status_stunting', 'LIKE', '%Kunjungi Puskesmas Terdekat%')
            ->whereDate('tanggal_perkembangan', $tanggal_perkembangan)
            ->count();

        // Menghitung jumlah anak dengan status "Normal"
        $jumlahNormal = Perkembangan::where('status_stunting', 'LIKE', '%Tinggi badan anak sesuai dengan usianya%')
            ->whereDate('tanggal_perkembangan', $tanggal_perkembangan)
            ->count();

        // Menghitung jumlah anak dengan status mengandung kata "Stunting"
        $jumlahTinggi = Perkembangan::where('status_stunting', 'LIKE', '%Tinggi badan anak lebih dari yang sesuai dengan usianya%')
            ->whereDate('tanggal_perkembangan', $tanggal_perkembangan)
            ->count();

        return response()->json([
            'jumlah_stunting' => $jumlahStunting,
            'jumlah_normal' => $jumlahNormal,
            'jumlah_stunting_berat' => $jumlahStuntingBerat,
            'jumlah_tinggi' => $jumlahTinggi,
        ]);
    }

    public function getAnakByStatus(Request $request)
    {
        $tanggal_perkembangan = $request->input('tanggal_perkembangan');
        $status_stunting = $request->input('status_stunting');

        // Mengambil data perkembangan dengan relasi ke tabel anak
        $perkembangan = Perkembangan::with('anak')
            ->where('tanggal_perkembangan', $tanggal_perkembangan)
            ->when($status_stunting, function ($query) use ($status_stunting) {
                return $query->where('status_stunting', 'LIKE', '%' . $status_stunting . '%');
            })
            ->get();

        return response()->json($perkembangan);
    }
}
