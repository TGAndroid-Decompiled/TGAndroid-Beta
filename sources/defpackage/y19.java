package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class y19 {
    public static final y19 c = new y19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rfd a = new rfd((byte) 1);

    public final pz9 a(Class cls) {
        boolean z;
        y94 y94Var;
        pz9 w;
        Class cls2;
        lv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        pz9 pz9Var = (pz9) concurrentHashMap.get(cls);
        if (pz9Var == null) {
            Class cls3 = sz9.a;
            y94 y94Var2 = null;
            if (!tx4.class.isAssignableFrom(cls) && (cls2 = sz9.a) != null && !cls2.isAssignableFrom(cls)) {
                pf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            f89 a = ((eo6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (tx4.class.isAssignableFrom(cls)) {
                    w = new va7(sz9.c, z94.a, a.a);
                } else {
                    tfc tfcVar = sz9.b;
                    y94 y94Var3 = z94.b;
                    if (y94Var3 != null) {
                        w = new va7(tfcVar, y94Var3, a.a);
                    } else {
                        knb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (tx4.class.isAssignableFrom(cls)) {
                vp7 vp7Var = wp7.b;
                gb6 gb6Var = hb6.b;
                tfc tfcVar2 = sz9.c;
                if (op8.F(a.a()) != 1) {
                    y94Var2 = z94.a;
                }
                w = z97.w(a, vp7Var, gb6Var, tfcVar2, y94Var2, jo6.b);
            } else {
                vp7 vp7Var2 = wp7.a;
                gb6 gb6Var2 = hb6.a;
                tfc tfcVar3 = sz9.b;
                if (op8.F(a.a()) != 1) {
                    y94 y94Var4 = z94.b;
                    if (y94Var4 != null) {
                        y94Var = y94Var4;
                    } else {
                        knb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    y94Var = null;
                }
                w = z97.w(a, vp7Var2, gb6Var2, tfcVar3, y94Var, jo6.a);
            }
            pz9 pz9Var2 = (pz9) concurrentHashMap.putIfAbsent(cls, w);
            if (pz9Var2 != null) {
                return pz9Var2;
            }
            return w;
        }
        return pz9Var;
    }
}
