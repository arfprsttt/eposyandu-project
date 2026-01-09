<?php
use App\Http\Controllers\ArtikelController;
use App\Http\Controllers\KategoriController;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\AdminAuthController;
use App\Http\Controllers\AnakController;
use App\Http\Controllers\UserController;
use App\Http\Controllers\HomeController;
use App\Http\Controllers\JadwalController;
use App\Http\Controllers\PerkembanganController;
use App\Http\Controllers\LaporanController;

/*
|--------------------------------------------------------------------------
| Web Routes
|--------------------------------------------------------------------------
|
| Here is where you can register web routes for your application. These
| routes are loaded by the RouteServiceProvider and all of them will
| be assigned to the "web" middleware group. Make something great!
|
*/
Route::get('/', function () {
    if (auth()->guard('admin')->check()) {
        // Jika admin sudah login, arahkan ke halaman home
        return redirect()->route('home');  // Ganti dengan route yang sesuai untuk halaman utama/dashboard
    }
    
    // Jika admin belum login, arahkan ke halaman login
    return redirect()->route('auth.login');
});


// Route::prefix('admin')->group(function (){
    Route::get('loginform', [AdminAuthController::class, 'showLoginForm'])->name('auth.login');
    Route::post('login', [AdminAuthController::class, 'loginAdmin']);

    Route::get('registerform', [AdminAuthController::class, 'showRegisterForm'])->name('auth.admin.register');
    Route::post('/admin/registerform', [AdminAuthController::class, 'register'])->name('register');

    Route::post('admin/logout', [AdminAuthController::class, 'logout'])->name('admin.logout');

    Route::middleware(['auth:admin'])->group(function () {
        Route::get('/home', [AdminAuthController::class, 'home'])->name('home');

        Route::get('/admin/ibu', [UserController::class, 'index'])->name('admin.ibu');
        Route::get('/admin/anak', [AnakController::class, 'index'])->name('admin.anak');
        Route::get('/admin/perkembangan', [PerkembanganController::class, 'index'])->name('admin.perkembangan');

        Route::get('perkembangan/create', [PerkembanganController::class, 'create'])->name('perkembangan.create');
        Route::post('/perkembangan', [PerkembanganController::class, 'store'])->name('perkembangan.store');
        Route::get('/perkembangan/{anakId}', [PerkembanganController::class, 'getPerkembangan'])->name('perkembangan.get');
        Route::get('perkembangan/bychild/{anakId}', [PerkembanganController::class, 'getPerkembanganByChild']);
        Route::get('/perkembangan/{id}/edit', [PerkembanganController::class, 'edit'])->name('admin.perkembangan.edit');
        Route::put('/perkembangan/{id}', [PerkembanganController::class, 'update'])->name('admin.perkembangan.update');
        Route::delete('/perkembangan/{id}/delete', [PerkembanganController::class, 'destroy'])->name('admin.perkembangan.destroy');

        Route::get('/admin/profile', [AdminAuthController::class, 'index'])->name('admin.profile');
        Route::put('/admin/profile', [AdminAuthController::class, 'updateProfile'])->name('admin.updateProfile');
        Route::post('/admin/profile', [AdminAuthController::class, 'changePassword'])->name('admin.changePassword');

        Route::get('/admin/jadwal', [JadwalController::class, 'index'])->name('admin.jadwal');
        Route::get('/admin/jadwal/create', [JadwalController::class, 'create'])->name('admin.jadwal.create');
        Route::post('/admin/jadwal', [JadwalController::class, 'store'])->name('admin.jadwal.store');
        Route::delete('/admin/jadwal/{jadwal}', [JadwalController::class, 'destroy'])->name('admin.jadwal.destroy');
        Route::get('/admin/jadwal/{jadwal}/edit', [JadwalController::class, 'edit'])->name('admin.jadwal.edit');
        Route::put('/admin/jadwal/{jadwal}', [JadwalController::class, 'update'])->name('admin.jadwal.update');
        Route::get('/admin/jadwal/latestJadwal', [JadwalController::class, 'latestJadwal']);
        

        Route::get('/admin/artikel', [ArtikelController::class, 'index'])->name('admin.artikel');
        Route::get('/admin/artikel/create', [ArtikelController::class, 'create'])->name('admin.artikel.create');
        Route::post('/admin/artikel', [ArtikelController::class, 'store'])->name('admin.artikel.store');
        Route::get('/admin/artikel/{id}/edit', [ArtikelController::class, 'edit'])->name('admin.artikel.edit');
        Route::put('/admin/artikel/{id}', [ArtikelController::class, 'update'])->name('admin.artikel.update');
        Route::delete('/admin/artikel/{id}', [ArtikelController::class, 'destroy'])->name('admin.artikel.destroy');

        Route::get('/admin/kategori', [KategoriController::class, 'index'])->name('admin.kategori');
        Route::get('/admin/kategori/create', [KategoriController::class, 'create'])->name('admin.kategori.create');
        Route::post('/admin/kategori', [KategoriController::class, 'store'])->name('admin.kategori.store');
        Route::delete('/admin/kategori/{kategori}', [KategoriController::class, 'destroy'])->name('admin.kategori.destroy');
        Route::get('/admin/kategori/{kategori}/edit', [KategoriController::class, 'edit'])->name('admin.kategori.edit');
        Route::put('/admin/kategori/{kategori}', [KategoriController::class, 'update'])->name('admin.kategori.update');

        Route::get('/admin/laporan', [LaporanController::class, 'index'])->name('admin.laporan');
        Route::get('/admin/laporan/perkembangan', [LaporanController::class, 'getPerkembanganByTanggal']);
        Route::get('/admin/laporan/perkembangan/stunting-count', [LaporanController::class, 'getStuntingCountByDate']);
        Route::get('/admin/laporan/perkembangan/status', [LaporanController::class, 'getAnakByStatus']);

    });
// });