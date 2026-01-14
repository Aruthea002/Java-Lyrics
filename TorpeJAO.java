import java.util.concurrent.locks.ReentrantLock;

public class TorpeJAO {

    private static final ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) throws InterruptedException {
        singSong();
    }

    public static void animateText(String text, long speed) throws InterruptedException {
        lock.lock();
        try {
            for (char c : text.toCharArray()) {
                System.out.print(c);
                System.out.flush();
                Thread.sleep(speed); 
            }
            System.out.println();
        } finally {
            lock.unlock();
        }
    }

    public static void singSong() throws InterruptedException {
    
        String[] lyrics = {
            "Bakit 'di ako makaamin kapag nandiyan ka na?",
            "Palaging sumisilip katorpehan ko, PUTANGINAAAAA",
            "Tumitiklop na parang suso, oh Diyos ko, tama ka na",
            "Kailan nga ba mawawala ang katorpehan ko, sinta?",
            "Oh torpe torpe torpe",
            "Hmm torpe torpe torpe",
            "Hmm torpe torpe torpe",
            "Ako"
        };

        
        long[] lineDelays = { 500, 1000, 1400, 1200, 500, 500, 500, 500 };

        
        long typingSpeed = 80;

        for (int i = 0; i < lyrics.length; i++) {
            Thread.sleep(lineDelays[i]);
            animateText(lyrics[i], typingSpeed); 
        }
    }
}
