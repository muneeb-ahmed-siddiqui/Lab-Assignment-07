import java.util.*;
public class Vector implements Cloneable, Iterable<Double> {
    private ArrayList<Double> coordinates;
    private int dimension;

    //null-constructor 
    public Vector(){
        this.coordinates = new ArrayList<>();
        this.dimension=0;
    }
    
    //constructor for n-dimensional values
    public Vector(double... input)
    {
        this.coordinates = new ArrayList<Double>();
        for(Double val : input)
        {
        this.coordinates.add(val);
        }
        this.dimension = this.coordinates.size();
    }
    //getter for coordinates
    public Double getCoordinates(int i)
    {
        if(i>=0 && i<=this.dimension)
        {
            return this.coordinates.get(i);
        }
        else{
        throw new IndexOutOfBoundsException("Index out of Bounds:"+i);
            } 
   }
    //setter for coordinates
    public void setCoordinates(int i, double value)
    {
        if(i>=0 && i<=this.dimension)
        {
             this.coordinates.set(i,value);
        }
        else
        {
            throw new IndexOutOfBoundsException("Index out of Bounds:"+i);
        }
    }
    //getter for dimension
    public int getDimension()
    {
        return this.dimension;
    }
    //for length of vector 
    public double getMagnitude()
    {
        double sum = 0;
        for(int i=0 ; i<=this.dimension-1 ; i++)
        {
         double n= this.coordinates.get(i);
         sum+=n*n;
        }
        return Math.sqrt(sum);
    }
    // to add two vectors
    public Vector add(Vector other)
    {
     if (this.dimension != other.dimension)
     {
      throw new IllegalArgumentException("Vectors must be of same dimension to add.");
     }
        Vector newvector = new Vector();
        newvector.dimension = this.dimension;
        for(int i=0 ; i<=this.dimension-1 ; i++)
        {
         newvector.coordinates.add(this.coordinates.get(i)+other.coordinates.get(i));
        }
        return newvector;
    }
    // to subtract two vectors
     public Vector subtract(Vector other)
    {
     if (this.dimension != other.dimension)
     {
      throw new IllegalArgumentException("Vectors must be of same dimension to subtract.");
     }
        Vector newvector = new Vector();
        newvector.dimension = this.dimension;
        for(int i=0 ; i<=this.dimension-1 ; i++)
        {
         newvector.coordinates.add(this.coordinates.get(i)-other.coordinates.get(i));
        }
        return newvector;
    }
    // dot product of vectors
    public double dotProduct(Vector other)
    {
       if(this.dimension != other.dimension)
       {
         throw new IllegalArgumentException("Vectors must be of same dimension for dot product.");
       }
       double sum = 0;
       for(int i = 0; i<= this.dimension-1 ; i++)
       {
         sum+=this.coordinates.get(i)*other.coordinates.get(i);
       }
       return sum;
    }
    // //cross product of vectors
    public Vector crossproduct(Vector other)
    {
        if(this.dimension !=3 || other.dimension !=3)
        {
            throw new IllegalArgumentException("For cross product both vectos should be 3-dimensional.");
        }
            double x = this.coordinates.get(1) * other.coordinates.get(2) - this.coordinates.get(2) * other.coordinates.get(1);
            double y = this.coordinates.get(2) * other.coordinates.get(0) - this.coordinates.get(0) * other.coordinates.get(2);
            double z = this.coordinates.get(1) * other.coordinates.get(2) - this.coordinates.get(2) * other.coordinates.get(1);
            return new Vector(x,y,z);
        }
        //toString method 
        @Override
        public String toString()
        {
            return "Vector :"+coordinates.toString();
        }
      @Override
        public Vector clone(){
            Vector clone = new Vector();
            clone.dimension = this.dimension;
            clone.coordinates = new ArrayList<>(this.coordinates);
            return clone;
        }
      @Override
       public Iterator<Double> iterator(){
             return coordinates.iterator();
       }
}