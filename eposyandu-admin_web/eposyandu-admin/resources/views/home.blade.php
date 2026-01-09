@extends('layouts.admin')
@section('content')
<div class="container">
        <div class="row">
            <div class="col-lg-3 col-md-6 col-sm-12 mb-4">
                <!-- Card -->
                <div class="card bg-white text-dark">
                    <div class="card-body d-flex justify-content-between align-items-center">
                        <div class="inner text-center">
                            <h3>{{ $jumlahIbu }}</h3>
                            <p>Ibu</p>
                        </div>
                        <div class="icon">
                            <i class="bi bi-file-person fa-3x"></i>
                        </div>
                    </div>
                    <a href="{{ route('admin.ibu') }}" class="card-footer text-primary clearfix small z-1">
                        <span class="float-left">More info</span>
                        <span class="float-right">
                            <i class="fas fa-arrow-circle-right"></i>
                        </span>
                    </a>
                </div>
            </div>
            <!-- ./col -->
            <div class="col-lg-3 col-md-6 col-sm-12 mb-4">
                <!-- Card -->
                <div class="card bg-white text-dark">
                    <div class="card-body d-flex justify-content-between align-items-center">
                        <div class="inner text-center">
                            <h3>{{ $jumlahAnak }}</h3>
                            <p>Anak</p>
                        </div>
                        <div class="icon">
                            <i class="fa fa-child fa-3x"></i>
                        </div>
                    </div>
                    <a href="{{ route('admin.anak') }}" class="card-footer text-success clearfix small z-1">
                        <span class="float-left">More info</span>
                        <span class="float-right">
                            <i class="fas fa-arrow-circle-right"></i>
                        </span>
                    </a>
                </div>
            </div>
            <!-- ./col -->
            <!-- <div class="col-lg-3 col-md-6 col-sm-12 mb-4">
                
                <div class="card bg-white text-dark">
                    <div class="card-body d-flex justify-content-between align-items-center">
                        <div class="inner text-center">
                            <h3>{{ $jumlahAdmin }}</h3>
                            <p>Admin</p>
                        </div>
                        <div class="icon">
                            <i class="fa fa-user fa-3x"></i>
                        </div>
                    </div>
                    <a href="" class="card-footer text-warning clearfix small z-1">
                        <span class="float-left">More info</span>
                        <span class="float-right">
                            <i class="fas fa-arrow-circle-right"></i>
                        </span>
                    </a>
                </div>
            </div> -->
        </div>

        <!-- Konten Tabel -->
        <div class="row mt-4">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card">
                    <div class="card-header">{{ __('Data Anak') }}</div>

                    <div class="card-body">
                        @if (session('status'))
                            <div class="alert alert-success" role="alert">
                                {{ session('status') }}
                            </div>
                        @endif
                        <table class="table datatable">
                        <thead>
                            <tr>
                                <th>
                                    <b>N</b>ama
                                </th>
                                <!-- <th>Tgl Lahir</th> -->
                                <th>Jenis Kelamin</th>
                                <th>Nama Ibu</th>
                            </tr>
                        </thead>
                        <tbody>
                            @foreach($anaks as $anak)
                            <tr>
                                <td>{{ $anak->nama_anak }}</td>
                                <!-- <td>{{ $anak->tanggal_lahir }}</td> -->
                                <td>{{ $anak->jenis_kelamin }}</td>
                                <td>{{ $anak->user->nama_user ?? 'Tidak ada data ibu' }}</td>
                            </tr>
                            @endforeach
                        </tbody>
                        </table>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <!-- Kalender -->
                <div class="card">
                    <div class="card">
                        <div class="card-header">{{ __('Calendar') }}</div>
                        <div class="card-body">
                            <div id="calendar"></div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
        
    
@endsection
@section('scripts')
<script>
        $(document).ready(function() {
    $('#calendar').fullCalendar({
        header: {
            left: 'prev,next today',
            center: 'title',
            right: 'agendaDay,agendaWeek,month'
        },
        defaultView: 'month',
        events: function(start, end, timezone, callback) {
            $.ajax({
                url: '/admin/jadwal/latestJadwal', // URL endpoint untuk semua jadwal
                type: 'GET',
                dataType: 'json',
                success: function(response) {
                    if (response.success) {
                        callback(response.data);
                    } else {
                        console.log('No schedules found');
                    }
                },
                error: function(xhr, status, error) {
                    console.error('Error fetching schedules:', error);
                }
            });
        },
        eventRender: function(event, element) {
            if (event.description) {
                element.find('.fc-title').append("<br/><small>" + event.description + "</small>");
            }
        },
        eventClick: function(event) {
            // Menangani klik pada event
            if (event.url) {
                window.open(event.url, '_blank');
                return false;
            } else {
                alert('Judul: ' + event.title + '\nTanggal: ' + event.start.format('YYYY-MM-DD') + '\nDeskripsi: ' + event.description);
            }
        },
        dayClick: function(date, jsEvent, view) {
            // Mengecek apakah ada event di tanggal yang diklik
            var events = $('#calendar').fullCalendar('clientEvents', function(event) {
                return event.start.isSame(date, 'day');
            });

            if (events.length === 0) {
                alert('Tidak ada kegiatan pada tanggal ini.');
            }
        }
    });
});
</script>
@endsection