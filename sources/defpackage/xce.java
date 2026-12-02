package defpackage;

import java.util.ArrayList;
public final class xce extends vye {
    private static final xce zzg;
    private static volatile l7f zzh;
    private int zzc;
    private ade zzd;
    private cde zze;
    private s0f zzf = c8f.d;

    static {
        xce xceVar = new xce();
        zzg = xceVar;
        vye.g(xce.class, xceVar);
    }

    public static wce l() {
        return (wce) ((rye) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new xce();
            case 2:
                return new rye(zzg);
            case 3:
                return new a8f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", qce.class});
            case 4:
                return zzg;
            case 5:
                l7f l7fVar2 = zzh;
                if (l7fVar2 == null) {
                    synchronized (xce.class) {
                        l7f l7fVar3 = zzh;
                        l7fVar = l7fVar3;
                        if (l7fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            l7fVar = obj;
                        }
                    }
                    return l7fVar;
                }
                return l7fVar2;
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

    public final void j(ade adeVar) {
        this.zzd = adeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        s0f s0fVar = this.zzf;
        if (!s0fVar.zza()) {
            int size = s0fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = s0fVar.zza(i);
        }
        yoe.a(arrayList, this.zzf);
    }
}
