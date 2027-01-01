import dev.togo.rider.helper.EtaHelper;
public class EtaHelperTest {
  static int n=0;
  static void eq(String in,String want){ n++; String got=EtaHelper.sanitize(in); if(!want.equals(got)) throw new AssertionError("case "+n+" in="+in+" want="+want+" got="+got); }
  public static void main(String[] a){
    eq(null,"\u2014"); eq("","\u2014"); eq("   ","\u2014"); eq("null","\u2014"); eq("NULL","\u2014");
    eq(" 5 min ","5 min"); eq("12:30","12:30");
    StringBuilder s=new StringBuilder(); for(int i=0;i<40;i++)s.append('x');
    eq(s.toString(), s.substring(0,32));
    System.out.println("EtaHelperTest PASS cases="+n);
  }
}
