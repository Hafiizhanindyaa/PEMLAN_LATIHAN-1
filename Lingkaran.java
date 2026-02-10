class Lingkaran extends bidangDuaDimensi{
    private int jari;

    public Lingkaran(String nama, int jari) {
        super(nama);
        this.jari = jari;
    }

    @Override
    public void luas() {
        double luas = Math.PI * jari * jari;
        System.out.println("Luas : " + luas);
    }
}
