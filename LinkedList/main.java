public class main{
    public static void main(String[] args) {
        LL list=new LL();
        for(int i=6;i>0;i--){
            list.insertFirst(i);
        }

        list.insertLast(99);


        list.display();
        list.insertRec(89,2);
        list.display();

    }
}


