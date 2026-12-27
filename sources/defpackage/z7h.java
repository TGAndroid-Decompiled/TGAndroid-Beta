package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class z7h {
    public static final z7h c = new z7h();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final xv6 a = new xv6((byte) 1);

    public final q8h a(Class cls) {
        boolean z;
        q8h l;
        Class cls2;
        Charset charset = a0h.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            q8h q8hVar = (q8h) concurrentHashMap.get(cls);
            if (q8hVar == null) {
                Class cls3 = y8h.a;
                if (!hzg.class.isAssignableFrom(cls) && (cls2 = y8h.a) != null && !cls2.isAssignableFrom(cls)) {
                    po6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                m8h zzb = ((p4h) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (hzg.class.isAssignableFrom(cls)) {
                        l = new s6h(y8h.d, zwg.a, zzb.a);
                    } else {
                        fbh fbhVar = y8h.b;
                        qwg qwgVar = zwg.b;
                        if (qwgVar != null) {
                            l = new s6h(fbhVar, qwgVar, zzb.a);
                        } else {
                            dld.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (hzg.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = l6h.l(zzb, j7h.b, t2h.b, y8h.d, zwg.a, o5h.b);
                    } else {
                        l = l6h.l(zzb, j7h.b, t2h.b, y8h.d, null, o5h.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    n7h n7hVar = j7h.a;
                    d3h d3hVar = t2h.a;
                    fbh fbhVar2 = y8h.b;
                    qwg qwgVar2 = zwg.b;
                    if (qwgVar2 != null) {
                        l = l6h.l(zzb, n7hVar, d3hVar, fbhVar2, qwgVar2, o5h.a);
                    } else {
                        dld.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = l6h.l(zzb, j7h.a, t2h.a, y8h.c, null, o5h.a);
                }
                q8h q8hVar2 = (q8h) concurrentHashMap.putIfAbsent(cls, l);
                if (q8hVar2 != null) {
                    return q8hVar2;
                }
                return l;
            }
            return q8hVar;
        }
        yaf.i("messageType");
        return null;
    }
}
