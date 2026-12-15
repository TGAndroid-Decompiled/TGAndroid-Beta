package defpackage;

import java.util.List;
public final class yge extends d3f {
    private static final yge zzl;
    private static volatile tbf zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private a5f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private a5f zzk;

    static {
        yge ygeVar = new yge();
        zzl = ygeVar;
        d3f.g(yge.class, ygeVar);
    }

    public yge() {
        kcf kcfVar = kcf.d;
        this.zzf = kcfVar;
        this.zzh = "";
        this.zzk = kcfVar;
    }

    public static xge m() {
        return (xge) ((z2f) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new yge();
            case 2:
                return new z2f(zzl);
            case 3:
                return new icf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", sie.c, "zzh", "zzi", "zzj", "zzk", mhe.class});
            case 4:
                return zzl;
            case 5:
                tbf tbfVar2 = zzm;
                if (tbfVar2 == null) {
                    synchronized (yge.class) {
                        tbf tbfVar3 = zzm;
                        tbfVar = tbfVar3;
                        if (tbfVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            tbfVar = obj;
                        }
                    }
                    return tbfVar;
                }
                return tbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                xad.b();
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
        a5f a5fVar = this.zzk;
        if (!a5fVar.zza()) {
            int size = a5fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = a5fVar.zza(i);
        }
        gte.a(list, this.zzk);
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
