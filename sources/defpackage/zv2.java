package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class zv2 implements eja {
    public final AtomicReference a;

    public zv2(kja kjaVar) {
        this.a = new AtomicReference(kjaVar);
    }

    @Override
    public final Iterator iterator() {
        eja ejaVar = (eja) this.a.getAndSet(null);
        if (ejaVar != null) {
            return ejaVar.iterator();
        }
        cub.b("This sequence can be consumed only once.");
        return null;
    }
}
