@extends('layouts.admin')
@section('content')
<div class="row">
    <div class="col-lg-12">
        <div class="card">
            <div class="card-body">
                <h5 class="card-title">GRAFIK PERKEMBANGAN</h5>

                <!-- Flash Message -->
                @if(session('success'))
                    <div class="alert alert-success">
                        {{ session('success') }}
                    </div>
                @endif

                <!-- Dropdown untuk memilih nama anak -->
                <div class="form-group">
                    <label for="selectAnak">Pilih Anak</label>
                    <select class="form-control" id="selectAnak">
                        <option value="">---</option>
                        @foreach($anakList as $index => $anaks)
                            <option value="{{ $anaks->anaks_id }}">{{ $index + 1 }}. {{ $anaks->nama_anak }}</option>
                        @endforeach
                    </select>
                </div>

                <!-- Section for Line Chart -->
                <div class="card mt-4">
                    <div class="card-body">
                        <h5 class="card-title">Grafik Perkembangan Anak</h5>
                        <canvas id="chart"></canvas>
                        <div id="noData" class="text-center mt-3" style="display:none;">
                            <p>Belum ada perkembangan</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Section for Data Table -->
    <section class="section mt-4">
        <div class="row">
            <div class="col-lg-12">
                <div class="card">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <h5 class="card-title">RIWAYAT PERKEMBANGAN</h5>
                            <a href="#" id="tambahDataBtn" class="btn btn-primary">Tambah Data Perkembangan</a>
                        </div>

                        <!-- Table with stripped rows -->
                        <table class="table stripped" id="perkembanganTable">
                            <thead>
                                <tr>
                                    <th>Nama</th>
                                    <th>Usia (bulan)</th>
                                    <th>Berat Badan (kg)</th>
                                    <th>Tinggi Badan (cm)</th>
                                    <th>Lingkar Kepala (cm)</th>
                                    <th>Tanggal</th>
                                    <th>Status Stunting</th>
                                    <th>#</th>
                                </tr>
                            </thead>
                            <tbody>
                                <!-- Data akan diisi secara dinamis dengan jQuery -->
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
<meta name="csrf-token" content="{{ csrf_token() }}">
<script src="https://cdn.jsdelivr.net/npm/apexcharts"></script>
<script>
    $.ajaxSetup({
        headers: {
            'X-CSRF-TOKEN': $('meta[name="csrf-token"]').attr('content')
        }
    });

    // Definisikan variabel di awal
    let selectedAnakId = null;
    let selectedNamaAnak = null;
    let chartInstance = null;

    $(document).ready(function() {
        // Event handler untuk perubahan dropdown
        $('#selectAnak').change(function() {
            selectedAnakId = $(this).val();
            selectedNamaAnak = $("#selectAnak option:selected").text();

            if (selectedAnakId !== "") {
                updateTableAndChart(selectedAnakId); // Memperbarui tabel dan chart saat anak dipilih
            }
        });

        // Fungsi untuk memperbarui tabel dan chart
        function updateTableAndChart(anakId) {
            var url = '/perkembangan/bychild/' + anakId;

            $.ajax({
                url: url,
                type: 'GET',
                success: function(response) {
                    console.log('Data fetched:', response); // Debugging: Lihat data yang diterima
                    $('#perkembanganTable tbody').empty(); // Kosongkan tabel sebelum diisi ulang

                    if (response.length > 0) {
                        let labels = [];
                        let beratData = [];
                        let tinggiData = [];
                        let kepalaData = [];
                        let usiaLabels = [];

                        response.forEach(function(item) {
                            $('#perkembanganTable tbody').append(
                                `<tr>
                                    <td>${item.anak.nama_anak}</td>
                                    <td>${item.usia}</td>
                                    <td>${item.berat_perkembangan}</td>
                                    <td>${item.tinggi_perkembangan}</td>
                                    <td>${item.kepala_perkembangan}</td>
                                    <td>${item.tanggal_perkembangan}</td>
                                    <td>${item.status_stunting}</td>
                                    <td><a href="/perkembangan/${item.perkembangans_id}/edit" class="btn btn-sm btn-warning">Edit</a></td>
                                    <td><button class="btn btn-sm btn-danger delete-button" data-id="${item.perkembangans_id}">Hapus</button></td>
                                </tr>`
                            );

                            // Tambahkan data ke array untuk chart
                            labels.push(item.tanggal_perkembangan);
                            usiaLabels.push(`Usia: ${item.usia} bln`); 
                            beratData.push(item.berat_perkembangan);
                            tinggiData.push(item.tinggi_perkembangan);
                            kepalaData.push(item.kepala_perkembangan);
                        });

                        // Perbarui grafik dengan data terbaru
                        updateChart(labels, beratData, tinggiData, kepalaData, usiaLabels);
                    } else {
                        // Jika tidak ada data, tampilkan pesan dan kosongkan chart
                        $('#perkembanganTable tbody').append(
                            `<tr><td colspan="8" class="text-center">Tidak ada data untuk anak ini.</td></tr>`
                        );
                        updateChart([], [], [], []); // Kosongkan grafik
                    }
                },
                error: function() {
                    alert('Error saat mengambil data. Silakan coba lagi.');
                }
            });
        }
        // Event handler untuk tombol tambah data
        $('#tambahDataBtn').click(function(event) {
            event.preventDefault();
            if (selectedAnakId) {
                window.location.href = `/perkembangan/create?anaks_id=${selectedAnakId}&nama_anak=${selectedNamaAnak}`;
            } else {
                alert('Silakan pilih anak terlebih dahulu.');
            }
        });


        // Event handler untuk tombol hapus
        $(document).on('click', '.delete-button', function() {
            var id = $(this).data('id');
            if (confirm('Apakah Anda yakin ingin menghapus data ini?')) {
                $.ajax({
                    url: `/perkembangan/${id}/delete`, // URL endpoint untuk penghapusan
                    type: 'DELETE',
                    success: function(result) {
                        alert('Data berhasil dihapus');
                        // Perbarui tabel dan chart setelah penghapusan
                        if (selectedAnakId) {
                            updateTableAndChart(selectedAnakId);
                        }
                    },
                    error: function(err) {
                        alert('Terjadi kesalahan saat menghapus data');
                        console.log(err);
                    }
                });
            }
        });

        // Fungsi untuk memperbarui chart
        function updateChart(labels, beratData, tinggiData, kepalaData, usiaLabels) {
            const ctx = document.getElementById('chart').getContext('2d');

            if (chartInstance) {
                chartInstance.destroy(); // Hancurkan instance chart sebelumnya jika ada
            }

            // Membuat chart baru
            chartInstance = new Chart(ctx, {
                type: 'line',
                data: {
                    labels: labels,
                    datasets: [
                        {
                            label: 'Berat Badan (kg)',
                            data: beratData,
                            borderColor: 'rgba(75, 192, 192, 1)',
                            fill: false,
                        },
                        {
                            label: 'Tinggi Badan (cm)',
                            data: tinggiData,
                            borderColor: 'rgba(255, 99, 132, 1)',
                            fill: false,
                        },
                        {
                            label: 'Lingkar Kepala (cm)',
                            data: kepalaData,
                            borderColor: 'rgba(153, 102, 255, 1)',
                            fill: false,
                        }
                    ]
                },
                options: {
                    responsive: true,
                    scales: {
                        x: {
                            ticks: {
                                callback: function(value, index) {
                                    return labels[index] + '\n' + usiaLabels[index];
                                }
                            }
                        },
                        y: {
                            beginAtZero: true,
                        }
                    }
                }
            });
        }
    });
</script>
@endsection
