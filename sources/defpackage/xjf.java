package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class xjf extends njf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(bgf bgfVar, bgf bgfVar2, long j) {
        ArrayList arrayList;
        List list = (List) wsf.l(bgfVar2, j);
        int size = list.size();
        List list2 = (List) wsf.l(bgfVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof sjf) {
                list2 = new djf(size);
            } else if ((list2 instanceof lof) && (list2 instanceof yhf)) {
                list2 = ((yhf) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            wsf.d(j, bgfVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                wsf.d(j, bgfVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof hsf) {
                hsf hsfVar = (hsf) list2;
                List djfVar = new djf(hsfVar.a.size() + size);
                djfVar.addAll(hsfVar);
                wsf.d(j, bgfVar, djfVar);
                arrayList = djfVar;
            } else if ((list2 instanceof lof) && (list2 instanceof yhf)) {
                yhf yhfVar = (yhf) list2;
                if (!yhfVar.zza()) {
                    list2 = yhfVar.zza(list2.size() + size);
                    wsf.d(j, bgfVar, list2);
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
        wsf.d(j, bgfVar, list);
    }
}
