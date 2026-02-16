import java.awt.*;


public class Bigrectanglefilter implements Filter {

    @Override
    public boolean accept(Object x) {

        boolean ret = false;
        double perimeter = 0;
        Rectangle r = (Rectangle) x;

            // Calculate perimeter: 2 * (width + height)
        perimeter = 2 * r.getWidth() + 2 * r.getHeight();


            // Accept if perimeter is greater than 10
            if(perimeter > 10)
                ;
                ret = true;

            return ret;



    }
}
