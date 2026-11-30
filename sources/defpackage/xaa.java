package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class xaa extends zaa {
    public static List a(saa saaVar) {
        saaVar.getClass();
        Iterator it = saaVar.iterator();
        if (!it.hasNext()) {
            return g34.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return cm2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
