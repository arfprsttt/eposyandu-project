<?php
use App\Models\Anak;
$anakId = $perkembangan->anaks_id;
$tanggalLahirAnak = Anak::find($anakId)->tanggal_lahir ?? null;
?>
@extends('layouts.admin')
@section('content')
<div class="row">
    <div class="col-lg-12">
        <div class="card">
            <div class="card-body">
                <div class="container">
                    <h5 class="card-title">Edit Data Perkembangan</h5>
                    <form action="{{ route('admin.perkembangan.update', $perkembangan->perkembangans_id) }}" method="POST">
                        @csrf
                        @method('PUT')
                        <input type="hidden" name="anaks_id" value="{{ $perkembangan->anaks_id }}">
                        <div class="form-group">
                            <label for="usia">Usia (bulan)</label>
                            <input type="number" class="form-control" id="usia" name="usia" readonly>
                        </div>
                        <div class="form-group">
                            <label for="tanggal_perkembangan">Tanggal Perkembangan</label>
                            <input type="date" class="form-control" id="tanggal_perkembangan" name="tanggal_perkembangan" value="{{ old('tanggal_perkembangan', $perkembangan->tanggal_perkembangan) }}" required>
                        </div>
                        <div class="form-group">
                            <label for="berat_perkembangan">Berat Badan (kg)</label>
                            <input type="number" class="form-control" id="berat_perkembangan" name="berat_perkembangan" step="0.1" value="{{ old('berat_perkembangan', $perkembangan->berat_perkembangan) }}" required>
                        </div>
                        <div class="form-group">
                            <label for="tinggi_perkembangan">Tinggi Badan (cm)</label>
                            <input type="number" class="form-control" id="tinggi_perkembangan" name="tinggi_perkembangan" step="0.1" value="{{ old('tinggi_perkembangan', $perkembangan->tinggi_perkembangan) }}" required>
                        </div>
                        <div class="form-group">
                            <label for="kepala_perkembangan">Lingkar Kepala (cm)</label>
                            <input type="number" class="form-control" id="kepala_perkembangan" name="kepala_perkembangan" step="0.1" value="{{ old('kepala_perkembangan', $perkembangan->kepala_perkembangan) }}" required>
                        </div>
                        <div class="d-flex justify-content-end">
                            <a href="{{ route('admin.perkembangan') }}" class="btn btn-secondary mr-2">Batal</a>
                            <button type="submit" class="btn btn-primary">Simpan Perubahan</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
@endsection
@section('scripts')
<script>
    document.addEventListener('DOMContentLoaded', function () {
        const tanggalLahir = new Date("{{ $tanggalLahirAnak }}");
        const usiaInput = document.getElementById('usia');
        const tanggalPerkembanganInput = document.getElementById('tanggal_perkembangan');

        // Set initial age based on the current 'tanggal_perkembangan' value
        if (tanggalPerkembanganInput.value) {
            const initialTanggalPerkembangan = new Date(tanggalPerkembanganInput.value);
            usiaInput.value = calculateAgeInMonths(tanggalLahir, initialTanggalPerkembangan);
        }

        tanggalPerkembanganInput.addEventListener('change', function () {
            // Make sure the date is in the correct format (Y-m-d) before using it
            const tanggalPerkembangan = new Date(tanggalPerkembanganInput.value);
            const formattedTanggal = tanggalPerkembangan.toISOString().split('T')[0]; // format as 'Y-m-d'
            tanggalPerkembanganInput.value = formattedTanggal;

            const usiaBulan = calculateAgeInMonths(tanggalLahir, tanggalPerkembangan);
            usiaInput.value = usiaBulan;
        });

        function calculateAgeInMonths(startDate, endDate) {
            let years = endDate.getFullYear() - startDate.getFullYear();
            let months = endDate.getMonth() - startDate.getMonth();
            if (months < 0) {
                years--;
                months += 12;
            }
            return years * 12 + months;
        }
    });
</script>
@endsection
