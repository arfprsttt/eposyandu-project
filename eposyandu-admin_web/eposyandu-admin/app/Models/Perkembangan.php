<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Perkembangan extends Model
{
    use HasFactory;
    protected $table = 'perkembangans';
    protected $primaryKey = 'perkembangans_id';
    protected $fillable = [
        'anaks_id',
        'usia',
        'tanggal_perkembangan',
        'berat_perkembangan',
        'tinggi_perkembangan',
        'kepala_perkembangan',
        'status_stunting'
    ];

    public function anak()
    {
        return $this->belongsTo(Anak::class, 'anaks_id', 'anaks_id');
    }
}
