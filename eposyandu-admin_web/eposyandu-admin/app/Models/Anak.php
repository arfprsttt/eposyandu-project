<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Anak extends Model
{
    use HasFactory;
    protected $table = 'anaks';

    protected $primaryKey = 'anaks_id';

    protected $fillable = [
        'users_id',
        'nama_anak',
        'tempat_lahir',
        'tanggal_lahir',
        'jenis_kelamin',
    ];

    public $timestamps = true;

    /**
     * Relasi ke model User
     * @return \Illuminate\Database\Eloquent\Relations\BelongsTo
     */
    public function user()
    {
        return $this->belongsTo(User::class,'users_id', 'users_id');
    }

    /**
     * Relasi ke model Perkembangan
     * @return \Illuminate\Database\Eloquent\Relations\HasMany
     */
    public function perkembangan()
    {
        return $this->hasMany(Perkembangan::class, 'anaks_id', 'anaks_id');
    }

    public function catatanPerkembanganMotorik()
    {
        return $this->hasMany(CatatanPerkembanganMotorik::class);
    }
}
