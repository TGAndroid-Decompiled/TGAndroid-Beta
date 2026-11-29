package defpackage;

import java.util.LinkedHashMap;
public final class yxd {
    public static lxd a(Object obj, Object obj2) {
        lxd lxdVar = (lxd) obj;
        lxd lxdVar2 = (lxd) obj2;
        if (!lxdVar2.isEmpty()) {
            if (!lxdVar.a) {
                if (lxdVar.isEmpty()) {
                    lxdVar = new lxd();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(lxdVar);
                    linkedHashMap.a = true;
                    lxdVar = linkedHashMap;
                }
            }
            lxdVar.b();
            if (!lxdVar2.isEmpty()) {
                lxdVar.putAll(lxdVar2);
            }
        }
        return lxdVar;
    }
}
