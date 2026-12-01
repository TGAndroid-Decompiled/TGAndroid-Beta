package defpackage;

import java.io.Closeable;
public abstract class z1e {
    public static final void a(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                iqe.a(th, th2);
            }
        }
    }
}
