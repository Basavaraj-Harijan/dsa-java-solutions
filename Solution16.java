class Solution16 {
    public void calculate(int a, int b, int optr) {

        switch(optr){
            case 1:
                System.out.print(a + b);
                break;
            case 2:
                System.out.print(a - b);
                break;
            case 3:
                System.out.print(a * b);
                break;
            default:
                System.out.print("Invalid input");

        }

    }
}