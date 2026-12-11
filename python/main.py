import threading

from hilo_proceso import HiloProceso

def main():
    print(f"Inicio: {threading.current_thread().name}")

    #run_Ejemplo_1()
    #5run_Ejemplo_2()
    run_Ejemplo_3()


def run_Ejemplo_1():
    print("Ejemplo 1")
    hilo = HiloProceso("P-A")
    hilo.start()
    print("Continua en el hilo principal")

def run_Ejemplo_2():
    print("ejemplo 2")
    hilo_a = HiloProceso("P-A")
    hilo_b = HiloProceso("P-B")
    hilo_a.start()
    hilo_b.start()
    
def run_Ejemplo_3():
    print("Ejemplo 3")
    
if __name__ == "__main__":
    main()



