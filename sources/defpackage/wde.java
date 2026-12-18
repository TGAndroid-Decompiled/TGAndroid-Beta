package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class wde extends uce {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(x8e x8eVar, x8e x8eVar2, long j) {
        ArrayList arrayList;
        List list = (List) vpe.l(j, x8eVar2);
        int size = list.size();
        List list2 = (List) vpe.l(j, x8eVar);
        if (list2.isEmpty()) {
            if (list2 instanceof pce) {
                list2 = new ece(size);
            } else {
                list2 = new ArrayList(size);
            }
            vpe.d(j, x8eVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof fpe) {
                fpe fpeVar = (fpe) list2;
                List eceVar = new ece(fpeVar.a.size() + size);
                eceVar.addAll(fpeVar);
                arrayList = eceVar;
            }
            vpe.d(j, x8eVar, arrayList);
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
        vpe.d(j, x8eVar, list);
    }
}
