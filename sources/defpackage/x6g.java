package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class x6g extends b7g {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        t6g t6gVar;
        List list = (List) j8g.g(obj2, j);
        int size = list.size();
        List list2 = (List) j8g.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof v6g) {
                list2 = new t6g(size);
            } else if ((list2 instanceof s7g) && (list2 instanceof g6g)) {
                list2 = ((g6g) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            j8g.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                j8g.i(obj, j, arrayList);
                t6gVar = arrayList;
            } else if (list2 instanceof h8g) {
                h8g h8gVar = (h8g) list2;
                t6g t6gVar2 = new t6g(h8gVar.size() + size);
                t6gVar2.addAll(t6gVar2.b.size(), h8gVar);
                j8g.i(obj, j, t6gVar2);
                t6gVar = t6gVar2;
            } else if ((list2 instanceof s7g) && (list2 instanceof g6g)) {
                g6g g6gVar = (g6g) list2;
                if (!((o4g) g6gVar).a) {
                    list2 = g6gVar.zzg(list2.size() + size);
                    j8g.i(obj, j, list2);
                }
            }
            list2 = t6gVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        j8g.i(obj, j, list);
    }
}
