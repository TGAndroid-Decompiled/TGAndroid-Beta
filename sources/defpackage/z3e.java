package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class z3e {
    public static final z3e c = new z3e();
    public final oyd a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public z3e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        oyd oydVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                oydVar = (oyd) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                oydVar = null;
            }
            if (oydVar != null) {
                break;
            }
        }
        this.a = oydVar == null ? new oyd() : oydVar;
    }

    public final b5e a(Class cls) {
        boolean z;
        t2e t2eVar;
        zwd zwdVar;
        p8e p8eVar;
        qpd qpdVar;
        d0e d0eVar;
        b5e n;
        Class cls2;
        Charset charset = ltd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            b5e b5eVar = (b5e) concurrentHashMap.get(cls);
            if (b5eVar == null) {
                oyd oydVar = this.a;
                oydVar.getClass();
                Class cls3 = m5e.a;
                if (!ctd.class.isAssignableFrom(cls) && (cls2 = m5e.a) != null && !cls2.isAssignableFrom(cls)) {
                    te6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                l4e zzb = oydVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (ctd.class.isAssignableFrom(cls)) {
                        n = new d2e(m5e.d, zpd.a, zzb.a);
                    } else {
                        p8e p8eVar2 = m5e.b;
                        qpd qpdVar2 = zpd.b;
                        if (qpdVar2 != null) {
                            n = new d2e(p8eVar2, qpdVar2, zzb.a);
                        } else {
                            nmb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (ctd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        t2eVar = a3e.b;
                        if (i == 1) {
                            zwdVar = zwd.b;
                            p8eVar = m5e.d;
                            qpdVar = zpd.a;
                        } else {
                            zwdVar = zwd.b;
                            p8eVar = m5e.d;
                            qpdVar = null;
                        }
                        d0eVar = j0e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            t2eVar = a3e.a;
                            zwdVar = zwd.a;
                            p8eVar = m5e.b;
                            qpdVar = zpd.b;
                            if (qpdVar == null) {
                                nmb.g("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            t2eVar = a3e.a;
                            zwdVar = zwd.a;
                            p8eVar = m5e.c;
                            qpdVar = null;
                        }
                        d0eVar = j0e.a;
                    }
                    n = r1e.n(zzb, t2eVar, zwdVar, p8eVar, qpdVar, d0eVar);
                }
                b5e b5eVar2 = (b5e) concurrentHashMap.putIfAbsent(cls, n);
                if (b5eVar2 != null) {
                    return b5eVar2;
                }
                return n;
            }
            return b5eVar;
        }
        p5d.j("messageType");
        return null;
    }
}
