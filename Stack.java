interface Stack{
    public void push(int data);
    public void pop();
    public void peek();
    public void poll();
    public int search(int data);
    public int printStack(int data);
    public int size();
	public void clear();
	public int[] toArray();
	public boolean isEmpty();

}
