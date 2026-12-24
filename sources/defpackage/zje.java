package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class zje extends clf {
    public final awb b = new awb((byte) 14);

    @Override
    public final void b(Exception exc) {
        exc.printStackTrace();
        awb awbVar = this.b;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) awbVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) awbVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new oje(exc));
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
