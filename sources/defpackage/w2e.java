package defpackage;

import java.util.LinkedHashMap;
public final class w2e {
    public static j2e a(Object obj, Object obj2) {
        j2e j2eVar = (j2e) obj;
        j2e j2eVar2 = (j2e) obj2;
        if (!j2eVar2.isEmpty()) {
            if (!j2eVar.a) {
                if (j2eVar.isEmpty()) {
                    j2eVar = new j2e();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(j2eVar);
                    linkedHashMap.a = true;
                    j2eVar = linkedHashMap;
                }
            }
            j2eVar.b();
            if (!j2eVar2.isEmpty()) {
                j2eVar.putAll(j2eVar2);
            }
        }
        return j2eVar;
    }
}
