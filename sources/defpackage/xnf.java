package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class xnf {
    public static final tnf a = new Object();
    public static final vnf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) fpf.g(obj, j);
        if (list instanceof rnf) {
            unmodifiableList = ((rnf) list).zzd();
        } else if (!tnf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof oof) && (list instanceof cnf)) {
                klf klfVar = (klf) ((cnf) list);
                boolean z = klfVar.a;
                if (z && z) {
                    klfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        fpf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
