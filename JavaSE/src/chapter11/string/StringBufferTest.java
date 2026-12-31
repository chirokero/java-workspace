// public class StringBufferTest {
//        public static void main(String[] args)
//        {
//
//            String str = "select ";
//            int lasting = 300000;
//            long startedTime;
//
//            String newStr ="";
//            startedTime = System.currentTimeMillis(); // 시스템의 현재 시간을 ms (milli-seconds) 단위로 가져온다.
//            for(int i=0 ; i < lasting ; i++) newStr+=str;
//            System.out.println("[String +] "+ (System.currentTimeMillis() - startedTime) );
//
//            StringBuffer buffer = new StringBuffer();
//            startedTime = System.currentTimeMillis();
//            for(int i=0 ; i < lasting ; i++) buffer.append(str);
//            System.out.println("[new StringBuffer()] "+(System.currentTimeMillis() - startedTime));
//            int bufferSize = str.length() * lasting;
//            StringBuffer buffer2 = new StringBuffer(bufferSize);
//            startedTime = System.currentTimeMillis();
//            for(int i=0 ; i < lasting ; i++) buffer2.append(str);
//            System.out.println("[new StringBuffer("+bufferSize+")] "+(System.currentTimeMillis() - startedTime) );
//
//        }
//
//    }
//}
