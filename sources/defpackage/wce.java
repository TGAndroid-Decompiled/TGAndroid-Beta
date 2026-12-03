package defpackage;

import java.util.ArrayList;
public final class wce extends uye {
    private static final wce zzg;
    private static volatile k7f zzh;
    private int zzc;
    private zce zzd;
    private bde zze;
    private r0f zzf = b8f.d;

    static {
        wce wceVar = new wce();
        zzg = wceVar;
        uye.g(wce.class, wceVar);
    }

    public static vce l() {
        return (vce) ((qye) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new wce();
            case 2:
                return new qye(zzg);
            case 3:
                return new z7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", pce.class});
            case 4:
                return zzg;
            case 5:
                k7f k7fVar2 = zzh;
                if (k7fVar2 == null) {
                    synchronized (wce.class) {
                        k7f k7fVar3 = zzh;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            k7fVar = obj;
                        }
                    }
                    return k7fVar;
                }
                return k7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                h7d.b();
                break;
        }
        return null;
    }

    public final void j(zce zceVar) {
        this.zzd = zceVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        r0f r0fVar = this.zzf;
        if (!r0fVar.zza()) {
            int size = r0fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = r0fVar.zza(i);
        }
        xoe.a(arrayList, this.zzf);
    }
}
