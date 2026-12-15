package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class z6f extends p6f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(d3f d3fVar, d3f d3fVar2, long j) {
        ArrayList arrayList;
        List list = (List) zff.l(d3fVar2, j);
        int size = list.size();
        List list2 = (List) zff.l(d3fVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof u6f) {
                list2 = new f6f(size);
            } else if ((list2 instanceof obf) && (list2 instanceof a5f)) {
                list2 = ((a5f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            zff.d(j, d3fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                zff.d(j, d3fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof kff) {
                kff kffVar = (kff) list2;
                List f6fVar = new f6f(kffVar.a.size() + size);
                f6fVar.addAll(kffVar);
                zff.d(j, d3fVar, f6fVar);
                arrayList = f6fVar;
            } else if ((list2 instanceof obf) && (list2 instanceof a5f)) {
                a5f a5fVar = (a5f) list2;
                if (!a5fVar.zza()) {
                    list2 = a5fVar.zza(list2.size() + size);
                    zff.d(j, d3fVar, list2);
                }
            }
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
        zff.d(j, d3fVar, list);
    }
}
