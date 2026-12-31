package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class zsi extends dti {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        vsi vsiVar;
        List list = (List) lui.g(obj2, j);
        int size = list.size();
        List list2 = (List) lui.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof xsi) {
                list2 = new vsi(size);
            } else if ((list2 instanceof uti) && (list2 instanceof isi)) {
                list2 = ((isi) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            lui.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                lui.i(obj, j, arrayList);
                vsiVar = arrayList;
            } else if (list2 instanceof jui) {
                jui juiVar = (jui) list2;
                vsi vsiVar2 = new vsi(juiVar.size() + size);
                vsiVar2.addAll(vsiVar2.b.size(), juiVar);
                lui.i(obj, j, vsiVar2);
                vsiVar = vsiVar2;
            } else if ((list2 instanceof uti) && (list2 instanceof isi)) {
                isi isiVar = (isi) list2;
                if (!((qqi) isiVar).a) {
                    list2 = isiVar.zzg(list2.size() + size);
                    lui.i(obj, j, list2);
                }
            }
            list2 = vsiVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        lui.i(obj, j, list);
    }
}
