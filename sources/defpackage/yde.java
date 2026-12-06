package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class yde extends dff {
    public final cxa b = new cxa((byte) 17);

    @Override
    public final void b(Exception exc) {
        exc.printStackTrace();
        cxa cxaVar = this.b;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) cxaVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) cxaVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new nde(exc));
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
