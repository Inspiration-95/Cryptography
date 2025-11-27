public class CaesarCipher
{
    public static String encode(String plainText, int key) {
        String wd="";
        plainText=plainText.toLowerCase();
        for (int i=0;i<plainText.length();i++){
            char cur=plainText.charAt(i);
            if (Character.isLetter(cur)){
                if (cur + key <='z'){
                    wd+=(char)(cur+key);
                }else{
                    wd+= (char) ( ( cur - 97 + key) % 26 + 97);
                }
            }else{
                wd+=plainText.substring(i,i+1);
            }
        }
        return wd;
    }
    
    public static String decode(String cipherText, int key) {
        String wd="";
        cipherText=cipherText.toLowerCase();
        for (int i=0;i<cipherText.length();i++){
            char cur=cipherText.charAt(i);
            if (Character.isLetter(cur)){
                if (cur - key>='a'){
                    wd+=(char)(cur-key);
                }else{
                    wd+= (char) ( ( ( cur - 97 - key + 26) % 26) +97);
                }
            }else{
                wd+=cipherText.substring(i,i+1);
            }
        }
        return wd;
    }
    
    
    public static void main(String[] args){
        System.out.println(encode("Migyncgym cn cm nby jyijfy hi ihy wuh cguachy uhsnbcha iz qbi xi nby nbcham hi ihy wuh cguachy.",6));
    }
}
