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
        Schema::create('perkembangan_motoriks', function (Blueprint $table) {
            $table->id('perkembangan_motoriks_id');
            $table->unsignedBigInteger('anaks_id');
            $table->date('tanggal_catatan');
            $table->text('catatan');
            $table->timestamps();

            $table->foreign('anaks_id')->references('anaks_id')->on('anaks')->onDelete('cascade');

        });
    }

    /**
     * Reverse the migrations.
     */
    public function down(): void
    {
        Schema::dropIfExists('catatan_perkembangan_motorik');
    }
};
