package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class z0e extends wzd {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(zvd zvdVar, zvd zvdVar2, long j) {
        ArrayList arrayList;
        List list = (List) xce.l(j, zvdVar2);
        int size = list.size();
        List list2 = (List) xce.l(j, zvdVar);
        if (list2.isEmpty()) {
            if (list2 instanceof rzd) {
                list2 = new gzd(size);
            } else {
                list2 = new ArrayList(size);
            }
            xce.d(j, zvdVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof hce) {
                hce hceVar = (hce) list2;
                List gzdVar = new gzd(hceVar.a.size() + size);
                gzdVar.addAll(hceVar);
                arrayList = gzdVar;
            }
            xce.d(j, zvdVar, arrayList);
            list2 = arrayList;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        xce.d(j, zvdVar, list);
    }
}
