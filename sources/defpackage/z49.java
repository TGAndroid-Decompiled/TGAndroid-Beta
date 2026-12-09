package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class z49 {
    public static final z49 c = new z49();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final fid a = new fid((byte) 1);

    public final c2a a(Class cls) {
        boolean z;
        fa4 fa4Var;
        c2a w;
        Class cls2;
        cx5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        c2a c2aVar = (c2a) concurrentHashMap.get(cls);
        if (c2aVar == null) {
            Class cls3 = f2a.a;
            fa4 fa4Var2 = null;
            if (!ly4.class.isAssignableFrom(cls) && (cls2 = f2a.a) != null && !cls2.isAssignableFrom(cls)) {
                jh6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            cb9 a = ((bq6) this.a.b).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (ly4.class.isAssignableFrom(cls)) {
                    w = new qc7(f2a.c, ga4.a, a.a);
                } else {
                    jic jicVar = f2a.b;
                    fa4 fa4Var3 = ga4.b;
                    if (fa4Var3 != null) {
                        w = new qc7(jicVar, fa4Var3, a.a);
                    } else {
                        bqb.d("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (ly4.class.isAssignableFrom(cls)) {
                tr7 tr7Var = ur7.b;
                ad6 ad6Var = bd6.b;
                jic jicVar2 = f2a.c;
                if (js8.F(a.a()) != 1) {
                    fa4Var2 = ga4.a;
                }
                w = ub7.w(a, tr7Var, ad6Var, jicVar2, fa4Var2, gq6.b);
            } else {
                tr7 tr7Var2 = ur7.a;
                ad6 ad6Var2 = bd6.a;
                jic jicVar3 = f2a.b;
                if (js8.F(a.a()) != 1) {
                    fa4 fa4Var4 = ga4.b;
                    if (fa4Var4 != null) {
                        fa4Var = fa4Var4;
                    } else {
                        bqb.d("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    fa4Var = null;
                }
                w = ub7.w(a, tr7Var2, ad6Var2, jicVar3, fa4Var, gq6.a);
            }
            c2a c2aVar2 = (c2a) concurrentHashMap.putIfAbsent(cls, w);
            if (c2aVar2 != null) {
                return c2aVar2;
            }
            return w;
        }
        return c2aVar;
    }
}
