class Demo{
    public static void main(String args[]){
        Stack s=new StackImpl(100);
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.push(60);
        System.out.println(s.size());
        System.out.println(s.toString());
        s.pop();
        System.out.println();
        System.out.println(s.toString());
        
        
        
       
        
        
    }
}
