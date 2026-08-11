package aula04;
public final class Pincel {
    private String modelo;
    private float ponta;
    private String cor;
    private boolean tampado = true;
    
    public Pincel(String m, float p, String c){//metodo construtor
        this.setModelo (m);
        this.setPonta(p);
        this.cor = c;
        this.tampar();
    }
    public void tampar(){
        this.tampado = true;
    }
    public void destampar(){
        this.tampado = false;
    }
    public String getModelo() {
        return this.modelo;
    }
    public void setModelo (String m) {
        this.modelo = m;
    }
    public float getPonta () {
        return this.ponta;
    }
    public void setPonta (float p) {
        this.ponta = p;
    }
    public void status () {
        //System.out.println("PONTA:" + this.ponta);
        //System.out.println("MODELO:" + this.modelo);
        System.out.println("SOBRE O PINCEL:");
        System.out.println("MODELO:" + this.getModelo());
        System.out.println("PONTA:" + this.getPonta());
        System.out.println("COR: " + this.cor);
        //System.out.println("TAMPADO: " + this.tampado);
        if (tampado = true){
            System.out.println("TAMPADO: SIM\n");
        }else if (tampado = false) {
            System.out.println("TAMPADO: NÃO\n");
        }else {
            System.out.println("ERRO!!!\n");
        }
    }
}
