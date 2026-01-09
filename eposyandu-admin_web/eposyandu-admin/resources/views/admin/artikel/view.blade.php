@extends('layouts.admin')
@section('content')
<div class="pagetitle">
      <h1>Data Artikel</h1>
      <nav>
        <ol class="breadcrumb">
          <li class="breadcrumb-item"><a href="{{ url('home') }}">Home</a></li>
          <li class="breadcrumb-item active">Data Artikel</li>
        </ol>
      </nav>

      <!-- Modal untuk Pesan Sukses -->
    @if(session('success'))
        <div class="modal fade" id="successModal" tabindex="-1" aria-labelledby="successModalLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="successModalLabel">Success</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                        {{ session('success') }}
                    </div>
                </div>
            </div>
        </div>
    @endif
    <!-- Section for Data Table -->
    <section class="section mt-4">
        <div class="row">
            <div class="col-lg-12">
                <div class="card">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <h5 class="card-title">Data Artikel</h5>
                            <div>
                                <a href="{{ route('admin.kategori') }}" class="btn btn-primary btn-sm">
                                     Kategori
                                </a>
                                <a href="{{ route('admin.artikel.create') }}" class="btn btn-success btn-sm">
                                    <i class="bi bi-plus"></i> Tambah Artikel
                                </a>
                            </div>
                        </div>

                        <!-- Table with stripped rows -->
                        <table class="table stripped" id="artikelTable">
                            <thead>
                                <tr>
                                    <th>Judul Artikel</th>
                                    <th>Kategori</th>
                                    <th>Penulis</th>
                                    <th>Tanggal</th>
                                    <th>Gambar</th>
                                    <th>Isi Artikel</th>
                                    <th>#</th>
                                </tr>
                            </thead>
                            <tbody>
                                @foreach ($artikels as $artikel)
                                    <tr>
                                        <td>{{ Str::limit ($artikel->judul_artikel, 10) }}</td>
                                        <td>{{ $artikel->kategori->nama }}</td>
                                        <td>{{ $artikel->penulis }}</td>
                                        <td>{{ $artikel->tanggal_artikel }}</td>
                                        <td>{{ $artikel->image_url }}</td>
                                        <td>{{ Str::limit($artikel->deskripsi, 50) }}</td>
                                        <td>
                                            <a href="{{ route('admin.artikel.edit', $artikel->artikels_id) }}" class="btn btn-warning btn-sm me-2">Edit</a>
                                            <form action="{{ route('admin.artikel.destroy', $artikel->artikels_id) }}" method="POST" style="display:inline;">
                                                @csrf
                                                @method('DELETE')
                                                <button type="submit" class="btn btn-danger btn-sm">Hapus</button>
                                            </form>
                                        </td>
                                    </tr>
                                @endforeach
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </section>  
</div>
@endsection

@section('scripts')
<script>
    document.addEventListener("DOMContentLoaded", function() {
        var successModal = new bootstrap.Modal(document.getElementById('successModal'));
        if (successModal) {
            successModal.show();

            setTimeout(function() {
                successModal.hide();
            }, 2000);
        }
    });
</script>
@endsection