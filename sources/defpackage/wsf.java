package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class wsf extends atf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        ssf ssfVar;
        List list = (List) iuf.g(obj2, j);
        int size = list.size();
        List list2 = (List) iuf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof usf) {
                list2 = new ssf(size);
            } else if ((list2 instanceof rtf) && (list2 instanceof fsf)) {
                list2 = ((fsf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            iuf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                iuf.i(obj, j, arrayList);
                ssfVar = arrayList;
            } else if (list2 instanceof guf) {
                guf gufVar = (guf) list2;
                ssf ssfVar2 = new ssf(gufVar.size() + size);
                ssfVar2.addAll(ssfVar2.b.size(), gufVar);
                iuf.i(obj, j, ssfVar2);
                ssfVar = ssfVar2;
            } else if ((list2 instanceof rtf) && (list2 instanceof fsf)) {
                fsf fsfVar = (fsf) list2;
                if (!((nqf) fsfVar).a) {
                    list2 = fsfVar.zzg(list2.size() + size);
                    iuf.i(obj, j, list2);
                }
            }
            list2 = ssfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        iuf.i(obj, j, list);
    }
}
