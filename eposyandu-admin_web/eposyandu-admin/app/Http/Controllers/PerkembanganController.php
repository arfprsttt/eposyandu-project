<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Perkembangan;
use App\Models\Anak;
use Illuminate\Support\Facades\Log;

class PerkembanganController extends Controller
{
    //
    // Metode untuk menampilkan halaman dengan dropdown dan tabel
    public function index()
    {
        // Ambil semua data anak
        $anakList = Anak::all();
        return view('admin.perkembangan.view', compact('anakList'));
    }

    // public function show($id)
    // {
    //     $data = Perkembangan::where('anaks_id', $id)->get(); // Ganti sesuai kebutuhan
    //     return response()->json(['data' => $data]);
    // }

    public function getPerkembanganByChild($anakId)
    {
        // Ambil data perkembangan dengan join tabel anak
        $perkembangan = Perkembangan::with('anak')
            ->where('anaks_id', $anakId)
            ->get();

        return response()->json($perkembangan, 200);
    }
    
    public function create()
    {
        $anakList = Anak::all();
        return view('admin.perkembangan.create', compact('anakList'));
    }

    public function store(Request $request) {
        try {
            // Validasi inputan
            $validated = $request->validate([
                'anaks_id' => 'required|exists:anaks,anaks_id',
                'usia' => 'required|integer|min:0|max:60',
                'tanggal_perkembangan' => 'required|date_format:Y-m-d',
                'berat_perkembangan' => 'required|numeric|min:0|max:100',
                'tinggi_perkembangan' => 'required|numeric|min:1|max:200',
                'kepala_perkembangan' => 'required|numeric|min:0|max:60',
            ]);
    
            // Temukan data anak berdasarkan ID
            $anak = Anak::findOrFail($validated['anaks_id']);
            
            // Simpan data ke tabel perkembangan
            $perkembangan = Perkembangan::create([
                'anaks_id' => $validated['anaks_id'],
                'usia' => $validated['usia'],
                'tanggal_perkembangan' => $validated['tanggal_perkembangan'],
                'berat_perkembangan' => $validated['berat_perkembangan'],
                'tinggi_perkembangan' => $validated['tinggi_perkembangan'],
                'kepala_perkembangan' => $validated['kepala_perkembangan'],
                'status_stunting' => $this->checkStuntingStatus($this->calculateZScore($validated['tinggi_perkembangan'], $this->getMedianHeight($validated['usia'], $anak->jenis_kelamin), $this->getStandardDeviation($validated['usia'], $anak->jenis_kelamin))),
            ]);
    
            // Redirect dengan modal pesan sukses dan anchor
            return redirect()->route('admin.perkembangan', ['anaks_id' => $perkembangan->anaks_id])
                ->with('success', 'Data perkembangan berhasil disimpan.')
                ->withInput();
    
        } catch (\Illuminate\Validation\ValidationException $e) {
            return redirect()->back()->withErrors($e->validator->errors());
        } catch (\Exception $e) {
            \Log::error('Gagal menyimpan data perkembangan', ['error' => $e->getMessage()]);
            return redirect()->back()->withErrors('Terjadi kesalahan saat menyimpan data: ' . $e->getMessage());
        }
    }

    public function calculateZScore($actualHeight, $medianHeight, $sd)
    {
        // Cek pembagian dengan nol
        if ($sd == 0) {
            throw new \InvalidArgumentException('Standar deviasi tidak boleh kosong.');
        }

        return ($actualHeight - $medianHeight) / $sd;
    }

    public function checkStuntingStatus($zScore)
    {
        if ($zScore < -3) {
            return 'Stunting Berat (Silahkan Konsultasikan dengan dokter atau ahli gizi di Puskesmas Terdekat)';
        } elseif ($zScore >= -3 && $zScore < -2) {
            return 'Stunting (Silahkan Kunjungi Puskesmas Terdekat)';
        } elseif ($zScore >= -2 && $zScore <= 2) {
            return 'Normal (Tinggi badan anak sesuai dengan usianya)';
        } else {
            return 'Tinggi (Tinggi badan anak lebih dari yang sesuai dengan usianya)';
        }
    }

