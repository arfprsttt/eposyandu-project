<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    /**
     * Run the migrations.
     */
    public function up(): void
    {
        Schema::create('perkembangans', function (Blueprint $table) {
            $table->id('perkembangans_id');
            $table->unsignedBigInteger('anaks_id');
            $table->integer('usia',);
            $table->date('tanggal_perkembangan');
            $table->decimal('berat_perkembangan',5,2);
            $table->decimal('tinggi_perkembangan',5,2);
            $table->decimal('kepala_perkembangan',5,2);
            $table->string('status_stunting',100);
            $table->timestamps();

            $table->foreign('anaks_id')->references('anaks_id')->on('anaks')->onDelete('cascade');
        });
    }

    /**
     * Reverse the migrations.
     */
    public function down(): void
    {
        Schema::dropIfExists('perkembangan');
    }
};
