package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class w8e extends w9f {
    public final ufb a = new ufb((byte) 16);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        ufb ufbVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ufbVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) ufbVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new l8e(exc));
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
