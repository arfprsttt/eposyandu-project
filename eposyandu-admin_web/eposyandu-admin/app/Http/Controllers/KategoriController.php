<?php

namespace App\Http\Controllers;

use App\Models\Kategori;
use Illuminate\Http\Request;

class KategoriController extends Controller
{
    //
    public function index()
    {
        $kategori = Kategori::all();
        return view('admin.kategori.view', ['kategori' => $kategori]); 
    }
    public function create()
    {
        $kategori = Kategori::all();
        return view('admin.kategori.create', compact('kategori'));
    }
    public function edit(Kategori $kategori)
    {
        return view('admin.kategori.edit', compact('kategori'));
    }

    public function store(Request $request)
    {
        $request->validate([
            'nama' => 'required',
        ]);

        Kategori::create($request->all());

        return redirect()->route('admin.kategori')->with('success', 'Kategori berhasil dibuat.');
    }

    public function destroy(Kategori $kategori)
    {
        $kategori->delete();

        return redirect()->route('admin.kategori')->with('success', 'Kategori berhasil dihapus.');
    }

    public function update(Request $request, Kategori $kategori)
    {
        $request->validate([
            'nama' => 'required',
        ]);

        $kategori->update($request->all());

        return redirect()->route('admin.kategori')->with('success', 'Kategori berhasil diperbarui.');
    }

    // API
    public function getKategori()
    {
        $kategori = Kategori::all();
        return response()->json($kategori, 200);
    }

}
