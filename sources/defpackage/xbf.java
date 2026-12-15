package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class xbf {
    public static final xbf c = new xbf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final yi9 a = new yi9((byte) 2);

    public final pcf a(Class cls) {
        boolean z;
        pcf l;
        Class cls2;
        Charset charset = y3f.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            pcf pcfVar = (pcf) concurrentHashMap.get(cls);
            if (pcfVar == null) {
                Class cls3 = xcf.a;
                if (!f3f.class.isAssignableFrom(cls) && (cls2 = xcf.a) != null && !cls2.isAssignableFrom(cls)) {
                    hi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                kcf zzb = ((n8f) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (f3f.class.isAssignableFrom(cls)) {
                        l = new raf(xcf.d, x0f.a, zzb.a);
                    } else {
                        eff effVar = xcf.b;
                        o0f o0fVar = x0f.b;
                        if (o0fVar != null) {
                            l = new raf(effVar, o0fVar, zzb.a);
                        } else {
                            trb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (f3f.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = jaf.l(zzb, hbf.b, r6f.b, xcf.d, x0f.a, m9f.b);
                    } else {
                        l = jaf.l(zzb, hbf.b, r6f.b, xcf.d, null, m9f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    lbf lbfVar = hbf.a;
                    b7f b7fVar = r6f.a;
                    eff effVar2 = xcf.b;
                    o0f o0fVar2 = x0f.b;
                    if (o0fVar2 != null) {
                        l = jaf.l(zzb, lbfVar, b7fVar, effVar2, o0fVar2, m9f.a);
                    } else {
                        trb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = jaf.l(zzb, hbf.a, r6f.a, xcf.c, null, m9f.a);
                }
                pcf pcfVar2 = (pcf) concurrentHashMap.putIfAbsent(cls, l);
                if (pcfVar2 != null) {
                    return pcfVar2;
                }
                return l;
            }
            return pcfVar;
        }
        zad.f("messageType");
        return null;
    }
}
