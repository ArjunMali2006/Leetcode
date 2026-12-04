class Solution {
    public String convertDateToBinary(String date) {
     String[] binary=date.split("-");
    for(int i=0;i<binary.length;i++){
        binary[i]=Integer.toBinaryString(Integer.parseInt(binary[i]));
    }
    return String.join("-",binary);
    }
}