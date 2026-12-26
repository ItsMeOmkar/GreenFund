package com.user;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.imageio.ImageIO;

public class DBconn {

	private static final String dataDirectory = getDataDirectory();
	public static String filpath = withTrailingSeparator(dataDirectory);
	public static String stopwordspath = new File(dataDirectory, "stopwords.txt").getPath();
	public static String Stemmingpath = new File(dataDirectory, "Stemming.txt").getPath();
	public static String mainpath = withTrailingSeparator(dataDirectory);

	private static String getDataDirectory() {
		String configuredPath = System.getenv("APP_DATA_DIR");
		if (configuredPath == null || configuredPath.trim().isEmpty()) {
			configuredPath = new File(System.getProperty("java.io.tmpdir"),
					"GreenFund").getPath();
		}
		return new File(configuredPath.trim()).getAbsolutePath();
	}

	private static String withTrailingSeparator(String path) {
		return path.endsWith(File.separator) ? path : path + File.separator;
	}
	public static Connection conn() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url = System.getenv("DB_URL");
		if (url == null || url.trim().isEmpty()) {
			url = "jdbc:mysql://localhost:3307/2026_product_db";
		}
		String user = requiredEnvironmentVariable("DB_USER");
		String password = requiredEnvironmentVariable("DB_PASSWORD");
		return DriverManager.getConnection(url, user, password);
	}

	private static String requiredEnvironmentVariable(String name) throws SQLException {
		String value = System.getenv(name);
		if (value == null || value.trim().isEmpty()) {
			throw new SQLException("Required database environment variable is not configured: " + name);
		}
		return value.trim();
	}

	public static int productcheck(String productno) {
		int msg = 0;
		Connection con;
		try {
			con = DBconn.conn();

			Statement st = (Statement) con.createStatement();
			ResultSet rs;
			String str = "select * from product_info where Product_No='"
					+ productno + "'";
			rs = ((java.sql.Statement) st).executeQuery(str);
			if (rs.next()) {
				msg=2;
			} else {
				msg=1;
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return msg;
	}

	public static void Frsign_process(String fr)
	{
		try {
			int width = 300;
			int height = 100;

			BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
			Graphics2D g2d = img.createGraphics();

			// Smooth rendering
			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

			// Transparent background
			g2d.setComposite(AlphaComposite.Clear);
			g2d.fillRect(0, 0, width, height);
			g2d.setComposite(AlphaComposite.Src);

			//Signature style font (important)
			Font font = new Font("Segoe Script", Font.ITALIC, 28);
			g2d.setFont(font);

			// Color (black or blue looks real)
			g2d.setColor(Color.BLACK);

			// 👉 Draw signature (centered)
			FontMetrics fm = g2d.getFontMetrics();
			int x = 10;
			int y = (height - fm.getHeight()) / 2 + fm.getAscent();

			g2d.drawString(AgroCalculator.farmerName, x, y);

			g2d.dispose();

			// Save image
			//String signPath = "G:\\BE2025-2026\\Market\\investor_sign.png";
			ImageIO.write(img, "png", new File(fr));
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	public static void Insign_process(String in)
	{
		try {
			int width = 300;
			int height = 100;

			BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
			Graphics2D g2d = img.createGraphics();

			// Smooth rendering
			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

			// Transparent background
			g2d.setComposite(AlphaComposite.Clear);
			g2d.fillRect(0, 0, width, height);
			g2d.setComposite(AlphaComposite.Src);

			//Signature style font (important)
			Font font = new Font("Segoe Script", Font.ITALIC, 28);
			g2d.setFont(font);

			// Color (black or blue looks real)
			g2d.setColor(Color.BLACK);

			// 👉 Draw signature (centered)
			FontMetrics fm = g2d.getFontMetrics();
			int x = 10;
			int y = (height - fm.getHeight()) / 2 + fm.getAscent();

			g2d.drawString(AgroCalculator.investorName, x, y);

			g2d.dispose();

			// Save image
			//String signPath = "G:\\BE2025-2026\\Market\\investor_sign.png";
			ImageIO.write(img, "png", new File(in));
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	public static void main(String args[]) throws IOException {
		
        Date mDate = new Date();
        DateFormat date = new SimpleDateFormat("dd/MM/yyyy");
        DateFormat time = new SimpleDateFormat("hh:mm:ss a");
        System.out.println("Date: " + date.format(mDate));
        System.out.println("Time: " + time.format(mDate));
	}
}
