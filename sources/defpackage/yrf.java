package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class yrf {
    public static final yrf c = new yrf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final sfd a = new sfd((byte) 2);

    public final bsf a(Class cls) {
        boolean z;
        bsf j;
        Class cls2;
        Charset charset = mqf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            bsf bsfVar = (bsf) concurrentHashMap.get(cls);
            if (bsfVar == null) {
                Class cls3 = csf.a;
                if (!dqf.class.isAssignableFrom(cls) && (cls2 = csf.a) != null && !cls2.isAssignableFrom(cls)) {
                    of6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                asf zzb = ((irf) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (dqf.class.isAssignableFrom(cls)) {
                        j = new urf(csf.c, xpf.a, zzb.a);
                    } else {
                        lsf lsfVar = csf.b;
                        wpf wpfVar = xpf.b;
                        if (wpfVar != null) {
                            j = new urf(lsfVar, wpfVar, zzb.a);
                        } else {
                            knb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (dqf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = wrf.a;
                        erf erfVar = grf.b;
                        lsf lsfVar2 = csf.c;
                        wpf wpfVar2 = xpf.a;
                        int i2 = krf.a;
                        j = trf.j(zzb, erfVar, lsfVar2, wpfVar2);
                    } else {
                        int i3 = wrf.a;
                        erf erfVar2 = grf.b;
                        lsf lsfVar3 = csf.c;
                        int i4 = krf.a;
                        j = trf.j(zzb, erfVar2, lsfVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = wrf.a;
                    crf crfVar = grf.a;
                    lsf lsfVar4 = csf.b;
                    wpf wpfVar3 = xpf.b;
                    if (wpfVar3 != null) {
                        int i6 = krf.a;
                        j = trf.j(zzb, crfVar, lsfVar4, wpfVar3);
                    } else {
                        knb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = wrf.a;
                    crf crfVar2 = grf.a;
                    lsf lsfVar5 = csf.b;
                    int i8 = krf.a;
                    j = trf.j(zzb, crfVar2, lsfVar5, null);
                }
                bsf bsfVar2 = (bsf) concurrentHashMap.putIfAbsent(cls, j);
                if (bsfVar2 == null) {
                    return j;
                }
                return bsfVar2;
            }
            return bsfVar;
        }
        h7d.j("messageType");
        return null;
    }
}
