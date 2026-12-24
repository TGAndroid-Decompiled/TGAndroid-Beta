package defpackage;

import java.util.List;
public final class xte extends bgf {
    private static final xte zzl;
    private static volatile qof zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private yhf zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private yhf zzk;

    static {
        xte xteVar = new xte();
        zzl = xteVar;
        bgf.g(xte.class, xteVar);
    }

    public xte() {
        hpf hpfVar = hpf.d;
        this.zzf = hpfVar;
        this.zzh = "";
        this.zzk = hpfVar;
    }

    public static wte m() {
        return (wte) ((xff) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new xte();
            case 2:
                return new xff(zzl);
            case 3:
                return new fpf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", rve.c, "zzh", "zzi", "zzj", "zzk", lue.class});
            case 4:
                return zzl;
            case 5:
                qof qofVar2 = zzm;
                if (qofVar2 == null) {
                    synchronized (xte.class) {
                        qof qofVar3 = zzm;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            qofVar = obj;
                        }
                    }
                    return qofVar;
                }
                return qofVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                uod.b();
                break;
        }
        return null;
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        int i;
        yhf yhfVar = this.zzk;
        if (!yhfVar.zza()) {
            int size = yhfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = yhfVar.zza(i);
        }
        e6f.a(list, this.zzk);
    }

    public final void l(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void n(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }
}
