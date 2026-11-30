package defpackage;

import java.util.concurrent.Future;
public abstract class zre {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (future.isDone()) {
            while (true) {
                try {
                    obj = future.get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            return obj;
        }
        llb.g(y3f.a("Future was expected to be done: %s", future));
        return null;
    }

    public static fq5 b(RuntimeException runtimeException) {
        ?? obj = new Object();
        obj.m(runtimeException);
        return obj;
    }

    public static gq5 c(Object obj) {
        if (obj == null) {
            return gq5.b;
        }
        return new gq5(obj);
    }
}
