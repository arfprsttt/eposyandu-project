@extends('layouts.admin')

@section('content')
<div class="pagetitle">
    <h1>Edit Artikel</h1>
    <nav>
        <ol class="breadcrumb">
            <li class="breadcrumb-item"><a href="{{ url('home') }}">Home</a></li>
            <li class="breadcrumb-item"><a href="{{ route('admin.artikel') }}">Data Artikel</a></li>
            <li class="breadcrumb-item active">Edit Artikel</li>
        </ol>
    </nav>

    <section class="section mt-4">
        <div class="row">
            <div class="col-lg-12">
                <div class="card">
                    <div class="card-body">
                        <h5 class="card-title">Form Edit Artikel</h5>

                        <form action="{{ route('admin.artikel.update', $artikel->artikels_id) }}" method="POST" enctype="multipart/form-data">
                            @csrf
                            @method('PUT')

                            <div class="mb-3">
                                <label for="judul_artikel" class="form-label">Judul Artikel</label>
                                <input type="text" class="form-control" id="judul_artikel" name="judul_artikel" value="{{ old('judul_artikel', $artikel->judul_artikel) }}" required>
                            </div>

                            <div class="mb-3">
                                <label for="kategori_id" class="form-label">Kategori</label>
                                <select class="form-select" id="kategoris_id" name="kategoris_id" required>
                                    <option value="" selected disabled>Pilih Kategori</option>
                                    @foreach($kategori as $kategori)
                                        <option value="{{ $kategori->kategoris_id }}" {{ old('kategori_id', $artikel->kategoris_id) == $kategori->kategoris_id ? 'selected' : '' }}>
                                            {{ $kategori->nama }}
                                        </option>
                                    @endforeach
                                </select>
                            </div>

                            <div class="mb-3">
                                <label for="penulis" class="form-label">Penulis</label>
                                <input type="text" class="form-control" id="penulis" name="penulis" value="{{ old('penulis', $artikel->penulis) }}" required>
                            </div>

                            <div class="mb-3">
                                <label for="tanggal_artikel" class="form-label">Tanggal Artikel</label>
                                <input type="date" class="form-control" id="tanggal_artikel" name="tanggal_artikel" value="{{ old('tanggal_artikel', $artikel->tanggal_artikel) }}" required>
                            </div>

                            <div class="mb-3">
                                <label for="image_url" class="form-label">Gambar Artikel</label>
                                <input type="file" class="form-control" id="image_url" name="image_url" accept="image/*">
                                @if($artikel->image_url)
                                    <img src="{{ asset('images/' . $artikel->image_url) }}" alt="{{ $artikel->judul_artikel }}" class="img-thumbnail mt-2" width="150">
                                @endif
                            </div>

                            <div class="mb-3">
                                <label for="deskripsi" class="form-label">Description</label>
                                <textarea class="form-control" id="deskripsi" name="deskripsi" rows="10" style="width: 100%;">{{ old('deskripsi', $artikel->deskripsi) }}</textarea>
                            </div>

                            <button type="submit" class="btn btn-primary">Perbarui Artikel</button>
                        </form>

                    </div>
                </div>
            </div>
        </div>
    </section>
</div>
@endsection

@section('scripts')
<script src="https://cdn.ckeditor.com/ckeditor5/39.0.0/classic/ckeditor.js"></script>
<script>
    ClassicEditor
        .create(document.querySelector('#deskripsi'))
        .catch(error => {
            console.error(error);
        });
</script>
@endsection