    private function getMedianHeight($usiaBulan, $gender)
    {
        // Nilai median tinggi badan berdasarkan usia dan gender
        $medianHeights = [
            'Laki-laki' => [
                0 => 49.9, 1 => 54.7, 2 => 58.4, 3 => 61.4, 4 => 63.9, 
                5 => 65.9, 6 => 67.6, 7 => 69.2, 8 => 70.6, 9 => 72.0,
                10 => 73.3, 11 => 74.5, 12 => 75.7, 13 => 76.9, 14 => 77.9,
                15 => 79.0, 16 => 80.0, 17 => 80.9, 18 => 81.8, 19 => 82.7,
                20 => 83.6, 21 => 84.4, 22 => 85.1, 23 => 85.9, 24 => 86.6,
                36 => 95.1, 48 => 102.7, 60 => 109.2, 72 => 115.3, 84 => 120.8,
                96 => 125.7, 108 => 130.3, 120 => 134.7
            ],
            'Perempuan' => [
                0 => 49.1, 1 => 53.7, 2 => 57.1, 3 => 59.8, 4 => 62.1,
                5 => 64.0, 6 => 65.7, 7 => 67.3, 8 => 68.7, 9 => 70.1,
                10 => 71.5, 11 => 72.8, 12 => 74.0, 13 => 75.2, 14 => 76.4,
                15 => 77.5, 16 => 78.6, 17 => 79.7, 18 => 80.7, 19 => 81.7,
                20 => 82.7, 21 => 83.6, 22 => 84.5, 23 => 85.4, 24 => 86.2,
                36 => 94.5, 48 => 101.7, 60 => 108.2, 72 => 114.0, 84 => 119.1,
                96 => 123.6, 108 => 127.7, 120 => 131.5
            ]
        ];        

        // Kembalikan nilai median berdasarkan usia dan gender
        return $medianHeights[$gender][$usiaBulan] ?? null;
    }

