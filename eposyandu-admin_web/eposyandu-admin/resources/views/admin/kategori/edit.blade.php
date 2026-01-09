@extends('layouts.admin')
@section('content')
<div class="row">
    <div class="col-lg-12">
        <div class="card">
            <div class="card-body">
                <div class="container">
                    <h5 class="card-title">Edit Kategori</h5>
                    <form action="{{ route('admin.kategori.update', $kategori->kategoris_id) }}" method="POST">
                        @csrf
                        @method('PUT')
                        <div class="form-group">
                            <label for="nama">Nama Kategori</label>
                            <input type="text" class="form-control" id="nama" name="nama" value="{{ $kategori->nama }}" required>
                        </div>
                        <div class="d-flex justify-content-end">
                            <a href="{{ route('admin.kategori') }}" class="btn btn-secondary mr-2">Batal</a>
                            <button type="submit" class="btn btn-primary">Save changes</button>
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