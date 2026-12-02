package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class y19 {
    public static final y19 c = new y19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final sfd a = new sfd((byte) 1);

    public final pz9 a(Class cls) {
        boolean z;
        x94 x94Var;
        pz9 w;
        Class cls2;
        kv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        pz9 pz9Var = (pz9) concurrentHashMap.get(cls);
        if (pz9Var == null) {
            Class cls3 = sz9.a;
            x94 x94Var2 = null;
            if (!sx4.class.isAssignableFrom(cls) && (cls2 = sz9.a) != null && !cls2.isAssignableFrom(cls)) {
                of6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            f89 a = ((do6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (sx4.class.isAssignableFrom(cls)) {
                    w = new ua7(sz9.c, y94.a, a.a);
                } else {
                    tfc tfcVar = sz9.b;
                    x94 x94Var3 = y94.b;
                    if (x94Var3 != null) {
                        w = new ua7(tfcVar, x94Var3, a.a);
                    } else {
                        knb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (sx4.class.isAssignableFrom(cls)) {
                vp7 vp7Var = wp7.b;
                fb6 fb6Var = gb6.b;
                tfc tfcVar2 = sz9.c;
                if (op8.F(a.a()) != 1) {
                    x94Var2 = y94.a;
                }
                w = y97.w(a, vp7Var, fb6Var, tfcVar2, x94Var2, io6.b);
            } else {
                vp7 vp7Var2 = wp7.a;
                fb6 fb6Var2 = gb6.a;
                tfc tfcVar3 = sz9.b;
                if (op8.F(a.a()) != 1) {
                    x94 x94Var4 = y94.b;
                    if (x94Var4 != null) {
                        x94Var = x94Var4;
                    } else {
                        knb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    x94Var = null;
                }
                w = y97.w(a, vp7Var2, fb6Var2, tfcVar3, x94Var, io6.a);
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
