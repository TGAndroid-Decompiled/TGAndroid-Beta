package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class y96 implements i06 {
    public final i06 a;
    public final x96 b;

    public y96(i06 i06Var) {
        aib aibVar = aib.a;
        this.a = i06Var;
        this.b = new x96(aib.b, i06Var.d());
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        x96 x96Var = this.b;
        m30 a = m30Var.a(x96Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(x96Var, i, aib.a, key);
            i += 2;
            a.i(x96Var, i2, this.a, value);
        }
        a.l(x96Var);
    }

    @Override
    public final Object c(mqf mqfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        mqf a = mqfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                aib aibVar = aib.a;
                x96 x96Var = this.b;
                Object k2 = a.k(x96Var, i, aibVar, null);
                int b2 = a.b(x96Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    i06 i06Var = this.a;
                    if (containsKey && !(i06Var.d().e() instanceof br8)) {
                        k = a.k(x96Var, b2, i06Var, ao6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(x96Var, b2, i06Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    ska.i(m00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final ida d() {
        return this.b;
    }
}
