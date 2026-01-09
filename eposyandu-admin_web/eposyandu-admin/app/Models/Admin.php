<?php

namespace App\Models;

use Illuminate\Foundation\Auth\User as Authenticatable;
use Illuminate\Notifications\Notifiable;

class Admin extends Authenticatable
{
    use Notifiable;

    // Tentukan kolom primary key
    protected $primaryKey = 'admins_id';

    protected $fillable = [
        'nama',
        'email',
        'password',
        'nomor_telepon',
        'alamat',
    ];

    protected $hidden = [
        'password', 'remember_token',
    ];
}