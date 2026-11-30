package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class zof extends dpf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        vof vofVar;
        List list = (List) lqf.g(obj2, j);
        int size = list.size();
        List list2 = (List) lqf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof xof) {
                list2 = new vof(size);
            } else if ((list2 instanceof upf) && (list2 instanceof iof)) {
                list2 = ((iof) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            lqf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                lqf.i(obj, j, arrayList);
                vofVar = arrayList;
            } else if (list2 instanceof jqf) {
                jqf jqfVar = (jqf) list2;
                vof vofVar2 = new vof(jqfVar.size() + size);
                vofVar2.addAll(vofVar2.b.size(), jqfVar);
                lqf.i(obj, j, vofVar2);
                vofVar = vofVar2;
            } else if ((list2 instanceof upf) && (list2 instanceof iof)) {
                iof iofVar = (iof) list2;
                if (!((qmf) iofVar).a) {
                    list2 = iofVar.zzg(list2.size() + size);
                    lqf.i(obj, j, list2);
                }
            }
            list2 = vofVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        lqf.i(obj, j, list);
    }
}
