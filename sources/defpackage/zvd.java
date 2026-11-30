package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class zvd {
    public static final cxd a = new Object();
    public static final dxd b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) b9e.l(j, obj);
        if (list instanceof uvd) {
            unmodifiableList = ((uvd) list).g();
        } else if (cxd.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        b9e.d(j, obj, unmodifiableList);
    }

    public abstract void b(bsd bsdVar, bsd bsdVar2, long j);
}
