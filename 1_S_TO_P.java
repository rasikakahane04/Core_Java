class Demo
{
        	public static void main(String args[ ])
	{
       String intString = "123";
       Integer intValue = Integer.parseInt(intString);

        System.out.println("Integer value:"+intValue);
    }

    {
        String doubleString = "123.45";
        Double doubleValue = Double.parseDouble(doubleString);
 
         System.out.println("Double value:"+doubleValue);
     }

     {
        String booleanString = "true";
        Boolean booleanValue = Boolean.valueOf(booleanString);
 
         System.out.println("Boolean value:"+booleanValue);
     }

     {
        String floatString = "12.34";
        Float floatValue = Float.parseFloat(floatString);
 
         System.out.println("Float value:"+floatValue);
     }

     {
        String longString = "123456789";
        Long longValue = Long.parseLong(longString);
 
         System.out.println("Long value: "+longValue);
     }


}    


