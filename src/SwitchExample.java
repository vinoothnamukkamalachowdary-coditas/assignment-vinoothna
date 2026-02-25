class SwitchExample{
    public static void main(String[] args) {
        String month = "February";
        int no_of_days;
        no_of_days = switch(month){
            case "January","March","May","July" -> 31;
            case "February" -> 28;
            case "April","June","August" -> 30;
            default -> 30;
        };
        System.out.println(no_of_days);
    }
}