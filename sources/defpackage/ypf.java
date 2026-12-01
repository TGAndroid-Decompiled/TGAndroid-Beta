package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ypf extends cqf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        upf upfVar;
        List list = (List) krf.g(obj2, j);
        int size = list.size();
        List list2 = (List) krf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof wpf) {
                list2 = new upf(size);
            } else if ((list2 instanceof tqf) && (list2 instanceof hpf)) {
                list2 = ((hpf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            krf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                krf.i(obj, j, arrayList);
                upfVar = arrayList;
            } else if (list2 instanceof irf) {
                irf irfVar = (irf) list2;
                upf upfVar2 = new upf(irfVar.size() + size);
                upfVar2.addAll(upfVar2.b.size(), irfVar);
                krf.i(obj, j, upfVar2);
                upfVar = upfVar2;
            } else if ((list2 instanceof tqf) && (list2 instanceof hpf)) {
                hpf hpfVar = (hpf) list2;
                if (!((pnf) hpfVar).a) {
                    list2 = hpfVar.zzg(list2.size() + size);
                    krf.i(obj, j, list2);
                }
            }
            list2 = upfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        krf.i(obj, j, list);
    }
}
