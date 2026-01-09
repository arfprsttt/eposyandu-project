@extends('layouts.admin')
@section('content')
<div class="pagetitle">
      <h1>Data Kategori</h1>
      <nav>
        <ol class="breadcrumb">
          <li class="breadcrumb-item"><a href="{{ url('home') }}">Home</a></li>
          <li class="breadcrumb-item active">Data Kategori</li>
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
                            <h5 class="card-title">Data Kategori</h5>
                            <div>
                                <a href="{{ route('admin.kategori.create') }}" class="btn btn-success btn-sm">
                                    <i class="bi bi-plus"></i> Kategori
                                </a>
                            </div>
                        </div>

                        <!-- Table with stripped rows -->
                        <table class="table stripped" id="kategoriTable">
                            <thead>
                                <tr>
                                    <th>Nama Kategori</th>
                                    <th>#</th>
                                </tr>
                            </thead>
                            <tbody>
                            @foreach ($kategori as $kategori)
                                    <tr>
                                        <td>{{ $kategori->nama }}</td>
                                        <td>
                                            <a href="{{ route('admin.kategori.edit', $kategori->kategoris_id) }}" class="btn btn-warning btn-sm me-2">Edit</a>
                                            <form action="{{ route('admin.kategori.destroy', $kategori->kategoris_id) }}" method="POST" style="display:inline;">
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
            }, 2000); // Waktu dalam milidetik (3000 ms = 3 detik)
        }
    });
</script>
@endsection