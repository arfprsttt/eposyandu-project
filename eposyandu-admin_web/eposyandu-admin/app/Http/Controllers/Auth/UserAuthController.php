<?php

namespace App\Http\Controllers\Auth;

use App\Http\Controllers\Controller;
use Illuminate\Http\Request;
use App\Models\User;
use Illuminate\Support\Facades\Validator;
use Illuminate\Support\Facades\Hash;
use Illuminate\Support\Facades\Auth;

class UserAuthController extends Controller
{
    //
    public function register(Request $request)
    {
        // Validate incoming request
        $validator = Validator::make($request->all(), [
            'nama_ibu' => 'required|string|max:255',
            'email' => 'required|string|email|max:255|unique:users',
            'password' => 'required|string|min:6',
            'tanggal_lahir' => 'required|date',
            'hp' => 'required|string|max:15',
            'pekerjaan' => 'required|string|max:255',
            'alamat' => 'required|string|max:500',
        ]);

        if ($validator->fails()) {
            return response()->json($validator->errors(), 422);
        }

        // Create and save the new user
        $user = User::create([
            'nama_ibu' => $request->nama_ibu,
            'email' => $request->email,
            'password' => bcrypt($request->password),
            'tanggal_lahir' => $request->tanggal_lahir,
            'hp' => $request->hp,
            'pekerjaan' => $request->pekerjaan,
            'alamat' => $request->alamat,
        ]);

        // Buat token untuk user (optional)
        $token = $user->createToken('MyAppToken')->plainTextToken;

        // Kembalikan respons sukses dengan token
        return response()->json(['token' => $token], 201);
    }

    public function login(Request $request)
    {
        // Validasi input
        $credentials = $request->validate([
            'email' => 'required|string|email',
            'password' => 'required|string',
        ]);

        // Coba untuk mengautentikasi pengguna
        if (Auth::attempt($credentials)) {
            $user = Auth::user();
            $token = $user->createToken('authToken')->plainTextToken;
            return response()->json(['token' => $token], 200);
        }

        // Jika autentikasi gagal, kirimkan pesan error
        return response()->json(['message' => 'Unauthorized'], 401);
    }
}
