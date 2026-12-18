package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class y5g {
    public static final u5g a = new Object();
    public static final w5g b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) g7g.g(obj, j);
        if (list instanceof s5g) {
            unmodifiableList = ((s5g) list).zzd();
        } else if (!u5g.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof p6g) && (list instanceof d5g)) {
                l3g l3gVar = (l3g) ((d5g) list);
                boolean z = l3gVar.a;
                if (z && z) {
                    l3gVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        g7g.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
