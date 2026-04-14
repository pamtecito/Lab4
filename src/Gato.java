public class Gato extends Mascota{
    private boolean indoor;

    public Gato(String nombre, int edad, boolean indoor){
        super(nombre, edad);
        this.indoor = indoor;
    }

    @Override
    public void hacerSonido(){
        super.hacerSonido();
        System.out.println("Miau Miau >^.^<");
   }
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.print("Indoor: ");
        String indr = "";
        if (indoor == true){
            System.out.println(" Si");
        }else{
            System.out.println(" No");
        }

    }
}
