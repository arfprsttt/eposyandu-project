<?php

namespace App\Http\Controllers;

use App\Models\Artikel;
use App\Models\Kategori;
use Illuminate\Http\Request;

class ArtikelController extends Controller
{
    //Web
    public function index()
    {
        $artikels = Artikel::with('kategori')->get();
        return view('admin.artikel.view', ['artikels' => $artikels]); 
    }

    public function create()
    {
        $kategoris = Kategori::all();
        return view('admin.artikel.create', compact('kategoris'));
    }

    public function store(Request $request)
    {
        $request->validate([
            'judul_artikel' => 'required|string|max:100',
            'penulis' => 'required|string|max:30',
            'tanggal_artikel' => 'required|date',
            'deskripsi' => 'required|string',
            'image_url' => 'nullable|image|mimes:jpeg,png,jpg,gif,svg|max:2048', // Validasi file gambar
            'kategoris_id' => 'required|exists:kategoris,kategoris_id',
        ]);

        $data = $request->all();

        // Cek apakah ada file gambar yang diunggah
        if ($request->hasFile('image_url')) {
            $fileName = time().'.'.$request->image_url->extension();
            $request->image_url->move(public_path('images'), $fileName); // Simpan gambar ke direktori public/images
            $data['image_url'] = $fileName; // Simpan nama file di database
        }

        Artikel::create($data); // Menyimpan data artikel ke database

        return redirect()->route('admin.artikel')->with('success', 'Artikel berhasil dibuat.');
    }

    public function edit($id)
    {
        $artikel = Artikel::findOrFail($id);
        $kategori = Kategori::all();
        return view('admin.artikel.edit', compact('artikel', 'kategori'));
    }

    public function update(Request $request, $id)
    {
        $request->validate([
            'judul_artikel' => 'required|string|max:100',
            'penulis' => 'required|string|max:30',
            'tanggal_artikel' => 'required|date',
            'deskripsi' => 'required|string',
            'image_url' => 'nullable|image|mimes:jpeg,png,jpg,gif,svg|max:2048',
            'kategoris_id' => 'required|exists:kategoris,kategoris_id',
        ]);

        $artikel = Artikel::findOrFail($id);
        $data = $request->all();

        // Cek apakah ada file gambar baru yang diunggah
        if ($request->hasFile('image_url')) {
            // Hapus gambar lama jika ada
            if ($artikel->image_url && file_exists(public_path('images/'.$artikel->image_url))) {
                unlink(public_path('images/'.$artikel->image_url));
            }

            $fileName = time().'.'.$request->image_url->extension();
            $request->image_url->move(public_path('images'), $fileName);
            $data['image_url'] = $fileName;
        }

        $artikel->update($data);

        return redirect()->route('admin.artikel')->with('success', 'Artikel berhasil diperbarui.');
    }

    // Menghapus artikel
    public function destroy($id)
    {
        $artikel = Artikel::findOrFail($id);

        // Hapus gambar jika ada
        if ($artikel->image_url && file_exists(public_path('images/'.$artikel->image_url))) {
            unlink(public_path('images/'.$artikel->image_url));
        }

        $artikel->delete();

        return redirect()->route('admin.artikel')->with('success', 'Artikel berhasil dihapus.');
    }


    // Api
    // Mengambil semua artikel
    public function getAllArtikel(Request $request) {
        return response()->json(Artikel::all(), 200);
    }

    // Mengambil artikel berdasarkan kategori
    public function getArtikelByKategori($kategoriId) {
        $artikel = Artikel::where('kategoris_id', $kategoriId)->get();

        if ($artikel->isEmpty()) {
            return response()->json(['message' => 'No articles found for this category'], 404);
        }

        return response()->json($artikel, 200);
    }

    public function getArtikelById($id)
    {
        // Mengambil artikel beserta relasi kategori berdasarkan ID artikel
        $artikel = Artikel::with('kategori')->find($id);

        if ($artikel) {
            return response()->json($artikel, 200);
        } else {
            return response()->json(['message' => 'Artikel tidak ditemukan'], 404);
        }
    }
}
