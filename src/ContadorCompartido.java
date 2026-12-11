public class ContadorCompartido {
    private int value;

    public ContadorCompartido(){
        this.value = 0;;
    }

    public  void incrementar() {
        value++;
    }

    public int getValue() {
        return value;
    }

}