    private function getStandardDeviation($usiaBulan, $gender)
    {
        // Nilai standar deviasi berdasarkan usia dan gender
        $standardDeviations = [
            'Laki-laki' => [
                0 => 1.8, 1 => 1.8, 2 => 1.8, 3 => 1.8, 4 => 1.7, 
                5 => 1.7, 6 => 1.7, 7 => 1.7, 8 => 1.6, 9 => 1.6,
                10 => 1.6, 11 => 1.6, 12 => 1.6, 13 => 1.6, 14 => 1.6,
                15 => 1.5, 16 => 1.5, 17 => 1.5, 18 => 1.5, 19 => 1.5,
                20 => 1.5, 21 => 1.5, 22 => 1.5, 23 => 1.5, 24 => 1.5,
                25 => 1.5, 26 => 1.4, 27 => 1.4, 28 => 1.4, 29 => 1.4,
                30 => 1.4, 31 => 1.4, 32 => 1.4, 33 => 1.4, 34 => 1.4,
                35 => 1.4, 36 => 1.3, 37 => 1.3, 38 => 1.3, 39 => 1.3,
                40 => 1.3, 41 => 1.3, 42 => 1.3, 43 => 1.3, 44 => 1.3,
                45 => 1.2, 46 => 1.2, 47 => 1.2, 48 => 1.2, 49 => 1.2,
                50 => 1.2, 51 => 1.2, 52 => 1.2, 53 => 1.2, 54 => 1.1,
                55 => 1.1, 56 => 1.1, 57 => 1.1, 58 => 1.1, 59 => 1.1,
                60 => 1.0, 61 => 1.0, 62 => 1.0, 63 => 1.0, 64 => 1.0,
                65 => 1.0, 66 => 1.0, 67 => 1.0, 68 => 1.0, 69 => 1.0,
                70 => 1.0, 71 => 1.0, 72 => 0.9, 73 => 0.9, 74 => 0.9,
                75 => 0.9, 76 => 0.9, 77 => 0.9, 78 => 0.9, 79 => 0.9,
                80 => 0.9, 81 => 0.9, 82 => 0.9, 83 => 0.9, 84 => 0.8,
                85 => 0.8, 86 => 0.8, 87 => 0.8, 88 => 0.8, 89 => 0.8,
                90 => 0.8, 91 => 0.8, 92 => 0.8, 93 => 0.8, 94 => 0.8,
                95 => 0.8, 96 => 0.8, 97 => 0.8, 98 => 0.8, 99 => 0.8,
                100 => 0.8, 101 => 0.8, 102 => 0.8, 103 => 0.8, 104 => 0.8,
                105 => 0.8, 106 => 0.8, 107 => 0.8, 108 => 0.8, 109 => 0.8,
                110 => 0.8, 111 => 0.8, 112 => 0.8, 113 => 0.8, 114 => 0.8,
                115 => 0.8, 116 => 0.8, 117 => 0.8, 118 => 0.8, 119 => 0.8,
                120 => 0.8
            ],
            'Perempuan' => [
                0 => 1.8, 1 => 1.8, 2 => 1.7, 3 => 1.7, 4 => 1.7,
                5 => 1.7, 6 => 1.7, 7 => 1.6, 8 => 1.6, 9 => 1.6,
                10 => 1.6, 11 => 1.6, 12 => 1.6, 13 => 1.5, 14 => 1.5,
                15 => 1.5, 16 => 1.5, 17 => 1.5, 18 => 1.5, 19 => 1.5,
                20 => 1.4, 21 => 1.4, 22 => 1.4, 23 => 1.4, 24 => 1.4,
                25 => 1.4, 26 => 1.4, 27 => 1.4, 28 => 1.4, 29 => 1.4,
                30 => 1.4, 31 => 1.4, 32 => 1.4, 33 => 1.4, 34 => 1.4,
                35 => 1.4, 36 => 1.3, 37 => 1.3, 38 => 1.3, 39 => 1.3,
                40 => 1.3, 41 => 1.3, 42 => 1.3, 43 => 1.3, 44 => 1.3,
                45 => 1.2, 46 => 1.2, 47 => 1.2, 48 => 1.1, 49 => 1.1,
                50 => 1.1, 51 => 1.1, 52 => 1.1, 53 => 1.1, 54 => 1.1,
                55 => 1.1, 56 => 1.1, 57 => 1.1, 58 => 1.1, 59 => 1.1,
                60 => 1.0, 61 => 1.0, 62 => 1.0, 63 => 1.0, 64 => 1.0,
                65 => 1.0, 66 => 1.0, 67 => 1.0, 68 => 1.0, 69 => 1.0,
                70 => 1.0, 71 => 1.0, 72 => 0.9, 73 => 0.9, 74 => 0.9,
                75 => 0.9, 76 => 0.9, 77 => 0.9, 78 => 0.9, 79 => 0.9,
                80 => 0.9, 81 => 0.9, 82 => 0.9, 83 => 0.9, 84 => 0.8,
                85 => 0.8, 86 => 0.8, 87 => 0.8, 88 => 0.8, 89 => 0.8,
                90 => 0.8, 91 => 0.8, 92 => 0.8, 93 => 0.8, 94 => 0.8,
                95 => 0.8, 96 => 0.8, 97 => 0.8, 98 => 0.8, 99 => 0.8,
                100 => 0.8, 101 => 0.8, 102 => 0.8, 103 => 0.8, 104 => 0.8,
                105 => 0.8, 106 => 0.8, 107 => 0.8, 108 => 0.8, 109 => 0.8,
                110 => 0.8, 111 => 0.8, 112 => 0.8, 113 => 0.8, 114 => 0.8,
                115 => 0.8, 116 => 0.8, 117 => 0.8, 118 => 0.8, 119 => 0.8,
                120 => 0.6
            ]
        ];        
        return $standardDeviations[$gender][$usiaBulan] ?? null;
    }


