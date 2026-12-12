package theknife;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class CifraPassword {
	private CifraPassword() {
    }

	public static String cifra(String password) {
		try {
			MessageDigest m;
			m = MessageDigest.getInstance("SHA-256");

			byte[] hash = m.digest(password.getBytes(StandardCharsets.UTF_8));

			return HexFormat.of().formatHex(hash);
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException(e);
		}
	}
}
