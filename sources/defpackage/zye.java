package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class zye {
    public static final jze a = new Object();
    public static final xze b = new Object();

    public abstract void a(nve nveVar, nve nveVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) j8f.l(obj, j);
        if (list instanceof eze) {
            unmodifiableList = ((eze) list).zze();
        } else if (!jze.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof y3f) && (list instanceof kxe)) {
                kxe kxeVar = (kxe) list;
                if (kxeVar.zza()) {
                    kxeVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        j8f.d(j, obj, unmodifiableList);
    }
}
