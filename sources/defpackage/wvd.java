package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class wvd extends tud {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(vqd vqdVar, vqd vqdVar2, long j) {
        ArrayList arrayList;
        List list = (List) v7e.l(j, vqdVar2);
        int size = list.size();
        List list2 = (List) v7e.l(j, vqdVar);
        if (list2.isEmpty()) {
            if (list2 instanceof oud) {
                list2 = new cud(size);
            } else {
                list2 = new ArrayList(size);
            }
            v7e.d(j, vqdVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof f7e) {
                f7e f7eVar = (f7e) list2;
                List cudVar = new cud(f7eVar.a.size() + size);
                cudVar.addAll(f7eVar);
                arrayList = cudVar;
            }
            v7e.d(j, vqdVar, arrayList);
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
        v7e.d(j, vqdVar, list);
    }
}
