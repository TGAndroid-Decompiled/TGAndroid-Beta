package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class wyf extends azf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        syf syfVar;
        List list = (List) i0g.g(obj2, j);
        int size = list.size();
        List list2 = (List) i0g.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof uyf) {
                list2 = new syf(size);
            } else if ((list2 instanceof rzf) && (list2 instanceof fyf)) {
                list2 = ((fyf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            i0g.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                i0g.i(obj, j, arrayList);
                syfVar = arrayList;
            } else if (list2 instanceof g0g) {
                g0g g0gVar = (g0g) list2;
                syf syfVar2 = new syf(g0gVar.size() + size);
                syfVar2.addAll(syfVar2.b.size(), g0gVar);
                i0g.i(obj, j, syfVar2);
                syfVar = syfVar2;
            } else if ((list2 instanceof rzf) && (list2 instanceof fyf)) {
                fyf fyfVar = (fyf) list2;
                if (!((nwf) fyfVar).a) {
                    list2 = fyfVar.zzg(list2.size() + size);
                    i0g.i(obj, j, list2);
                }
            }
            list2 = syfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        i0g.i(obj, j, list);
    }
}
