@extends('layouts.admin')

@section('content')
    <div class="pagetitle">
        <h1>Data Admin</h1>
        <nav>
            <ol class="breadcrumb">
            <li class="breadcrumb-item"><a href="{{ url('home') }}">Home</a></li>
            <li class="breadcrumb-item active">Data Admin</li>
            </ol>
        </nav>
    </div>
        <section class="section profile">
            <div class="row">
                <div class="col-xl-4">
                    <div class="card">
                    <div class="card-body profile-card pt-4 d-flex flex-column align-items-center">
        
                        <img src="{{ asset('img/profile-img.png') }}" alt="Profile" class="rounded-circle">
                        <h2>{{ Auth::guard('admin')->user()->nama }}</h2>
                        <h3>Administrator</h3>
                        <!-- <div class="social-links mt-2">
                        <a href="#" class="twitter"><i class="bi bi-twitter"></i></a>
                        <a href="#" class="facebook"><i class="bi bi-facebook"></i></a>
                        <a href="#" class="instagram"><i class="bi bi-instagram"></i></a>
                        <a href="#" class="linkedin"><i class="bi bi-linkedin"></i></a>
                        </div> -->
                    </div>
                    </div>
                </div>
      
                <div class="col-xl-8">
      
                    <div class="card">
                        <div class="card-body pt-3">
                            <!-- Bordered Tabs -->
                            <ul class="nav nav-tabs nav-tabs-bordered">
                                <li class="nav-item">
                                    <button class="nav-link active" data-bs-toggle="tab" data-bs-target="#profile-overview">Overview</button>
                                </li>
                
                                <li class="nav-item">
                                    <button class="nav-link" data-bs-toggle="tab" data-bs-target="#profile-edit">Edit Profile</button>
                                </li>
                                <!-- <li class="nav-item">
                                    <button class="nav-link" data-bs-toggle="tab" data-bs-target="#profile-change-password">Change Password</button>
                                </li> -->
                            </ul>
                            <div class="tab-content pt-2">
                                <div class="tab-pane fade show active profile-overview" id="profile-overview">
                                    <h5 class="card-title">Profile Details</h5>
                                    <div class="row">
                                        <div class="col-lg-3 col-md-4 label ">Nama Lengkap</div>
                                        <div class="col-lg-9 col-md-8">: {{ $admin->nama }}</div>
                                    </div>
                                    <div class="row">
                                        <div class="col-lg-3 col-md-4 label">Email</div>
                                        <div class="col-lg-9 col-md-8">: {{ $admin->email }}</div>
                                    </div>
                                    <div class="row">
                                        <div class="col-lg-3 col-md-4 label">No Telepon</div>
                                        <div class="col-lg-9 col-md-8">: {{ $admin->nomor_telepon }}</div>
                                    </div>
                                    <div class="row">
                                        <div class="col-lg-3 col-md-4 label">Alamat</div>
                                            <div class="col-lg-9 col-md-8">: {{ $admin->alamat }}</div>
                                    </div>
                                </div>
                
                                <div class="tab-pane fade profile-edit pt-3" id="profile-edit">
                
                                    <!-- Profile Edit Form -->
                                    <form action="{{ route('admin.updateProfile') }}" method="POST">
                                    @csrf
                                    @method('PUT')
                            
                                    <div class="row mb-3">
                                        <label for="nama_admin" class="col-md-4 col-lg-3 col-form-label">Nama Lengkap</label>
                                        <div class="col-md-8 col-lg-9">
                                        <input name="nama_admin" type="text" class="form-control" id="nama_admin" value="{{ $admin->nama }}">
                                        </div>
                                    </div>
                
                                    <div class="row mb-3">
                                        <label for="email_admin" class="col-md-4 col-lg-3 col-form-label">Email</label>
                                        <div class="col-md-8 col-lg-9">
                                        <input name="email_admin" type="text" class="form-control" id="email_admin" value="{{ $admin->email }}" readonly>
                                        </div>
                                    </div>
                
                                    <div class="row mb-3">
                                        <label for="hp_admin" class="col-md-4 col-lg-3 col-form-label">No Telepon</label>
                                        <div class="col-md-8 col-lg-9">
                                        <input name="hp_admin" type="text" class="form-control" id="hp_admin" value="{{ $admin->nomor_telepon }}">
                                        </div>
                                    </div>
                
                                    <div class="row mb-3">
                                        <label for="alamat_admin" class="col-md-4 col-lg-3 col-form-label">Alamat</label>
                                        <div class="col-md-8 col-lg-9">
                                        <textarea id="alamat_admin" name="alamat_admin" class="form-control">{{ $admin->alamat }}</textarea><br>
                                        </div>
                                    </div>
                                
                                    <div class="text-center">
                                        <button type="submit" class="btn btn-primary">Save Changes</button>
                                    </div>
                                    </form><!-- End Profile Edit Form -->
                                </div>
                                <!--Ganti Password Form -->
                                @if (session('success'))
                                    <div class="alert alert-success">
                                        {{ session('success') }}
                                    </div>
                                @endif

                                @if ($errors->any())
                                    <div class="alert alert-danger">
                                        <ul>
                                            @foreach ($errors->all() as $error)
                                                <li>{{ $error }}</li>
                                            @endforeach
                                        </ul>
                                    </div>
                                @endif

                                
                                <!-- <div class="tab-pane fade pt-3" id="profile-change-password">
                                
                                <form action="{{ route('admin.changePassword') }}" method="POST">
                                    @csrf
                                    <div class="row mb-3">
                                        <label for="currentPassword" class="col-md-4 col-lg-3 col-form-label">Current Password</label>
                                        <div class="col-md-8 col-lg-9">
                                            <input name="current_password" type="password" class="form-control @error('current_password') is-invalid @enderror" id="currentPassword" required>
                                            @error('current_password')
                                                <span class="invalid-feedback" role="alert">
                                                    <strong>{{ $message }}</strong>
                                                </span>
                                            @enderror
                                        </div>
                                    </div>

                                    <div class="row mb-3">
                                        <label for="newPassword" class="col-md-4 col-lg-3 col-form-label">New Password</label>
                                        <div class="col-md-8 col-lg-9">
                                            <input name="new_password" type="password" class="form-control @error('new_password') is-invalid @enderror" id="newPassword" required>
                                            @error('new_password')
                                                <span class="invalid-feedback" role="alert">
                                                    <strong>{{ $message }}</strong>
                                                </span>
                                            @enderror
                                        </div>
                                    </div>

                                    <div class="row mb-3">
                                        <label for="renewPassword" class="col-md-4 col-lg-3 col-form-label">Re-enter New Password</label>
                                        <div class="col-md-8 col-lg-9">
                                            <input name="new_password_confirmation" type="password" class="form-control @error('new_password_confirmation') is-invalid @enderror" id="renewPassword" required>
                                            @error('new_password_confirmation')
                                                <span class="invalid-feedback" role="alert">
                                                    <strong>{{ $message }}</strong>
                                                </span>
                                            @enderror
                                        </div>
                                    </div>

                                    <div class="text-center">
                                        <button type="submit" class="btn btn-primary">Change Password</button>
                                    </div>
                                </form> End Change Password Form -->
                                </div>  
                            </div>
            
                        </div><!-- End Bordered Tabs -->
                    </div>
                </div>
            </div>
        </section>
@endsection