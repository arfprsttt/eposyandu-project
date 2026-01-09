<?php
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\CatatanMotorikController;
use App\Http\Controllers\UserController;
use App\Http\Controllers\AnakController;
use App\Http\Controllers\PerkembanganController;
use App\Http\Controllers\JadwalController;
use App\Http\Controllers\ArtikelController;
use App\Http\Controllers\KategoriController;

/*
|--------------------------------------------------------------------------
| API Routes
|--------------------------------------------------------------------------
|
| Here is where you can register API routes for your application. These
| routes are loaded by the RouteServiceProvider and all of them will
| be assigned to the "api" middleware group. Make something great!
|
*/


// Rute untuk login dan register
Route::post('/loginUser', [UserController::class, 'loginUser'])->name('loginUser');
Route::post('/registerUser', [UserController::class, 'registerUser'])->name('registerUser');

// Middleware 'auth:sanctum' digunakan di dalam grup untuk memastikan pengguna sudah terautentikasi
Route::middleware('auth:sanctum')->group(function () {
    // Rute yang hanya bisa diakses oleh pengguna yang sudah login
    Route::post('/getUser', [UserController::class, 'getUser']);

    Route::post('/insertChild', [AnakController::class, 'insertChild']);
    Route::put('child/{id}', [AnakController::class, 'update']);
    Route::delete('/child/{id}', [AnakController::class, 'destroy']);

    Route::get('/fetchChildrenByUser', [AnakController::class, 'fetchChildrenByUser']);
    Route::post('/updateUser', [UserController::class, 'updateUser']);
    Route::get('/fetchDevelopmentByChild/{anakId}', [PerkembanganController::class, 'fetchDevelopmentByChild']);
    Route::post('/fetchUserIdByEmail', [UserController::class, 'fetchUserIdByEmail']);

    Route::get('/jadwals/latest', [JadwalController::class, 'latest']);

    Route::get('/artikel', [ArtikelController::class, 'getAllArtikel']);
    Route::get('/kategori/{kategoriId}/artikel', [ArtikelController::class, 'getArtikelByKategori']);

    Route::get('/artikel/{id}', [ArtikelController::class, 'getArtikelById']);
    Route::get('/kategori', [KategoriController::class, 'getKategori']);

    Route::get('/catatan/{anakId}', [CatatanMotorikController::class, 'getCatatanByAnak']);
    Route::post('/insertCatatan', [CatatanMotorikController::class, 'insertCatatan']);
    Route::put('/updateCatatan/{id}', [CatatanMotorikController::class, 'updateCatatan']);
    Route::delete('/catatan/{id}', [CatatanMotorikController::class, 'deleteCatatan']);
});