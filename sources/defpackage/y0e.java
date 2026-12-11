package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class y0e extends PhantomReference {
    public final Set a;
    public final ow b;

    public y0e(nk2 nk2Var, ReferenceQueue referenceQueue, Set set, ow owVar) {
        super(nk2Var, referenceQueue);
        this.a = set;
        this.b = owVar;
    }
}
