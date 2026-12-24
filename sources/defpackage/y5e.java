package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class y5e {
    public static final a7e a = new Object();
    public static final b7e b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) yie.l(j, obj);
        if (list instanceof t5e) {
            unmodifiableList = ((t5e) list).h();
        } else if (a7e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        yie.d(j, obj, unmodifiableList);
    }

    public abstract void b(b2e b2eVar, b2e b2eVar2, long j);
}
