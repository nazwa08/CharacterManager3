
package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Class CharacterManager digunakan untuk mengelola kumpulan karakter.
 * Class ini menyediakan fungsi untuk menambah, mencari, menghapus,
 * menghitung, dan mengelompokkan karakter.
 *
 * @author Nazwa Haqqi Nasution
 */
public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();

    /**
     * Menambahkan karakter ke dalam daftar.
     * Nama karakter yang sama tidak diperbolehkan.
     *
     * @param character karakter yang akan ditambahkan
     * @return true jika berhasil ditambahkan, false jika gagal
     */
    public boolean addCharacter(Character character) {

        if (character == null) {
            System.out.println("Karakter tidak boleh null!");
            return false;
        }

        if (findByName(character.getName()) != null) {
            System.out.println("Nama karakter sudah digunakan: "
                    + character.getName());
            return false;
        }

        characters.add(character);
        System.out.println("Karakter berhasil ditambahkan: "
                + character.getName());
        return true;
    }

    /**
     * Mencari karakter berdasarkan nama.
     * Pencarian tidak membedakan huruf besar dan kecil.
     *
     * @param name nama karakter yang dicari
     * @return objek Character jika ditemukan, atau null jika tidak ditemukan
     */
    public Character findByName(String name) {

        if (name == null) {
            return null;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name)) {
                return character;
            }
        }

        return null;
    }

    /**
     * Menghapus karakter berdasarkan nama.
     *
     * @param name nama karakter yang akan dihapus
     * @return true jika berhasil dihapus, false jika tidak ditemukan
     */
    public boolean removeCharacter(String name) {

        Character character = findByName(name);

        if (character != null) {
            characters.remove(character);
            System.out.println("Karakter berhasil dihapus: " + name);
            return true;
        }

        System.out.println("Karakter tidak ditemukan: " + name);
        return false;
    }

    /**
     * Menghitung jumlah seluruh karakter dalam daftar.
     *
     * @return jumlah karakter
     */
    public int getTotalCharacters() {
        return characters.size();
    }

    /**
     * Mengambil seluruh karakter dalam bentuk salinan daftar.
     * Perubahan pada daftar hasil tidak mengubah daftar asli.
     *
     * @return salinan daftar karakter
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    /**
     * Menghitung rata-rata level seluruh karakter.
     *
     * @return rata-rata level, atau 0 jika daftar kosong
     */
    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0;
        }

        int totalLevel = 0;

        for (Character character : characters) {
            totalLevel += character.getLevel();
        }

        return (double) totalLevel / characters.size();
    }

    /**
     * Mencari seluruh karakter berdasarkan tipe karakter.
     *
     * @param type tipe karakter yang dicari
     * @return daftar karakter dengan tipe yang sesuai
     */
    public ArrayList<Character> findByType(CharacterType type) {

        ArrayList<Character> hasil = new ArrayList<>();

        if (type == null) {
            return hasil;
        }

        for (Character character : characters) {
            if (character.getType() == type) {
                hasil.add(character);
            }
        }

        return hasil;
    }

    /**
     * Mencari karakter dengan nilai attack tertinggi.
     *
     * @return karakter dengan attack tertinggi, atau null jika daftar kosong
     */
    public Character findStrongest() {

        if (characters.isEmpty()) {
            return null;
        }

        Character terkuat = characters.get(0);

        for (Character character : characters) {
            if (character.getAttack() > terkuat.getAttack()) {
                terkuat = character;
            }
        }

        return terkuat;
    }
}
