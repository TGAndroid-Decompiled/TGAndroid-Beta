package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class x19 {
    public static final x19 c = new x19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rfd a = new rfd((byte) 1);

    public final oz9 a(Class cls) {
        boolean z;
        x94 x94Var;
        oz9 w;
        Class cls2;
        jv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        oz9 oz9Var = (oz9) concurrentHashMap.get(cls);
        if (oz9Var == null) {
            Class cls3 = rz9.a;
            x94 x94Var2 = null;
            if (!rx4.class.isAssignableFrom(cls) && (cls2 = rz9.a) != null && !cls2.isAssignableFrom(cls)) {
                nf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            e89 a = ((co6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (rx4.class.isAssignableFrom(cls)) {
                    w = new ta7(rz9.c, y94.a, a.a);
                } else {
                    sfc sfcVar = rz9.b;
                    x94 x94Var3 = y94.b;
                    if (x94Var3 != null) {
                        w = new ta7(sfcVar, x94Var3, a.a);
                    } else {
                        jnb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (rx4.class.isAssignableFrom(cls)) {
                up7 up7Var = vp7.b;
                eb6 eb6Var = fb6.b;
                sfc sfcVar2 = rz9.c;
                if (np8.F(a.a()) != 1) {
                    x94Var2 = y94.a;
                }
                w = x97.w(a, up7Var, eb6Var, sfcVar2, x94Var2, ho6.b);
            } else {
                up7 up7Var2 = vp7.a;
                eb6 eb6Var2 = fb6.a;
                sfc sfcVar3 = rz9.b;
                if (np8.F(a.a()) != 1) {
                    x94 x94Var4 = y94.b;
                    if (x94Var4 != null) {
                        x94Var = x94Var4;
                    } else {
                        jnb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    x94Var = null;
                }
                w = x97.w(a, up7Var2, eb6Var2, sfcVar3, x94Var, ho6.a);
            }
            oz9 oz9Var2 = (oz9) concurrentHashMap.putIfAbsent(cls, w);
            if (oz9Var2 != null) {
                return oz9Var2;
            }
            return w;
        }
        return oz9Var;
    }
}
