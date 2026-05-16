
public class runner
{
    public static void main(String[] args) 
    {
        Linkedlist list= new Linkedlist();
        list.insert(5);
        list.insert(15);
        list.insert(52);
        list.insertAtStart(8);
        list.insertAt(0, 22);
        list.deleteAt(2);
        list.deleteAt(2);
        list.show();

    }

     
}