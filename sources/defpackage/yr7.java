package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class yr7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final gs7 c;

    public yr7(gs7 gs7Var, InputStream inputStream, Socket socket) {
        this.c = gs7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        gs7 gs7Var = this.c;
        Socket socket = this.b;
        OutputStream outputStream2 = null;
        try {
            try {
                outputStream = socket.getOutputStream();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            cs7 cs7Var = new cs7(gs7Var, new bs7(), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                cs7Var.c();
            }
            gs7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                gs7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            gs7.c(outputStream2);
            gs7.c(inputStream);
            gs7.c(socket);
            ((List) gs7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            gs7.c(outputStream2);
            gs7.c(inputStream);
            gs7.c(socket);
            ((List) gs7Var.c.c).remove(this);
            throw th;
        }
        gs7.c(inputStream);
        gs7.c(socket);
        ((List) gs7Var.c.c).remove(this);
    }
}
