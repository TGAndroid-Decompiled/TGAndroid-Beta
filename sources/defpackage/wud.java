package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class wud extends PhantomReference {
    public final Set a;
    public final sv b;

    public wud(xi2 xi2Var, ReferenceQueue referenceQueue, Set set, sv svVar) {
        super(xi2Var, referenceQueue);
        this.a = set;
        this.b = svVar;
    }
}
