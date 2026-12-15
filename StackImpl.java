class StackImpl implements Stack{
    public int[] integerArray;
    
    StackImpl(){
        integerArray=new int[0];
    }
    public void push(int data){
        extendArray();
    }
    private void extendArray(){
        int[] temp=new int[integerArray.length+1];
        for(int i=0;i<integerArray.length;i++){
            temp[i]=integerArray[i];
        }
        integerArray=temp;
    }
    
    public void pop(){}
    public void peek(){}
    public void poll(){}
    public int search(int data){
        return 0;
        }
    public int printStack(int data){
        return 0;
        }
    public int size(){
        return 0;
        }
	public void clear(){}
	public int[] toArray(){
        return int[1];
        }
	public boolean isEmpty(){
       return true; 
        }
}
