package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class zwd {
    public static final cyd a = new Object();
    public static final dyd b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) aae.l(j, obj);
        if (list instanceof uwd) {
            unmodifiableList = ((uwd) list).g();
        } else if (cyd.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        aae.d(j, obj, unmodifiableList);
    }

    public abstract void b(ctd ctdVar, ctd ctdVar2, long j);
}
