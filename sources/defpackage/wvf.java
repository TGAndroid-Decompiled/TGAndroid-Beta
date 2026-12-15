package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class wvf {
    public static final wvf c = new wvf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rjd a = new rjd((byte) 2);

    public final zvf a(Class cls) {
        boolean z;
        zvf j;
        Class cls2;
        Charset charset = kuf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            zvf zvfVar = (zvf) concurrentHashMap.get(cls);
            if (zvfVar == null) {
                Class cls3 = awf.a;
                if (!buf.class.isAssignableFrom(cls) && (cls2 = awf.a) != null && !cls2.isAssignableFrom(cls)) {
                    ei6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                yvf zzb = ((gvf) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (buf.class.isAssignableFrom(cls)) {
                        j = new svf(awf.c, vtf.a, zzb.a);
                    } else {
                        jwf jwfVar = awf.b;
                        utf utfVar = vtf.b;
                        if (utfVar != null) {
                            j = new svf(jwfVar, utfVar, zzb.a);
                        } else {
                            irb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (buf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = uvf.a;
                        cvf cvfVar = evf.b;
                        jwf jwfVar2 = awf.c;
                        utf utfVar2 = vtf.a;
                        int i2 = ivf.a;
                        j = rvf.j(zzb, cvfVar, jwfVar2, utfVar2);
                    } else {
                        int i3 = uvf.a;
                        cvf cvfVar2 = evf.b;
                        jwf jwfVar3 = awf.c;
                        int i4 = ivf.a;
                        j = rvf.j(zzb, cvfVar2, jwfVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = uvf.a;
                    avf avfVar = evf.a;
                    jwf jwfVar4 = awf.b;
                    utf utfVar3 = vtf.b;
                    if (utfVar3 != null) {
                        int i6 = ivf.a;
                        j = rvf.j(zzb, avfVar, jwfVar4, utfVar3);
                    } else {
                        irb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = uvf.a;
                    avf avfVar2 = evf.a;
                    jwf jwfVar5 = awf.b;
                    int i8 = ivf.a;
                    j = rvf.j(zzb, avfVar2, jwfVar5, null);
                }
                zvf zvfVar2 = (zvf) concurrentHashMap.putIfAbsent(cls, j);
                if (zvfVar2 == null) {
                    return j;
                }
                return zvfVar2;
            }
            return zvfVar;
        }
        oad.f("messageType");
        return null;
    }
}
