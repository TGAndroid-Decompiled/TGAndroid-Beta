package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class y8f {
    public static q8f a(Object obj, Object obj2) {
        q8f q8fVar = (q8f) obj;
        q8f q8fVar2 = (q8f) obj2;
        if (!q8fVar2.isEmpty()) {
            if (!q8fVar.a) {
                if (q8fVar.isEmpty()) {
                    q8fVar = new q8f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(q8fVar);
                    linkedHashMap.a = true;
                    q8fVar = linkedHashMap;
                }
            }
            q8fVar.c();
            if (!q8fVar2.isEmpty()) {
                q8fVar.putAll(q8fVar2);
            }
        }
        return q8fVar;
    }

    public static void b(Object obj, Object obj2) {
        q8f q8fVar = (q8f) obj;
        if (obj2 == null) {
            if (!q8fVar.isEmpty()) {
                Iterator it = q8fVar.entrySet().iterator();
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
        nfc.e();
    }
}
