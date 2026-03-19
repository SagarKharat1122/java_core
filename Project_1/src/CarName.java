public class  CarName
{
    public int carname;
    public String carno;

    public CarName(int carname, String carno) {
        this.carname = carname;
        this.carno = carno;
        System.out.println("Car Name:"+this.carname);
        System.out.println("Car No:"+this.carno);
    }

    public int getCarname() {
        return carname;
    }

    public void setCarname(int carname) {
        this.carname = carname;
    }
}
