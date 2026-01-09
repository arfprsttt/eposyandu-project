<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Kategori extends Model
{
    use HasFactory;

    protected $table = 'kategoris';
    protected $primaryKey = 'kategoris_id';

    protected $fillable = [
        'nama',
    ];

    /**
     * Relasi dengan model Artikel.
     * Satu kategori dapat memiliki banyak artikel.
     */
    public function artikels()
    {
        return $this->hasMany(Artikel::class, 'kategoris_id');
    }
}
