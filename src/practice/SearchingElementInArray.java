package practice;

public class SearchingElementInArray {

    public static void main(String[] args) {

        int a[] = {10,20,30,40,50};

        int search_num = 200;
        boolean status = false;

        for(int i=0;i<=4;i++)
        {
                if(search_num == a[i])
                {
                    System.out.println("element found");
                    status=true;
                    break;
                }
        }

        if(status==false)
        {
            System.out.println("element not found");
        }
    }
}
