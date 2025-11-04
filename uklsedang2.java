import java.util.Scanner;

public class uklsedang2 {
    public static  double hitungVolume(double jariJari,double tinggi){

    double volume =  Math.PI*jariJari*jariJari*tinggi;

    return volume;
    }  
   public static void main(String[] args){
      Scanner input = new Scanner(System.in);

      System.out.println("Masukkan jari-jari tabung");
         double r = input.nextDouble();
      System.out.println("Masukkan tinggi tabung");  
        double t = input.nextDouble();
        double volume = hitungVolume(r,t);
      System.out.println("Volume tabung adalah:" +volume);
         input.close();
   }
  }