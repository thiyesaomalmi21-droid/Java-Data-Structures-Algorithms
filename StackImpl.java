class StackImpl implements Stack{
    public int[] integerArray;
    
    StackImpl(){
        integerArray=new int[0];
    }
    public void push(int data){
        extendArray();
        integerArray[0]=data;
    }
    private void extendArray(){
        int[] temp=new int[integerArray.length+1];
        for(int i=0;i<integerArray.length;i++){
            temp[i+1]=integerArray[i];
        }
        integerArray=temp;
    }
    
    public void pop(){
        if(! isEmpty()){
            int[] temp=new int[integerArray.length-1];
            for (int i = 0; i < temp.length; i++){
                temp[i]=integerArray[i+1];
            }
            integerArray=temp;
            
        }
    }
    public int peek(){
        return isEmpty() ? -1:integerArray[0];
    }
    public int poll(){
        if(isEmpty()){
            return-1;
        }
        int topdata=integerArray[0];
        pop();
        return topdata;
    }
    public int search(int data){
        return 0;
    }
    public int printStack(int data){
        return 0;
    }
    public int size(){
        return integerArray.length;
    }
	public void clear(){}
	
	public boolean isEmpty(){
       return size()==0?true:false; 
    }
    public String toString(){
        String list="[ ";
        for (int i = 0; i < integerArray.length; i++){
            list+=integerArray[i]+" ,";
        }
        return "\b\b"+list+"\b ]";
        
    }
}
