package action;

import java.io.File;
import java.io.IOException;
import java.util.Properties;

import db.DBQuery;
import util.FileUtil;
import util.PasswordHash;

/**
 * 实现登陆功能
 * 
 * @author huzhp
 *
 */
public class LoginAction {
	/**
	 * 声明用户名，密码 此处采用文件存储
	 */
	private static String username = null;
	private String password = null;
	private Properties userPro = null;
	private File file = null;

	public LoginAction(String username, String password) {
		super();
		this.setUsername(username);
		this.setPassword(password);
	}

	/**
	 * 验证用户名和密码
	 * 
	 * @return
	 */
	public boolean isLogin() {
		// TODO Auto-generated method stub
		boolean isLogin = false;
		if (checkUser()) {
			// 链接数据库
			/*****************/
			isLogin = true;
		}
		return isLogin;
	}

	private boolean checkUser() {
		// TODO Auto-generated method stub
		boolean check = false;

		synchronized (FileUtil.class) {
			userPro = new Properties();
			file = new File("User.properties");
			FileUtil.loadPro(userPro, file);

			String storedPassword = userPro.getProperty(this.getUsername());
			check = PasswordHash.matches(this.password, storedPassword);
			if (check && PasswordHash.isLegacy(storedPassword)) {
				userPro.setProperty(this.getUsername(), PasswordHash.create(this.password));
				try {
					FileUtil.storePro(userPro, file);
				} catch (IOException e) {
					System.err.println("Could not upgrade the local password file.");
				}
			}
		}
		return check;
	}

	/**
	 * @return the username
	 */
	public static String getUsername() {
		return username;
	}

	/**
	 * @param username
	 *            the username to set
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param password
	 *            the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @return the userPro
	 */
	public Properties getUserPro() {
		return userPro;
	}

	/**
	 * @param userPro the userPro to set
	 */
	public void setUserPro(Properties userPro) {
		this.userPro = userPro;
	}

	/**
	 * @return the file
	 */
	public File getFile() {
		return file;
	}

	/**
	 * @param file the file to set
	 */
	public void setFile(File file) {
		this.file = file;
	}
	
}