    public function fetchDevelopmentByChild(Request $request, $anakId)
    {
        try {
            // Cek apakah user yang meminta adalah pemilik anak tersebut
            $user = $request->user();
            $child = Anak::where('anaks_id', $anakId)->where('users_id', $user->users_id)->first();

            if (!$child) {
                return response()->json([
                    'success' => false,
                    'message' => 'Child not found or you do not have access to this data'
                ], 403);
            }

            $developments = Perkembangan::where('anaks_id', $anakId)->get();

            if ($developments->isEmpty()) {
                return response()->json([
                    'success' => false,
                    'message' => 'No development data found'
                ], 404);
            }

            // Ambil catatan perkembangan terbaru
            $latestDevelopment = Perkembangan::where('anaks_id', $anakId)
            ->orderBy('tanggal_perkembangan', 'desc')
            ->first();

            return response()->json([
                'success' => true,
                'data' => [
                    'child' => [
                        'nama_anak' => $child->nama_anak,
                        'tanggal_lahir' => $child->tanggal_lahir,
                        'status_stunting' => $latestDevelopment ? $latestDevelopment->status_stunting : 'Unknown',
                    ],
                    'developments' => $developments->isEmpty() ? [] : $developments
                ]
            ], 200);
        } catch (\Exception $e) {
            return response()->json([
                'success' => false,
                'message' => 'Error fetching development data: ' . $e->getMessage()
            ], 500);
        }
    }

    public function edit($perkembangans_id)
    {
        $perkembangan = Perkembangan::findOrFail($perkembangans_id);
        return view('admin.perkembangan.edit', compact('perkembangan'));
    }

    public function update(Request $request, $id)
{
    try {
        // Validasi inputan
        $validated = $request->validate([
            'anaks_id' => 'required|exists:anaks,anaks_id',
            'usia' => 'required|integer|min:0|max:60',
            'tanggal_perkembangan' => 'required|date_format:Y-m-d',
            'berat_perkembangan' => 'required|numeric|min:0|max:100',
            'tinggi_perkembangan' => 'required|numeric|min:1|max:200',
            'kepala_perkembangan' => 'required|numeric|min:0|max:60',
        ]);

        // Cek apakah data anak dan perkembangan ditemukan
        $perkembangan = Perkembangan::findOrFail($id);
        $anak = Anak::findOrFail($validated['anaks_id']);

        // Cek data sebelum update
        \Log::info('Data sebelum update:', $perkembangan->toArray());

        // Simpan data ke tabel perkembangan
        $perkembangan->update([
            'anaks_id' => $validated['anaks_id'],
            'usia' => $validated['usia'],
            'tanggal_perkembangan' => $validated['tanggal_perkembangan'],
            'berat_perkembangan' => $validated['berat_perkembangan'],
            'tinggi_perkembangan' => $validated['tinggi_perkembangan'],
            'kepala_perkembangan' => $validated['kepala_perkembangan'],
            'status_stunting' => $this->checkStuntingStatus(
                $this->calculateZScore($validated['tinggi_perkembangan'], $this->getMedianHeight($validated['usia'], $anak->jenis_kelamin), $this->getStandardDeviation($validated['usia'], $anak->jenis_kelamin))
            ),
        ]);

        // Cek data setelah update
        \Log::info('Data setelah update:', $perkembangan->toArray());

        return redirect()->route('admin.perkembangan', ['anaks_id' => $perkembangan->anaks_id])
            ->with('success', 'Data perkembangan berhasil diperbarui.')
            ->withInput();

    } catch (\Illuminate\Validation\ValidationException $e) {
        return redirect()->back()->withErrors($e->validator->errors());
    } catch (\Exception $e) {
        \Log::error('Gagal memperbarui data perkembangan', ['error' => $e->getMessage()]);
        return redirect()->back()->withErrors('Terjadi kesalahan saat memperbarui data: ' . $e->getMessage());
    }
}


    public function destroy($id)
    {
        try {
            // Cari data berdasarkan ID
            $perkembangan = Perkembangan::findOrFail($id);

            // Hapus data
            $perkembangan->delete();

            // Kembalikan respons sukses
            return response()->json([
                'success' => true,
                'message' => 'Data perkembangan berhasil dihapus.'
            ], 200);

        } catch (\Exception $e) {
            // Jika terjadi error, kembalikan respons error
            return response()->json([
                'success' => false,
                'message' => 'Terjadi kesalahan saat menghapus data perkembangan.'
            ], 500);
        }
    }

}
