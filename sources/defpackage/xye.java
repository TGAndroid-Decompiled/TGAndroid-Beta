package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class xye extends nye {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(bve bveVar, bve bveVar2, long j) {
        ArrayList arrayList;
        List list = (List) x7f.l(bveVar2, j);
        int size = list.size();
        List list2 = (List) x7f.l(bveVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof sye) {
                list2 = new dye(size);
            } else if ((list2 instanceof m3f) && (list2 instanceof ywe)) {
                list2 = ((ywe) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            x7f.d(j, bveVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                x7f.d(j, bveVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof i7f) {
                i7f i7fVar = (i7f) list2;
                List dyeVar = new dye(i7fVar.a.size() + size);
                dyeVar.addAll(i7fVar);
                x7f.d(j, bveVar, dyeVar);
                arrayList = dyeVar;
            } else if ((list2 instanceof m3f) && (list2 instanceof ywe)) {
                ywe yweVar = (ywe) list2;
                if (!yweVar.zza()) {
                    list2 = yweVar.zza(list2.size() + size);
                    x7f.d(j, bveVar, list2);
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
        x7f.d(j, bveVar, list);
    }
}
