/*
 * Group 7
 * Karel Ivan Sukan - 2602197103
 * Daffa Maulana Razaky - 2902858143
 * Kefriyan Deyana - 2902870602
 * Rizky Ardiansyah - 2902847751
 */

class Lagu {
    private String judul;
    private String artis;
    private double durasi;

    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    /** Menampilkan detail informasi lagu
     * @return
     */
    public void tampilkanInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Artis: " + artis);
        System.out.println("Durasi: " + durasi);
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getArtis() {
        return artis;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public double getDurasi() {
        return durasi;
    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }
}
