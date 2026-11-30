package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class w0f {
    public static o0f a(Object obj, Object obj2) {
        o0f o0fVar = (o0f) obj;
        o0f o0fVar2 = (o0f) obj2;
        if (!o0fVar2.isEmpty()) {
            if (!o0fVar.a) {
                if (o0fVar.isEmpty()) {
                    o0fVar = new o0f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(o0fVar);
                    linkedHashMap.a = true;
                    o0fVar = linkedHashMap;
                }
            }
            o0fVar.c();
            if (!o0fVar2.isEmpty()) {
                o0fVar.putAll(o0fVar2);
            }
        }
        return o0fVar;
    }

    public static void b(Object obj, Object obj2) {
        o0f o0fVar = (o0f) obj;
        if (obj2 == null) {
            if (!o0fVar.isEmpty()) {
                Iterator it = o0fVar.entrySet().iterator();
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
        wtb.o();
    }
}
