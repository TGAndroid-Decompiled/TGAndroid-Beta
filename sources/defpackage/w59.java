package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class w59 {
    public static final w59 c = new w59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ekd a = new ekd((byte) 1);

    public final f3a a(Class cls) {
        boolean z;
        va4 va4Var;
        f3a w;
        Class cls2;
        by5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        f3a f3aVar = (f3a) concurrentHashMap.get(cls);
        if (f3aVar == null) {
            Class cls3 = i3a.a;
            va4 va4Var2 = null;
            if (!cz4.class.isAssignableFrom(cls) && (cls2 = i3a.a) != null && !cls2.isAssignableFrom(cls)) {
                ji6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            ac9 a = ((zq6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (cz4.class.isAssignableFrom(cls)) {
                    w = new fd7(i3a.c, wa4.a, a.a);
                } else {
                    dkc dkcVar = i3a.b;
                    va4 va4Var3 = wa4.b;
                    if (va4Var3 != null) {
                        w = new fd7(dkcVar, va4Var3, a.a);
                    } else {
                        vrb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (cz4.class.isAssignableFrom(cls)) {
                is7 is7Var = js7.b;
                ae6 ae6Var = be6.b;
                dkc dkcVar2 = i3a.c;
                if (ft8.F(a.a()) != 1) {
                    va4Var2 = wa4.a;
                }
                w = jc7.w(a, is7Var, ae6Var, dkcVar2, va4Var2, er6.b);
            } else {
                is7 is7Var2 = js7.a;
                ae6 ae6Var2 = be6.a;
                dkc dkcVar3 = i3a.b;
                if (ft8.F(a.a()) != 1) {
                    va4 va4Var4 = wa4.b;
                    if (va4Var4 != null) {
                        va4Var = va4Var4;
                    } else {
                        vrb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    va4Var = null;
                }
                w = jc7.w(a, is7Var2, ae6Var2, dkcVar3, va4Var, er6.a);
            }
            f3a f3aVar2 = (f3a) concurrentHashMap.putIfAbsent(cls, w);
            if (f3aVar2 != null) {
                return f3aVar2;
            }
            return w;
        }
        return f3aVar;
    }
}
