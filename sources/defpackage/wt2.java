package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class wt2 implements vba {
    public final AtomicReference a;

    public wt2(eca ecaVar) {
        this.a = new AtomicReference(ecaVar);
    }

    @Override
    public final Iterator iterator() {
        vba vbaVar = (vba) this.a.getAndSet(null);
        if (vbaVar != null) {
            return vbaVar.iterator();
        }
        une.b("This sequence can be consumed only once.");
        return null;
    }
}
