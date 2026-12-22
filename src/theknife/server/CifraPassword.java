/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.server;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/**
 * Cifra le password prima di salvarle nel database, così non vengono mai scritte in chiaro.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class CifraPassword {
	/**
	 * Costruttore privato: la classe ha solo un metodo statico.
	 */
	private CifraPassword() {
    }

	/**
	 * Calcola l'hash SHA-256 di una password.
	 *
	 * @param password la password scritta dall'utente
	 * @return l'hash in esadecimale, sempre di 64 caratteri
	 * @throws RuntimeException se Java non conosce SHA-256, cosa che non dovrebbe mai succedere
	 */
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
