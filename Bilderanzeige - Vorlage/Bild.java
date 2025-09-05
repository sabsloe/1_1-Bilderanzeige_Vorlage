public class Bild
{
    private String name;
    private Bild nachfolger;

    public Bild(String name_){
        name = name_;
    }

    public String getName()
    {
        return name;
    }
    
    public void setNachfolger(Bild bild)
    {
        nachfolger = bild;
    }
    
    public Bild getNachfolger()
    {
        return nachfolger;
    }

}
