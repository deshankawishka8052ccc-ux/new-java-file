class Rectangle {
    int width;
    int height;
    Rectangle(int a, int b){
        width=a;
        height=b;
    }
    int calculateArea(){
      return width * height;
     
        
    }
    int calculateParameters (){
        return 2*(width + height);
    }
}
class RectangleDemo{
    static void compareAreas(Rectangle ar1,Rectangle ar2){
        int area1 = ar1.calculateArea();
        int area2 = ar2.calculateArea();
        if(area1 > area2){
            System.out.println("area1 is a lager area");
        }else if(area2 > area1){
            System.out.println("area 2 is a lager areas");
        }else{
            System.out.println("both area is a equal");
        }
        }
    
    public static void main(String[] args){
        Rectangle rectangle1 = new Rectangle(30,47);
        rectangle1.calculateArea();
        rectangle1.calculateParameters();
        System.out.println("rectangle1 area:-     " +rectangle1.calculateArea());
        System.out.println("rectangle1 parameter:-" +rectangle1.calculateParameters());

        Rectangle rectangle2 = new Rectangle(40,50);
        rectangle2.calculateArea();
        rectangle2.calculateParameters();
        System.out.println("rectangle2 area:-     " +rectangle2.calculateArea());
        System.out.println("rectangle2 parameter:-" +rectangle2.calculateParameters());
        //massege passing
        compareAreas(rectangle1,rectangle2);
    }
}


