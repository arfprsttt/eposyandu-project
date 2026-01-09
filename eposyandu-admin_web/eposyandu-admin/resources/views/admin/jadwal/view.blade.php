@extends('layouts.admin')
@section('content')
<div class="pagetitle">
      <h1>Data Jadwal</h1>
      <nav>
        <ol class="breadcrumb">
          <li class="breadcrumb-item"><a href="{{ url('home') }}">Home</a></li>
          <li class="breadcrumb-item active">Data Jadwal</li>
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
                            <h5 class="card-title">Jadwal Pemeriksaan</h5>
                            <a href="{{ route('admin.jadwal.create') }}" id="tambahDataBtn" class="btn btn-primary">Buat Jadwal</a>
                        </div>

                        <!-- Table with stripped rows -->
                        <table class="table stripped" id="jadwalTable">
                            <thead>
                                <tr>
                                    <th>Judul</th>
                                    <th>Tanggal Pemeriksaan</th>
                                    <th>Lokasi</th>
                                    <th>Keterangan</th>
                                    <th>#</th>
                                </tr>
                            </thead>
                            <tbody>
                                @foreach ($jadwals as $jadwal)
                                    <tr>
                                        <td>{{ $jadwal->judul }}</td>
                                        <td>{{ $jadwal->tanggal_pemeriksaan }}</td>
                                        <td>{{ $jadwal->lokasi }}</td>
                                        <td>{{ $jadwal->keterangan }}</td>
                                        <td>
                                            <a href="{{ route('admin.jadwal.edit', $jadwal->jadwals_id) }}" class="btn btn-warning btn-sm me-2">Edit</a>
                                            <form action="{{ route('admin.jadwal.destroy', $jadwal->jadwals_id) }}" method="POST" style="display:inline;">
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
            }, 3000); // Waktu dalam milidetik (3000 ms = 3 detik)
        }
    });
</script>
@endsection