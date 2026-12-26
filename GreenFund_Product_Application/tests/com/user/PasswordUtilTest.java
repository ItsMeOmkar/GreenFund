package com.user;

public class PasswordUtilTest {
	public static void main(String[] args) throws Exception {
		String password = "Demo-password-123!";
		String hash = PasswordUtil.hash(password);
		if (!PasswordUtil.verify(password, hash)) {
			throw new AssertionError("The generated password hash did not verify.");
		}
		if (PasswordUtil.verify("wrong-password", hash)) {
			throw new AssertionError("A different password unexpectedly verified.");
		}
		if (!PasswordUtil.verify(password, password)) {
			throw new AssertionError("Legacy plaintext-password migration check failed.");
		}
		if (!PasswordUtil.needsRehash(password) || PasswordUtil.needsRehash(hash)) {
			throw new AssertionError("Password rehash detection returned an incorrect result.");
		}
		if (PasswordUtil.verify(password, "pbkdf2-sha256:bad")) {
			throw new AssertionError("A malformed password hash unexpectedly verified.");
		}
		System.out.println("PasswordUtil tests passed.");
	}
}
