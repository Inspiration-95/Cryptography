
public class VigenereCipher
{

    public static void main(String[] args){
        
        System.out.println(decode("Wv chu dusp waf txoisi eidl zboelrve? Ba ml bxjensx px yexsw zohk. Lnmtuw yigk zboelrve wliilr zemilmcbnz. Iym rxtsoe moi lampwyavamhn, tuh mhx hgm bxjsfel oselhd.","theta"));
    }

    public static String encode(String plainText, String keyword) {
        String wd="";
        plainText=plainText.toLowerCase();
        int keyindex=0;
        for (int i=0;i<plainText.length();i++){
            char cur=plainText.charAt(i);
            char curkey=(keyword.charAt(keyindex % keyword.length()));
            if (Character.isLetter(cur)){
                if (cur + curkey -2*97<= 'z') {
                    wd += (char) (cur + curkey  + 97);
                } else {
                    wd += (char) (cur + curkey  + 97);
                }
                keyindex++;
            }else{
                wd+=cur;
            }
        }
        return wd;
    }

    public static String decode(String cipherText, String keyword) {
        String wd="";
        cipherText=cipherText.toLowerCase();
        int keyindex=0;
        for (int i=0;i<cipherText.length();i++){
            char cur=cipherText.charAt(i);
            char curkey=(keyword.charAt(keyindex % keyword.length()));
            if (Character.isLetter(cur)){
                if (cur - curkey  >= 0) {
                    wd += (char) (cur - curkey + 97);
                } else {
                    wd += (char) (cur - curkey +26 + 97);
                }
                keyindex++;
            }else{
                wd+=cur;
            }
        }
        return wd;
    }

}
