class bujurSangkar extends bidangDuaDimensi {
    private int sisi;

    public bujurSangkar(String nama, int sisi) {
        super(nama);
        this.sisi = sisi;
    }

    @Override
    public void luas() {
        int luas = this.sisi * this.sisi;
        System.out.println("Luas : " + luas);
    }

}
