import java.util.concurrent.locks.ReentrantLock; //para poder dar lock

class MinhaThread extends Thread{
    public void run(){
        for(int i = 0; i < 300000; i++){
            Principal.l.lock();
            try{
                Principal.contador++;
                System.out.println("T1 -> Contador: " + Principal.contador + "\n");
            }
            finally{
                Principal.l.unlock();
            }
        }
    }
}

//fiz duas iguais para poder diferenciar mais facilmente uma thread da outra
class MinhaThread2 extends Thread{
    public void run(){
        for(int i = 0; i < 300000; i++){
            Principal.l.lock();
            try{
                Principal.contador++;
                System.out.println("T2 -> Contador: " + Principal.contador + "\n");
            }
            finally{
                Principal.l.unlock();
            }
        }
    }
}

/*  
thread sem lock.
class MinhaThread extends Thread{
    public void run(){
        for(int i = 0; i < 300000; i++){
            Principal.contador++;
            System.out.println("Contador: " + Principal.contador + "\n");
        }
    }
}
*/

public class Principal
{
    public static int contador = 0;
    public static ReentrantLock l = new ReentrantLock();
    
    public static void main(String[] args) {
        MinhaThread t1 = new MinhaThread();
        MinhaThread2 t2 = new MinhaThread2();
        t1.start();
        t2.start();
    }
}
