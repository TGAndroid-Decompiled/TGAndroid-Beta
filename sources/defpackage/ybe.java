package defpackage;

import java.util.ArrayList;
public final class ybe extends xxe {
    private static final ybe zzg;
    private static volatile m6f zzh;
    private int zzc;
    private bce zzd;
    private dce zze;
    private uze zzf = d7f.d;

    static {
        ybe ybeVar = new ybe();
        zzg = ybeVar;
        xxe.g(ybe.class, ybeVar);
    }

    public static xbe l() {
        return (xbe) ((txe) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new ybe();
            case 2:
                return new txe(zzg);
            case 3:
                return new b7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", rbe.class});
            case 4:
                return zzg;
            case 5:
                m6f m6fVar2 = zzh;
                if (m6fVar2 == null) {
                    synchronized (ybe.class) {
                        m6f m6fVar3 = zzh;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            m6fVar = obj;
                        }
                    }
                    return m6fVar;
                }
                return m6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                u5d.b();
                break;
        }
        return null;
    }

    public final void j(bce bceVar) {
        this.zzd = bceVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        uze uzeVar = this.zzf;
        if (!uzeVar.zza()) {
            int size = uzeVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = uzeVar.zza(i);
        }
        zne.a(arrayList, this.zzf);
    }
}
