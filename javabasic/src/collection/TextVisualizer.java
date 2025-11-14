package collection;



public class TextVisualizer {
	   public static void main(String[] args) throws InterruptedException {
	        while (true) {
	            StringBuilder bar = new StringBuilder();
	            int height = (int) (Math.random() * 30);
	            for (int i = 0; i < height; i++) bar.append("█");
	            System.out.println(bar);
	            Thread.sleep(100);
	        }
	    }
	}


