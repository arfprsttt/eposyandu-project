@extends('layouts.admin')
@section('content')
<div class="row">
    <div class="col-lg-12">
        <div class="card">
            <div class="card-body">
                <div class="container">
                    <h5 class="card-title">Edit Jadwal Pemeriksaan</h5>
                    <form action="{{ route('admin.jadwal.update', $jadwal->jadwals_id) }}" method="POST">
                        @csrf
                        @method('PUT')
                        <div class="form-group">
                            <label for="judul">Judul</label>
                            <input type="text" class="form-control" id="judul" name="judul" value="{{ $jadwal->judul }}" required>
                        </div>
                        <div class="form-group">
                            <label for="tanggal_pemeriksaan">Tanggal Pemeriksaan</label>
                            <input type="date" class="form-control" id="tanggal_pemeriksaan" name="tanggal_pemeriksaan" value="{{ $jadwal->tanggal_pemeriksaan }}" required>
                        </div>
                        <div class="form-group">
                            <label for="lokasi">Lokasi</label>
                            <input type="text" class="form-control" id="lokasi" name="lokasi" step="0.1" value="{{ $jadwal->lokasi }}" required>
                        </div>
                        <div class="form-group">
                            <label for="keterangan">Keterangan</label>
                            <input type="textarea" class="form-control" id="keterangan" name="keterangan" step="0.1" value="{{ $jadwal->keterangan }}" required>
                        </div>
                        <div class="d-flex justify-content-end">
                            <a href="{{ route('admin.jadwal') }}" class="btn btn-secondary mr-2">Batal</a>
                            <button type="submit" class="btn btn-primary">Simpan Perubahan</button>
                        </div>
                    </form>
                </div>
            </div>
        </divclas>
    </div>
</div>
@endsection
@section('scripts')
@endsection
