@extends('layouts.admin')

@section('content')

<div class="pagetitle">
      <h1>Data Anak</h1>
      <nav>
        <ol class="breadcrumb">
          <li class="breadcrumb-item"><a href="{{ url('home') }}">Home</a></li>
          <li class="breadcrumb-item active">Data Anak</li>
        </ol>
      </nav>

    <!-- Data Table Section -->
    <div class="row mt-4">
        <div class="col-12">
            <div class="card">
                <div class="card-body">
                    <h5 class="card-title">DATA ANAK</h5>
                </div>
                <div class="card-body">
                    <table class="table datatable">
                        <thead>
                            <tr>
                            <th>No</th>
                            <th>
                                <b>N</b>ama
                            </th>
                            <th>Tempat Lahir</th>
                            <th data-type="date" data-format="YYYY/DD/MM">Tanggal Lahir</th>
                            <th>Jenis Kelamin</th>
                            <th>Nama Ibu</th>
                            </tr>
                        </thead>  
                        <tbody>
                            @foreach($anaks as $index => $anak)
                            <tr>
                                <td>{{ $index + 1 }}</td> 
                                <td>{{ $anak->nama_anak }}</td>
                                <td>{{ $anak->tempat_lahir }}</td>
                                <td>{{ $anak->tanggal_lahir }}</td>
                                <td>{{ $anak->jenis_kelamin }}</td>
                                <td>{{ $anak->user->nama_user ?? 'Tidak ada data ibu' }}</td>
                            </tr>
                            @endforeach
                            <!-- More rows as needed -->
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>
@endsection