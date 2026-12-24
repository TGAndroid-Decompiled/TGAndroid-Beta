package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class zd6 implements h46 {
    public final h46 a;
    public final yd6 b;

    public zd6(h46 h46Var) {
        gpb gpbVar = gpb.a;
        this.a = h46Var;
        this.b = new yd6(gpb.b, h46Var.d());
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        yd6 yd6Var = this.b;
        k40 a = k40Var.a(yd6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(yd6Var, i, gpb.a, key);
            i += 2;
            a.i(yd6Var, i2, this.a, value);
        }
        a.l(yd6Var);
    }

    @Override
    public final Object c(kzf kzfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        kzf b = kzfVar.b(d());
        while (true) {
            int c = b.c(d());
            if (c != -1) {
                int i = c + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                gpb gpbVar = gpb.a;
                yd6 yd6Var = this.b;
                Object k2 = b.k(yd6Var, i, gpbVar, null);
                int c2 = b.c(yd6Var);
                if (c2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    h46 h46Var = this.a;
                    if (containsKey && !(h46Var.d().e() instanceof dx8)) {
                        k = b.k(yd6Var, c2, h46Var, ss6.a(linkedHashMap2, k2));
                    } else {
                        k = b.k(yd6Var, c2, h46Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    ila.j(o40.i(i, c2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                b.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final nja d() {
        return this.b;
    }
}
