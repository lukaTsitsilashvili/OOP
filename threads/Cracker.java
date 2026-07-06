// Cracker.java
/*
 Generates SHA hashes of short strings in parallel.
*/

import java.security.*;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;

public class Cracker {
	// Array of chars used to produce strings
	public static final char[] CHARS = "abcdefghijklmnopqrstuvwxyz0123456789.,-!".toCharArray();
    private int maxlength;
    private byte[] targetHash;
    private CountDownLatch countDownLatch;


    private class Worker extends Thread {
        private final int start;
        private final int end;
        MessageDigest md;

        Worker (int start, int end) {
            this.start = start;
            this.end = end;
            try {
                md = MessageDigest.getInstance("SHA");
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }

        @Override
        public void run() {
            for(int i = start; i <= end; i++ ) {
                String pref = String.valueOf(CHARS[i]);
                search(pref);
            }
            countDownLatch.countDown();
        }


        private void search(String str) {
            if(Arrays.equals(targetHash, hashString(str, md))) {
                System.out.println(str);
            }

            if(str.length() < maxlength) {
                for(char c : CHARS) {
                    search(str+c);
                }
            }


        }

    }



    private void generate(String str){
        try {
            MessageDigest md = MessageDigest.getInstance("SHA");
            String strHash = hexToString(hashString(str , md));
            System.out.println(strHash);
        }catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }


    private byte[] hashString(String str, MessageDigest md) {
            md.update(str.getBytes());
            return md.digest();
    }
	/*
	 Given a byte[] array, produces a hex String,
	 such as "234a6f". with 2 chars for each byte in the array.
	 (provided code)
	*/
	public static String hexToString(byte[] bytes) {
		StringBuffer buff = new StringBuffer();
		for (int i=0; i<bytes.length; i++) {
			int val = bytes[i];
			val = val & 0xff;  // remove higher bits, sign
			if (val<16) buff.append('0'); // leading 0
			buff.append(Integer.toString(val, 16));
		}
		return buff.toString();
	}
	
	/*
	 Given a string of hex byte values such as "24a26f", creates
	 a byte[] array of those values, one byte value -128..127
	 for each 2 chars.
	 (provided code)
	*/
	public static byte[] hexToArray(String hex) {
		byte[] result = new byte[hex.length()/2];
		for (int i=0; i<hex.length(); i+=2) {
			result[i/2] = (byte) Integer.parseInt(hex.substring(i, i+2), 16);
		}
		return result;
	}

    private void crack(String targ, int len, int num) {
        targetHash = hexToArray(targ);
        this.maxlength = len;
        countDownLatch = new CountDownLatch(num);
        createWorkers(num);
        try {
            countDownLatch.await();
            System.out.println("all done");
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }

    private void createWorkers(int num){
        int workerLen = CHARS.length/num;
        int r = CHARS.length%num;
        int start = 0;

        for(int i= 0 ; i<num; i++){
            int size;
            if(i<r){
                size = workerLen+1;
            }else{
                size = workerLen;
            }
            new Worker(start, start + size-1).start();
            start += size;
        }
    }
	
	
	public static void main(String[] args) {
		if (args.length < 2) {

            if(args.length == 1) {
                Cracker cr = new Cracker();
                cr.generate(args[0]);
                return;
            }else {

                System.out.println("Args: target length [workers]");
               // System.exit(1);
                return;
            }

		}
		// args: targ len [num]
		String targ = args[0];
		int len = Integer.parseInt(args[1]);
		int num = 1;
		if (args.length>2) {
			num = Integer.parseInt(args[2]);
		}
		// a! 34800e15707fae815d7c90d49de44aca97e2d759
		// xyz 66b27417d37e024c46526c2f6d358a754fc552f3

        Cracker cr = new Cracker();
        cr.crack(targ, len, num);


    }
}
