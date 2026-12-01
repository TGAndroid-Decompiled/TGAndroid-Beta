package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class yqf {
    public static final yqf c = new yqf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final sed a = new sed((byte) 2);

    public final brf a(Class cls) {
        boolean z;
        brf j;
        Class cls2;
        Charset charset = mpf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            brf brfVar = (brf) concurrentHashMap.get(cls);
            if (brfVar == null) {
                Class cls3 = crf.a;
                if (!dpf.class.isAssignableFrom(cls) && (cls2 = crf.a) != null && !cls2.isAssignableFrom(cls)) {
                    te6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                arf zzb = ((iqf) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (dpf.class.isAssignableFrom(cls)) {
                        j = new uqf(crf.c, xof.a, zzb.a);
                    } else {
                        lrf lrfVar = crf.b;
                        wof wofVar = xof.b;
                        if (wofVar != null) {
                            j = new uqf(lrfVar, wofVar, zzb.a);
                        } else {
                            rmb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (dpf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = wqf.a;
                        eqf eqfVar = gqf.b;
                        lrf lrfVar2 = crf.c;
                        wof wofVar2 = xof.a;
                        int i2 = kqf.a;
                        j = tqf.j(zzb, eqfVar, lrfVar2, wofVar2);
                    } else {
                        int i3 = wqf.a;
                        eqf eqfVar2 = gqf.b;
                        lrf lrfVar3 = crf.c;
                        int i4 = kqf.a;
                        j = tqf.j(zzb, eqfVar2, lrfVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = wqf.a;
                    cqf cqfVar = gqf.a;
                    lrf lrfVar4 = crf.b;
                    wof wofVar3 = xof.b;
                    if (wofVar3 != null) {
                        int i6 = kqf.a;
                        j = tqf.j(zzb, cqfVar, lrfVar4, wofVar3);
                    } else {
                        rmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = wqf.a;
                    cqf cqfVar2 = gqf.a;
                    lrf lrfVar5 = crf.b;
                    int i8 = kqf.a;
                    j = tqf.j(zzb, cqfVar2, lrfVar5, null);
                }
                brf brfVar2 = (brf) concurrentHashMap.putIfAbsent(cls, j);
                if (brfVar2 == null) {
                    return j;
                }
                return brfVar2;
            }
            return brfVar;
        }
        u5d.j("messageType");
        return null;
    }
}
