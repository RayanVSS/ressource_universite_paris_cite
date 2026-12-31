public class Exerice3 {


    public abstract class Figure {

        private double centreeX , centreY ;
        public Figure (double x ,double y){
            this.centreeX = x ;
            this.centreY = y ;
        }
        public abstract boolean contient (Figure f ) ;
        public abstract Figure intersection (Figure f ) ;
    }

    public class Cercle extends Figure {

        double rayon;
        public Cercle(double x, double y, double z) {
            super(x, y);
            if (z<0) {
                throw new IllegalArgumentException();
            }else{
                this.rayon = z;
            }

        }

        @Override
        public Figure intersection(Figure f) {
            return null;
        }

        @Override
        public boolean contient(Figure f) {
           /*  if(f instanceof Cercle){
                return true;
           }else if(f instanceof Rectangle) {
                return this.contient(z Cercle Circonscrit());

            }else{
                throw new
            }

        }*/
    }

    public class Rectangle extends Figure{

        double centreX;
        double centreY;
        public Rectangle(double x, double y,double cx, double cy){
            super(x, y);
            if(cy<0 || cx<0){
                throw new IllegalArgumentException();
            }else{
                this.centreX = cx;
                this.centreY = cy;
            }
        }

        @Override
        public Figure intersection(Figure f) {
            return null;
        }

        @Override
        public boolean contient(Figure f) {
            return false;
        }
    }



}
