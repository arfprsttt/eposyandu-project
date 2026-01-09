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
        Schema::create('artikels', function (Blueprint $table) {
            $table->id('artikels_id');
            $table->string('judul_artikel', 100);
            $table->string('penulis', 30);
            $table->date('tanggal_artikel');
            $table->text('deskripsi');
            $table->string('image_url',)->nullable();
            $table->unsignedBigInteger('kategoris_id');
            $table->timestamps();

            $table->foreign('kategoris_id')->references('kategoris_id')->on('kategoris')->onDelete('cascade');
 
        });
    }

    /**
     * Reverse the migrations.
     */
    public function down(): void
    {
        Schema::dropIfExists('artikels');
    }
};
