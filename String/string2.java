class Demo {
    public static void main(String args[]) {
        StringBuffer sb = new StringBuffer("Hello");

        sb.append(" World");
        System.out.println("After append: " + sb);

        System.out.println("Length: " + sb.length());

        System.out.println("Capacity: " + sb.capacity());

        sb.ensureCapacity(50);
        System.out.println("New Capacity after ensureCapacity(50): " + sb.capacity());

        sb.replace(6, 11, "Java");
        System.out.println("After replace: " + sb);
	
	sb.setCharAt(0, 'h');
        System.out.println("After setCharAt: " + sb);

        sb.reverse();
        System.out.println("After reverse: " + sb);
        sb.reverse(); 

        sb.delete(5, 10);
        System.out.println("After delete: " + sb);

        sb.deleteCharAt(0);
        System.out.println("After deleteCharAt: " + sb);

        sb.setLength(5);
        System.out.println("After setLength: " + sb);
    }
}
