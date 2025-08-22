public class MainV {
    public static void main(String[] args) {
        //for null vector 
        Vector nullvector = new Vector();
        System.out.println(nullvector.getDimension());

        //for n-dimensional vectors 
        Vector v1 = new Vector(2,5);
        Vector v2 = new Vector(10,15);
        Vector v3 = new Vector(10,15,0);
        Vector v4 = new Vector(12,22,5);
        
        //checking setter and getter
        System.out.println(v1.getCoordinates(0));
        v1.setCoordinates(0, 9);
        System.out.println("Updated Coordinate :"+v1.getCoordinates(0));
        
        //checking dimension function
        System.out.println("Dimension of Vector :"+v2.getDimension());
        System.out.println("Dimension of Vector :"+v4.getDimension());
       
        //checking magnitude function
        System.out.println("Magnitude of Vector:"+v3.getMagnitude());

        //checking add and subtract function
        Vector v5 = v1.add(v2);
        System.out.println("Added Vector:"+v5);
        Vector v6 = v4.subtract(v3);
        System.out.println("Subtracted Vector:"+v6);

        //checking dot and cross product function
        System.out.println("Dot Product of Vectors:"+v1.dotProduct(v2));
        Vector vc = v3.crossproduct(v4);
        System.out.println("Cross Product of Vectors:"+vc);

        //for clone 
        Vector cloneVector = v5.clone();
        System.out.println("Cloned Vector:"+cloneVector);
    }
}
