package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public abstract class xda extends zda {
    public static List a(sda sdaVar) {
        sdaVar.getClass();
        Iterator it = sdaVar.iterator();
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
