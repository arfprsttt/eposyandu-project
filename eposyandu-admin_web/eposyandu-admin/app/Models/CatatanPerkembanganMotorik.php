<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class CatatanPerkembanganMotorik extends Model
{
    use HasFactory;

    protected $table = 'perkembangan_motoriks';
    protected $primaryKey = 'perkembangan_motoriks_id';

    protected $fillable = [
        'anaks_id',
        'tanggal_catatan',
        'catatan'
    ];

    public function anak()
    {
        return $this->belongsTo(Anak::class);
    }
}
