package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class z2h extends h6i {
    public final ck9 a = new ck9((byte) 24);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        ck9 ck9Var = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ck9Var.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) ck9Var.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new o2h(exc));
        if (list == null) {
            return;
        }
        synchronized (list) {
            for (Throwable th : list) {
                System.err.print("Suppressed: ");
                th.printStackTrace();
            }
        }
    }
}
