public class HiloEstados extends  Thread{
    public  HiloEstados(String name){
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Ejecuntando en: " + Thread.currentThread().getName());
        try {
            sleep(3000);
            Thread.sleep(3000);
        } catch (Exception e) {
            
        }
    }
    
}
