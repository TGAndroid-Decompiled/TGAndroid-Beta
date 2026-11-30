package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class x76 implements iy5 {
    public final iy5 a;
    public final w76 b;

    public x76(iy5 iy5Var) {
        rfb rfbVar = rfb.a;
        this.a = iy5Var;
        this.b = new w76(rfb.b, iy5Var.d());
    }

    @Override
    public final void b(c30 c30Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        w76 w76Var = this.b;
        c30 a = c30Var.a(w76Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(w76Var, i, rfb.a, key);
            i += 2;
            a.i(w76Var, i2, this.a, value);
        }
        a.l(w76Var);
    }

    @Override
    public final Object c(vnf vnfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        vnf a = vnfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                rfb rfbVar = rfb.a;
                w76 w76Var = this.b;
                Object k2 = a.k(w76Var, i, rfbVar, null);
                int b2 = a.b(w76Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    iy5 iy5Var = this.a;
                    if (containsKey && !(iy5Var.d().e() instanceof so8)) {
                        k = a.k(w76Var, b2, iy5Var, zl6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(w76Var, b2, iy5Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    p0b.a(b00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final bba d() {
        return this.b;
    }
}
