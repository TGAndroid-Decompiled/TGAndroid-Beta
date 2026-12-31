package defpackage;

import java.io.Closeable;
public abstract class xmh {
    public static final void a(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                gwh.a(th, th2);
            }
        }
    }
}
