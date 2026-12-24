package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class wlf {
    public static olf a(Object obj, Object obj2) {
        olf olfVar = (olf) obj;
        olf olfVar2 = (olf) obj2;
        if (!olfVar2.isEmpty()) {
            if (!olfVar.a) {
                if (olfVar.isEmpty()) {
                    olfVar = new olf();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(olfVar);
                    linkedHashMap.a = true;
                    olfVar = linkedHashMap;
                }
            }
            olfVar.c();
            if (!olfVar2.isEmpty()) {
                olfVar.putAll(olfVar2);
            }
        }
        return olfVar;
    }

    public static void b(Object obj, Object obj2) {
        olf olfVar = (olf) obj;
        if (obj2 == null) {
            if (!olfVar.isEmpty()) {
                Iterator it = olfVar.entrySet().iterator();
                if (!it.hasNext()) {
                    return;
                }
                Map.Entry entry = (Map.Entry) it.next();
                entry.getKey();
                entry.getValue();
                throw new NoSuchMethodError();
            }
            return;
        }
        w5c.o();
    }
}
