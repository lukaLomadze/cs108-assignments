// Cracker.java
/*
 Generates SHA hashes of short strings in parallel.
*/

import java.security.*;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

public class Cracker {
	// Array of chars used to produce strings
	public static final char[] CHARS = "abcdefghijklmnopqrstuvwxyz0123456789.,-!".toCharArray();
	private CountDownLatch countDownLatch;
	private ArrayList<String> results;
	private ArrayList<Integer> diapazons;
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

	public String generate(String input) throws NoSuchAlgorithmException {
		return getHash(input);
	}

	public void cracke(String targ,int len, int num) throws InterruptedException {
		countDownLatch = new CountDownLatch(num);
		results = new ArrayList<>();
		diapazons = new ArrayList<>();
		int n = CHARS.length/num ;
		for(int i=0;i<num;i++){
			int s = i* n;
			int e = i == num-1? CHARS.length-1 :  ((i+1)*n)-1;
			diapazons.add(s);
			diapazons.add(e);
			new CrackerThread(s,e , len , targ, countDownLatch, results).start();
		}
			countDownLatch.await();
	}


	public ArrayList<String> getResults() {
		return results;
	}
	public ArrayList<Integer> getDiapazons() {
		return diapazons;
	}

	public  static  String getHash(String input) throws NoSuchAlgorithmException {
			MessageDigest md = MessageDigest.getInstance("SHA");
			md.update(input.getBytes());
			return hexToString(md.digest());
	}


	
	
	
	public static void main(String[] args) throws InterruptedException, NoSuchAlgorithmException {
		Cracker cracker = new Cracker();
		if(args.length==1) {
			System.out.println(cracker.generate(args[0]));
			return;
		}

		if (args.length < 2) {
			System.out.println("Args: target length [workers]");
			return;
			//System.exit(1);
		}
		// args: targ len [num]
		String targ = args[0];
		int len = Integer.parseInt(args[1]);
		int num = 1;
		if (args.length>2) {
			num = Integer.parseInt(args[2]);
		}
		cracker.cracke(targ,len , Math.min(num, 40));
		ArrayList<String> results = cracker.getResults();
		for (String s : results) {
			System.out.println(s);
		}
		System.out.println("all done");
		// a! 34800e15707fae815d7c90d49de44aca97e2d759
		// xyz 66b27417d37e024c46526c2f6d358a754fc552f3

	}
}
