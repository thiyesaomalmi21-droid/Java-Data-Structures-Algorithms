class StackImpl implements Stack{
    public int[] integerArray;
    private int nextIndex;
    
    StackImpl(int size){
        integerArray=new int[size];
        nextIndex=0;
    }
    public void push(int data){
        integerArray[nextIndex++]=data;
    }
    private void extendArray(){
        int[] temp=new int[integerArray.length+1];
        for(int i=0;i<integerArray.length;i++){
            temp[i]=integerArray[i];
        }
        integerArray=temp;
    }
    
    public void pop(){
        if(! isEmpty()){
            integerArray[nextIndex-1]=0;
            nextIndex=nextIndex-1;
            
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
        for (int i = 0; i < integerArray.length; i++){
            if(integerArray[i]==data){
                return integerArray.length-1-i;
            }
        }
        
        return -1;
    }
    public int printStack(int data){
        return 0;
    }
    public int size(){
        return nextIndex;
    }
	public void clear(){
        integerArray=new int[0];
    }
	
	public boolean isEmpty(){
       return size()==0?true:false; 
    }
    public String toString(){
        String list="[ ";
        for (int i = nextIndex-1; i >=0; i--){
            list+=integerArray[i]+" ,";
        }
        return "\b\b"+list+"\b ]";
        
    }
    
    public int[] toArray(){
        return integerArray;
    }
}
