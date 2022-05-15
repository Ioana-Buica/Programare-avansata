package jsch;

import com.jcraft.jsch.*;

public class Jsch {

    private static String remoteHost = "HOST_NAME";
    private static String username = "USERNAME";
    private static String password = "PASSWORD";
    private static String filepath = "C:\\Users\\Io\\Desktop\\scoala\\Prog. avansata\\file.svg";
    private static String webDestination = "DESTINATION";

    public static void main(String[] args) {
        ChannelSftp channelSftp = null;

        try {
            channelSftp = setupJsch();
        } catch (JSchException e) {
            e.printStackTrace();
        }
        try {
            channelSftp.connect();
        } catch (JSchException e) {
            e.printStackTrace();
        }

        try {
            channelSftp.put(filepath, webDestination);
        } catch (SftpException e) {
            e.printStackTrace();
        }
        channelSftp.exit();
    }

    private static ChannelSftp setupJsch() throws JSchException {
        JSch jsch = new JSch();

        Session jschSession = jsch.getSession(username, remoteHost);
        jschSession.setPassword(password);

        jschSession.connect();

        return (ChannelSftp) jschSession.openChannel("sftp");
    }
}
