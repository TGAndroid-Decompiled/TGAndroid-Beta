package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class wda extends yda {
    public static List a(rda rdaVar) {
        rdaVar.getClass();
        Iterator it = rdaVar.iterator();
        if (!it.hasNext()) {
            return a54.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kn2.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
