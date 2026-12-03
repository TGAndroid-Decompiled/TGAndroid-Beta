package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class xrf {
    public static final xrf c = new xrf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rfd a = new rfd((byte) 2);

    public final asf a(Class cls) {
        boolean z;
        asf j;
        Class cls2;
        Charset charset = lqf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            asf asfVar = (asf) concurrentHashMap.get(cls);
            if (asfVar == null) {
                Class cls3 = bsf.a;
                if (!cqf.class.isAssignableFrom(cls) && (cls2 = bsf.a) != null && !cls2.isAssignableFrom(cls)) {
                    nf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                zrf zzb = ((hrf) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (cqf.class.isAssignableFrom(cls)) {
                        j = new trf(bsf.c, wpf.a, zzb.a);
                    } else {
                        ksf ksfVar = bsf.b;
                        vpf vpfVar = wpf.b;
                        if (vpfVar != null) {
                            j = new trf(ksfVar, vpfVar, zzb.a);
                        } else {
                            jnb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (cqf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = vrf.a;
                        drf drfVar = frf.b;
                        ksf ksfVar2 = bsf.c;
                        vpf vpfVar2 = wpf.a;
                        int i2 = jrf.a;
                        j = srf.j(zzb, drfVar, ksfVar2, vpfVar2);
                    } else {
                        int i3 = vrf.a;
                        drf drfVar2 = frf.b;
                        ksf ksfVar3 = bsf.c;
                        int i4 = jrf.a;
                        j = srf.j(zzb, drfVar2, ksfVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = vrf.a;
                    brf brfVar = frf.a;
                    ksf ksfVar4 = bsf.b;
                    vpf vpfVar3 = wpf.b;
                    if (vpfVar3 != null) {
                        int i6 = jrf.a;
                        j = srf.j(zzb, brfVar, ksfVar4, vpfVar3);
                    } else {
                        jnb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = vrf.a;
                    brf brfVar2 = frf.a;
                    ksf ksfVar5 = bsf.b;
                    int i8 = jrf.a;
                    j = srf.j(zzb, brfVar2, ksfVar5, null);
                }
                asf asfVar2 = (asf) concurrentHashMap.putIfAbsent(cls, j);
                if (asfVar2 == null) {
                    return j;
                }
                return asfVar2;
            }
            return asfVar;
        }
        g7d.j("messageType");
        return null;
    }
}
