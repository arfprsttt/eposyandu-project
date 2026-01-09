@extends('layouts.admin')
@section('content')
<div class="row">
    <div class="col-lg-12">
        <div class="card">
            <div class="card-body">
                <h5 class="card-title">LAPORAN PERKEMBANGAN</h5>

                <!-- Dropdown untuk memilih tanggal -->
                <div class="form-group">
                    <label for="selectTanggal">Pilih Tanggal</label>
                    <select class="form-control" id="selectTanggal">
                        <option value="">Pilih Tanggal Pemeriksaan</option>
                        @foreach($tanggalList as $tanggal_perkembangan)
                            <option value="{{ $tanggal_perkembangan }}">{{ $tanggal_perkembangan }}</option>
                        @endforeach
                    </select>
                </div>

                <!-- Dropdown untuk memilih status stunting -->
                <div class="form-group mt-3">
                    <label for="selectStatus">Pilih Status Stunting</label>
                    <select class="form-control" id="selectStatus">
                        <option value="">Semua Status</option>
                        <option value="stunting_berat">Stunting Berat</option>
                        <option value="stunting">Stunting</option>
                        <option value="normal">Normal</option>
                        <option value="lebih">Tinggi</option>
                    </select>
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
                            <h5 class="card-title">RIWAYAT LAPORAN</h5>
                            <a href="#" id="exportPdfBtn" class="btn btn-danger">Ekspor PDF</a>
                        </div>
                        <div class="text-center mb-4">
                            <h5 style="font-weight: bold;">POSYANDU PUJI WIDODO II BANJAREJA</h5>
                            <h6 style="font-weight: bold;">Laporan Perkembangan Anak</h6>
                        </div>

                        <!-- Table with stripped rows -->
                        <table class="table table-bordered" id="perkembanganTable">
                            <thead>
                                <tr>
                                    <th>No</th>
                                    <th>Nama</th>
                                    <th>Usia</th>
                                    <th>Berat badan</th>
                                    <th>Tinggi Badan</th>
                                    <th>Lingkar Kepala</th>
                                    <th>Tanggal</th>
                                    <th>Status Stunting</th>
                                </tr>
                            </thead>
                            <tbody>
                                <!-- Data akan diisi secara dinamis dengan jQuery -->
                            </tbody>
                        </table>

                        <div class="row mt-4">
                            <div class="col-lg-12">
                                <div class="alert alert-info" id="stuntingInfo" style="display: none;">
                                    <div class="data-box">
                                        <span>Jumlah Anak Stunting Berat:</span> 
                                        <span id="jumlah_stunting_berat">0</span>
                                    </div>
                                    <div class="data-box">
                                        <span>Jumlah Anak Stunting:</span> 
                                        <span id="jumlah_stunting">0</span>
                                    </div>
                                    <div class="data-box">
                                        <span>Jumlah Anak Tidak Stunting/Normal:</span> 
                                        <span id="jumlah_normal">0</span>
                                    </div>
                                    <div class="data-box">
                                        <span>Jumlah Anak Tinggi:</span> 
                                        <span id="jumlah_tinggi">0</span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <div class="card mt-4">
                            <div class="card-body">
                                <canvas id="myPieChart"></canvas>
                                <div id="noData" class="text-center mt-3" style="display:none;">
                                </div>
                            </div>
                        </div>

                        <h5 class="mt-4">Data Anak Berdasarkan Status Stunting</h5>
                        <table class="table table-bordered" id="dataAnakStatusTable">
                            <thead>
                                <tr>
                                    <th>No</th>
                                    <th>Nama Anak</th>
                                    <th>Status Stunting</th>
                                </tr>
                            </thead>
                            <tbody>
                                <!-- Data anak akan diisi secara dinamis melalui AJAX berdasarkan filter yang dipilih -->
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
<script src="https://cdnjs.cloudflare.com/ajax/libs/jspdf/2.5.1/jspdf.umd.min.js"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/jspdf-autotable/3.5.20/jspdf.plugin.autotable.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
<script src="https://cdn.jsdelivr.net/npm/chartjs-plugin-datalabels@2.0.0"></script>
<script>
    $(document).ready(function() {
        let myPieChart;
        // When the date dropdown changes
        $('#selectTanggal').change(function() {
            var selectedDate = $(this).val();

            if (selectedDate) {
                $.ajax({
                    url: '/admin/laporan/perkembangan/stunting-count',
                    type: 'GET',
                    data: {
                        tanggal_perkembangan: selectedDate
                    },
                    success: function(response) {
                        console.log(response);
                        $('#jumlah_stunting_berat').text(response.jumlah_stunting_berat);
                        $('#jumlah_stunting').text(response.jumlah_stunting);
                        $('#jumlah_normal').text(response.jumlah_normal);
                        $('#jumlah_tinggi').text(response.jumlah_tinggi);
                        $('#stuntingInfo').show();

                        // Render pie chart
                        renderStuntingChart(response.jumlah_stunting_berat, response.jumlah_stunting, response.jumlah_normal, response.jumlah_tinggi);
                    },
                    error: function() {
                        alert('Gagal mengambil data stunting.');
                    }
                });

                $.ajax({
                    url: '/admin/laporan/perkembangan',
                    type: 'GET',
                    data: {
                        tanggal_perkembangan: selectedDate
                    },
                    success: function(response) {
                        $('#perkembanganTable tbody').empty();

                        if (response.length > 0) {
                            $.each(response, function(index, perkembangan) {
                                $('#perkembanganTable tbody').append(
                                    `<tr>
                                        <td>${index + 1}</td>
                                        <td>${perkembangan.anak.nama_anak}</td>
                                        <td>${perkembangan.usia} bulan</td>
                                        <td>${perkembangan.berat_perkembangan} kg</td>
                                        <td>${perkembangan.tinggi_perkembangan} cm</td>
                                        <td>${perkembangan.kepala_perkembangan} cm</td>
                                        <td>${perkembangan.tanggal_perkembangan}</td>
                                        <td>${perkembangan.status_stunting}</td>
                                    </tr>`
                                );
                            });
                        } else {
                            $('#perkembanganTable tbody').append(
                                '<tr><td colspan="8" class="text-center">Tidak ada data pada tanggal yang dipilih</td></tr>'
                            );
                        }
                    },
                    error: function() {
                        alert('Terjadi kesalahan dalam mengambil data.');
                    }
                });

                // Cek status dropdown dan muat data jika status "Semua Status"
                if ($('#selectStatus').val() === "") {
                    loadChildDataByStatus();
                }
            } else {
                $('#perkembanganTable tbody').empty();
                $('#stuntingInfo').hide();
                $('#perkembanganTable tbody').append(
                    '<tr><td colspan="8" class="text-center">Silakan pilih tanggal</td></tr>'
                );
            }
        });


        // Load data berdasarkan status stunting
        $('#selectStatus').change(function() {
            loadChildDataByStatus();
        });

        function loadChildDataByStatus() {
            let selectedDate = $('#selectTanggal').val();
            let selectedStatus = $('#selectStatus').val();

            $.ajax({
                url: '/admin/laporan/perkembangan/status', 
                type: 'GET',
                data: {
                    tanggal_perkembangan: selectedDate,
                    status_stunting: selectedStatus
                },
                success: function(response) {
                    $('#dataAnakStatusTable tbody').empty();

                    if (response.length > 0) {
                        $.each(response, function(index, perkembangan) {
                            $('#dataAnakStatusTable tbody').append(
                                `<tr>
                                    <td>${index + 1}</td>
                                    <td>${perkembangan.anak.nama_anak}</td>
                                    <td>${perkembangan.status_stunting}</td>
                                </tr>`
                            );
                        });
                    } else {
                        $('#dataAnakStatusTable tbody').append(
                            '<tr><td colspan="3" class="text-center">Tidak ada data untuk status yang dipilih</td></tr>'
                        );
                    }
                },
                error: function() {
                    alert('Terjadi kesalahan dalam mengambil data anak.');
                }
            });
        }

        // render pie chart
        function renderStuntingChart(jumlahStuntingBerat, jumlahStunting, jumlahNormal, jumlahTinggi) {
            var ctx = document.getElementById('myPieChart').getContext('2d');
            var totalJumlah = jumlahStuntingBerat + jumlahStunting + jumlahNormal + jumlahTinggi;

            if (myPieChart) {
                myPieChart.destroy();
            }

            myPieChart = new Chart(ctx, {
                type: 'pie',
                data: {
                    labels: ['Jumlah Stunting Berat', 'Jumlah Stunting', 'Jumlah Normal', 'Jumlah Tinggi'],
                    datasets: [{
                        data: [jumlahStuntingBerat, jumlahStunting, jumlahNormal, jumlahTinggi],
                        backgroundColor: ['#F13018', '#F1E618', '#25BE36', '#2596BE'],
                        hoverBackgroundColor: ['#F0604E', '#FFF76B', '#4AE75C', '#4CC1EB'] 
                    }]
                },
                options: {
                    responsive: true,
                    maintainAspectRatio: false,
                    plugins: {
                        datalabels: {
                            formatter: (value) => {
                                return ((value / totalJumlah) * 100).toFixed(2) + '%';
                            },
                            color: '#fff',
                            font: {
                                weight: 'normal'
                            }
                        }
                    }
                },
                plugins: [ChartDataLabels]
            });
        }

        // Export PDF
        $('#exportPdfBtn').click(function() {
            const { jsPDF } = window.jspdf;
            const doc = new jsPDF();
            const pageWidth = doc.internal.pageSize.getWidth();

            // Set font dan ukuran untuk judul
            doc.setFont("times", "bold");
            doc.setFontSize(14);

            // Judul dokumen
            doc.text("POSYANDU PUJI WIDODO II BANJAREJA", pageWidth / 2, 10, null, null, "center");
            doc.text("Laporan Perkembangan Anak", pageWidth / 2, 18, null, null, "center");

            // font normal
            doc.setFont("times", "normal");
            doc.setFontSize(12);

            const selectedDate = $('#selectTanggal').val();
            doc.text(`Tanggal Pemeriksaan: ${selectedDate}`, 10, 30);

            // tabel perkembangan
            doc.autoTable({
                html: '#perkembanganTable',
                startY: 35,
                margin: { left: 10, right: 10 },
                theme: 'striped',
                styles: { fontSize: 8 }
            });

            // Posisi untuk info stunting
            let infoYPosition = doc.lastAutoTable.finalY + 10;

            // informasi jmlh stunting
            doc.setFont("times", "bold");
            doc.text("Informasi Stunting:", 10, infoYPosition);
            doc.setFont("times", "normal");
            doc.setFontSize(8);

            doc.setFont("times", "normal");
            infoYPosition += 4;
            doc.text(`Jumlah Anak Stunting Berat: ${$('#jumlah_stunting_berat').text()}`, 10, infoYPosition);
            infoYPosition += 4;
            doc.text(`Jumlah Anak Stunting: ${$('#jumlah_stunting').text()}`, 10, infoYPosition);
            infoYPosition += 4;
            doc.text(`Jumlah Anak Normal: ${$('#jumlah_normal').text()}`, 10, infoYPosition);
            infoYPosition += 4;
            doc.text(`Jumlah Anak Tinggi: ${$('#jumlah_tinggi').text()}`, 10, infoYPosition);

            // chart
            const chartYPosition = infoYPosition + 10;
            const canvas = document.getElementById('myPieChart');
            const chartWidth = 190;
            const chartHeight = 190 * (canvas.height / canvas.width);
            const chartDataUrl = canvas.toDataURL("image/png");
            doc.addImage(chartDataUrl, 'PNG', (pageWidth - chartWidth) / 2, chartYPosition, chartWidth, chartHeight);

            // tabel data anak berdasarkan status stunting
            const statusTableStartY = chartYPosition + chartHeight + 10;
            doc.text("Data Anak Berdasarkan Status Stunting", 10, statusTableStartY - 5);
            doc.autoTable({
                html: '#dataAnakStatusTable',
                startY: statusTableStartY,
                margin: { left: 10, right: 10 },
                theme: 'striped',
                styles: { fontSize: 8 }
            });

            doc.save(`Laporan_Perkembangan_Anak_${selectedDate}.pdf`);
        });



    });
</script>
@endsection
