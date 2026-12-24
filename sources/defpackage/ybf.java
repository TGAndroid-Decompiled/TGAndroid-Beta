package defpackage;

import java.util.concurrent.Future;
public abstract class ybf {
    public static Object a(Future future) {
        Object obj;
        alf.s(future.isDone(), "Future was expected to be done: %s", future);
        boolean z = false;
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

    public static p06 b(Exception exc) {
        ?? obj = new Object();
        obj.m(exc);
        return obj;
    }

    public static q06 c(Object obj) {
        if (obj == null) {
            return q06.b;
        }
        return new q06(obj);
    }
}
