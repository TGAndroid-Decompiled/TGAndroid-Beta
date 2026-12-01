package defpackage;

import java.util.ArrayList;
public final class xbe extends wxe {
    private static final xbe zzg;
    private static volatile l6f zzh;
    private int zzc;
    private ace zzd;
    private cce zze;
    private tze zzf = c7f.d;

    static {
        xbe xbeVar = new xbe();
        zzg = xbeVar;
        wxe.g(xbe.class, xbeVar);
    }

    public static wbe l() {
        return (wbe) ((sxe) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new xbe();
            case 2:
                return new sxe(zzg);
            case 3:
                return new a7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", qbe.class});
            case 4:
                return zzg;
            case 5:
                l6f l6fVar2 = zzh;
                if (l6fVar2 == null) {
                    synchronized (xbe.class) {
                        l6f l6fVar3 = zzh;
                        l6fVar = l6fVar3;
                        if (l6fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            l6fVar = obj;
                        }
                    }
                    return l6fVar;
                }
                return l6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                s5d.b();
                break;
        }
        return null;
    }

    public final void j(ace aceVar) {
        this.zzd = aceVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        tze tzeVar = this.zzf;
        if (!tzeVar.zza()) {
            int size = tzeVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = tzeVar.zza(i);
        }
        yne.a(arrayList, this.zzf);
    }
}
