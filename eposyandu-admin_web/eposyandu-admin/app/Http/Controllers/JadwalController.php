<?php

namespace App\Http\Controllers;

use App\Models\jadwal;
use Illuminate\Http\Request;

class JadwalController extends Controller
{
    //
    public function index()
    {
        $jadwals = Jadwal::all();
        return view('admin.jadwal.view', ['jadwals' => $jadwals]); 
    }
    public function create()
    {
        $jadwals = Jadwal::all();
        return view('admin.jadwal.create', compact('jadwals'));
    }
    public function edit(Jadwal $jadwal)
    {
        return view('admin.jadwal.edit', compact('jadwal'));
    }
    public function latestJadwal()
    {
        // Mengambil semua jadwal
        $jadwals = Jadwal::select('judul as title', 'tanggal_pemeriksaan as start', 'keterangan as description')->get();

        return response()->json([
            'success' => true,
            'data' => $jadwals
        ]);
    }

    public function update(Request $request, Jadwal $jadwal)
    {
        $request->validate([
            'judul' => 'required',
            'tanggal_pemeriksaan' => 'required|date',
            'lokasi' => 'required',
            'keterangan' => 'required',
        ]);

        $jadwal->update($request->all());

        return redirect()->route('admin.jadwal')->with('success', 'Jadwal Pemeriksaan berhasil diperbarui.');
    }

    public function store(Request $request)
    {
        $request->validate([
            'judul' => 'required',
            'tanggal_pemeriksaan' => 'required|date',
            'lokasi' => 'required',
            'keterangan' => 'required',
        ]);

        Jadwal::create($request->all());

        return redirect()->route('admin.jadwal')->with('success', 'Jadwal Pemeriksaan berhasil dibuat.');
    }

    public function destroy(Jadwal $jadwal)
    {
        $jadwal->delete();

        return redirect()->route('admin.jadwal')->with('success', 'Jadwal Pemeriksaan berhasil dihapus.');
    }

    public function latest()
    {
        $latestJadwal = Jadwal::orderBy('created_at', 'desc')->first();

        if (!$latestJadwal) {
            return response()->json(['success' => false, 'message' => 'No schedule found'], 404);
        }

        return response()->json(['success' => true, 'data' => $latestJadwal], 200);
    }

}
