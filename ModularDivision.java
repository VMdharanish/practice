class ModularDivision{
    public int mod(int a, int b, int M){
        int inverse = -1;
        for(int i = 0; i<M; i++){
            if((b*i)%M == 1){
                inverse = i;
                break;
            }
        }
        return inverse;
    }
    public static void main(String[] args){
        ModularDivision obj = new ModularDivision();
        int a = 20;
        int b = 4;
        int M = 9;
        int inverse = obj.mod(a, b, M);
        if(inverse == -1){
            System.out.println("Inverse does not exist");
        }
        else{
            System.out.println("The result:" + (a*inverse)%M);
        }
    }
}
