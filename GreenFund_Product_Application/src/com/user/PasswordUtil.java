package com.user;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class PasswordUtil {
	private static final String PREFIX = "pbkdf2-sha256:";
	private static final int ITERATIONS = 600000;
	private static final int SALT_LENGTH = 16;
	private static final int KEY_LENGTH = 256;
	private static final SecureRandom RANDOM = new SecureRandom();

	private PasswordUtil() {
	}

	public static String hash(String password) throws GeneralSecurityException {
		byte[] salt = new byte[SALT_LENGTH];
		RANDOM.nextBytes(salt);
		byte[] hash = derive(password, salt, ITERATIONS);
		return PREFIX + ITERATIONS + ":"
				+ Base64.getEncoder().encodeToString(salt) + ":"
				+ Base64.getEncoder().encodeToString(hash);
	}

	public static boolean verify(String password, String storedPassword)
			throws GeneralSecurityException {
		if (storedPassword == null) {
			return false;
		}
		if (!storedPassword.startsWith(PREFIX)) {
			return MessageDigest.isEqual(
					password.getBytes(StandardCharsets.UTF_8),
					storedPassword.getBytes(StandardCharsets.UTF_8));
		}

		String[] parts = storedPassword.split(":", -1);
		if (parts.length != 4) {
			return false;
		}

		try {
			int iterations = Integer.parseInt(parts[1]);
			if (iterations < 1 || iterations > 1000000) {
				return false;
			}
			byte[] salt = Base64.getDecoder().decode(parts[2]);
			byte[] expectedHash = Base64.getDecoder().decode(parts[3]);
			if (salt.length < 16 || expectedHash.length != KEY_LENGTH / 8) {
				return false;
			}
			byte[] actualHash = derive(password, salt, iterations);
			return MessageDigest.isEqual(expectedHash, actualHash);
		} catch (IllegalArgumentException e) {
			return false;
		}
	}

	public static boolean needsRehash(String storedPassword) {
		return storedPassword == null || !storedPassword.startsWith(PREFIX);
	}

	private static byte[] derive(String password, byte[] salt, int iterations)
			throws GeneralSecurityException {
		PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt,
				iterations, KEY_LENGTH);
		try {
			return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
					.generateSecret(spec).getEncoded();
		} finally {
			spec.clearPassword();
		}
	}
}
