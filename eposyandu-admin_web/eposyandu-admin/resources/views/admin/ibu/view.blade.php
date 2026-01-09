@extends('layouts.admin')

@section('content')

<div class="pagetitle">
      <h1>Data Ibu</h1>
      <nav>
        <ol class="breadcrumb">
          <li class="breadcrumb-item"><a href="{{ url('home') }}">Home</a></li>
          <li class="breadcrumb-item active">Data Ibu</li>
        </ol>
      </nav>

    <!-- Data Table Section -->
    <div class="row mt-4">
        <div class="col-12">
            <div class="card">
                <div class="card-body">
                    <h5 class="card-title">DATA IBU</h5>
                </div>
                <div class="card-body">
                    <table class="table datatable">
                        <thead>
                            <tr>
                            <th>No</th>
                            <th>
                                <b>N</b>ama
                            </th>
                            <th>Email</th>
                            <th>No Telepon</th>
                            <th data-type="date" data-format="YYYY/DD/MM">Tanggal Lahir</th>
                            <th>Pekerjaan</th>
                            <th>Alamat</th>
                            </tr>
                        </thead>  
                        <tbody>
                            @foreach ($users as $index => $user)
                                <tr>
                                    <td>{{ $index + 1 }}</td> 
                                    <td>{{ $user->nama_user }}</td>
                                    <td>{{ $user->email }}</td>
                                    <td>{{ $user->hp }}</td>
                                    <td>{{ $user->tanggal_lahir }}</td>
                                    <td>{{ $user->pekerjaan }}</td>
                                    <td>{{ $user->alamat }}</td>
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