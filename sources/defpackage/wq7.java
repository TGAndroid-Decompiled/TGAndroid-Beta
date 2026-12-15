package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class wq7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final er7 c;

    public wq7(er7 er7Var, InputStream inputStream, Socket socket) {
        this.c = er7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        er7 er7Var = this.c;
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
            ar7 ar7Var = new ar7(er7Var, new zq7((byte) 0), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                ar7Var.c();
            }
            er7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                er7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            er7.c(outputStream2);
            er7.c(inputStream);
            er7.c(socket);
            ((List) er7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            er7.c(outputStream2);
            er7.c(inputStream);
            er7.c(socket);
            ((List) er7Var.c.c).remove(this);
            throw th;
        }
        er7.c(inputStream);
        er7.c(socket);
        ((List) er7Var.c.c).remove(this);
    }
}
