<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Artikel extends Model
{
    use HasFactory;

    // Kolom-kolom yang bisa diisi secara massal
    protected $table = 'artikels';
    protected $primaryKey = 'artikels_id';
    protected $fillable = [
        'judul_artikel',
        'penulis',
        'tanggal_artikel',
        'deskripsi',
        'image_url',
        'kategoris_id',
    ];

    /**
     * Relasi dengan model Kategori.
     * Setiap artikel dimiliki oleh satu kategori.
     */
    public function kategori()
    {
        return $this->belongsTo(Kategori::class, 'kategoris_id');
    }
}
