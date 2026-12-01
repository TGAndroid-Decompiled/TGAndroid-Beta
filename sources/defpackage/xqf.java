package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class xqf {
    public static final xqf c = new xqf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final red a = new red((byte) 2);

    public final arf a(Class cls) {
        boolean z;
        arf j;
        Class cls2;
        Charset charset = lpf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            arf arfVar = (arf) concurrentHashMap.get(cls);
            if (arfVar == null) {
                Class cls3 = brf.a;
                if (!cpf.class.isAssignableFrom(cls) && (cls2 = brf.a) != null && !cls2.isAssignableFrom(cls)) {
                    ue6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                zqf zzb = ((hqf) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (cpf.class.isAssignableFrom(cls)) {
                        j = new tqf(brf.c, wof.a, zzb.a);
                    } else {
                        krf krfVar = brf.b;
                        vof vofVar = wof.b;
                        if (vofVar != null) {
                            j = new tqf(krfVar, vofVar, zzb.a);
                        } else {
                            qmb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (cpf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = vqf.a;
                        dqf dqfVar = fqf.b;
                        krf krfVar2 = brf.c;
                        vof vofVar2 = wof.a;
                        int i2 = jqf.a;
                        j = sqf.j(zzb, dqfVar, krfVar2, vofVar2);
                    } else {
                        int i3 = vqf.a;
                        dqf dqfVar2 = fqf.b;
                        krf krfVar3 = brf.c;
                        int i4 = jqf.a;
                        j = sqf.j(zzb, dqfVar2, krfVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = vqf.a;
                    bqf bqfVar = fqf.a;
                    krf krfVar4 = brf.b;
                    vof vofVar3 = wof.b;
                    if (vofVar3 != null) {
                        int i6 = jqf.a;
                        j = sqf.j(zzb, bqfVar, krfVar4, vofVar3);
                    } else {
                        qmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = vqf.a;
                    bqf bqfVar2 = fqf.a;
                    krf krfVar5 = brf.b;
                    int i8 = jqf.a;
                    j = sqf.j(zzb, bqfVar2, krfVar5, null);
                }
                arf arfVar2 = (arf) concurrentHashMap.putIfAbsent(cls, j);
                if (arfVar2 == null) {
                    return j;
                }
                return arfVar2;
            }
            return arfVar;
        }
        s5d.j("messageType");
        return null;
    }
}
