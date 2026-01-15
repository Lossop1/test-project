class Number implements Runnable{
    int realNumber, guessNumber, min =0,max=100,message;
    final int SMALLER = -1, BIGGER=1,SUCCESS=8;
    boolean guess = false,isOK=false;
    Thread giveNumberThread,guessNumberThread;
    Number(){
        giveNumberThread=new Thread(this);
        guessNumberThread=new Thread(this);
    }
    @Override
    public synchronized void run() {
        for(int count=1;true;count++) {
            if(Thread.currentThread() ==giveNumberThread) {
                if(count==1) {
                    realNumber=(int)(Math.random()*100)+1;
                    System.out.println("随机生成的数字:"+realNumber);
                    isOK=true;
                }
                if(count !=1) {
                    while(!guess)
                        try {
                            wait();
                        }catch(InterruptedException e) {
                            
                        }
                    if(realNumber>guessNumber) {
                        message = SMALLER;
                        System.out.println("你猜小了");
                    }
                    if(realNumber<guessNumber) {
                        message = BIGGER;
                        System.out.println("你猜大了");
                    }
                    if(realNumber==guessNumber) {
                        message = SUCCESS;
                        System.out.println("你猜对了");
                        break;
                    }
                    guess = false;
                }
                try {
                    Thread.sleep(1500);
                }catch(InterruptedException e) {    }
            }
            if(Thread.currentThread() ==guessNumberThread) {
                if(count==1) {
                    guessNumber = min+(max-min)/2;
                    System.out.println("这是我第"+count+"次猜的数字"+guessNumber);
                    guess=true;
                }
                if(count!=1) {
                    while(guess)
                        try {
                            wait();
                        }catch(InterruptedException e) {    }
                    if(message == SMALLER) {
                        min = guessNumber-1;
                        guessNumber = min+(max-min)/2;
                        System.out.println("这是我第"+count+"次猜的数字"+guessNumber);
                    }
                    if(message == BIGGER) {
                        max = guessNumber+1;
                        guessNumber = min+(max-min)/2;
                        System.out.println("这是我第"+count+"次猜的数字"+guessNumber);
                    }

                    if(message == SUCCESS) {
                        System.out.println("我猜完了");
                        break;
                    }
                    guess=true;

                }
                try {
                    Thread.sleep(1500);
                }catch(InterruptedException e) {    }
            }
            notifyAll();
        }
    }
    
}






public class GuessNumberGame {

    public static void main(String[] args) {
        Number num = new Number();
        num.giveNumberThread.start();
        num.guessNumberThread.start();
    }

}