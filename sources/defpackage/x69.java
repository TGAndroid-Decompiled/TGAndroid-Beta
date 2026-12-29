package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class x69 {
    public static final x69 c = new x69();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final oag a = new oag((byte) 1);

    public final e4a a(Class cls) {
        boolean z;
        ob4 ob4Var;
        e4a w;
        Class cls2;
        qy5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        e4a e4aVar = (e4a) concurrentHashMap.get(cls);
        if (e4aVar == null) {
            Class cls3 = h4a.a;
            ob4 ob4Var2 = null;
            if (!c05.class.isAssignableFrom(cls) && (cls2 = h4a.a) != null && !cls2.isAssignableFrom(cls)) {
                ej6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            dd9 a = ((tr6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (c05.class.isAssignableFrom(cls)) {
                    w = new ce7(h4a.c, pb4.a, a.a);
                } else {
                    o8f o8fVar = h4a.b;
                    ob4 ob4Var3 = pb4.b;
                    if (ob4Var3 != null) {
                        w = new ce7(o8fVar, ob4Var3, a.a);
                    } else {
                        rfe.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (c05.class.isAssignableFrom(cls)) {
                rt7 rt7Var = st7.b;
                ge6 ge6Var = he6.b;
                o8f o8fVar2 = h4a.c;
                if (nu8.F(a.a()) != 1) {
                    ob4Var2 = pb4.a;
                }
                w = fd7.w(a, rt7Var, ge6Var, o8fVar2, ob4Var2, zr6.b);
            } else {
                rt7 rt7Var2 = st7.a;
                ge6 ge6Var2 = he6.a;
                o8f o8fVar3 = h4a.b;
                if (nu8.F(a.a()) != 1) {
                    ob4 ob4Var4 = pb4.b;
                    if (ob4Var4 != null) {
                        ob4Var = ob4Var4;
                    } else {
                        rfe.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    ob4Var = null;
                }
                w = fd7.w(a, rt7Var2, ge6Var2, o8fVar3, ob4Var, zr6.a);
            }
            e4a e4aVar2 = (e4a) concurrentHashMap.putIfAbsent(cls, w);
            if (e4aVar2 != null) {
                return e4aVar2;
            }
            return w;
        }
        return e4aVar;
    }
}
