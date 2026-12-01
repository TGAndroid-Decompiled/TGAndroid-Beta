package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class y96 implements j06 {
    public final j06 a;
    public final x96 b;

    public y96(j06 j06Var) {
        dib dibVar = dib.a;
        this.a = j06Var;
        this.b = new x96(dib.b, j06Var.d());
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
            a.i(x96Var, i, dib.a, key);
            i += 2;
            a.i(x96Var, i2, this.a, value);
        }
        a.l(x96Var);
    }

    @Override
    public final Object c(pqf pqfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        pqf a = pqfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                dib dibVar = dib.a;
                x96 x96Var = this.b;
                Object k2 = a.k(x96Var, i, dibVar, null);
                int b2 = a.b(x96Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    j06 j06Var = this.a;
                    if (containsKey && !(j06Var.d().e() instanceof er8)) {
                        k = a.k(x96Var, b2, j06Var, bo6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(x96Var, b2, j06Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    vka.i(m00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final lda d() {
        return this.b;
    }
}
