package defpackage;
public final class yse extends sef {
    private static final yse zzi;
    private static volatile hnf zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? sefVar = new sef();
        zzi = sefVar;
        sef.g(yse.class, sefVar);
    }

    public static xse j() {
        return (xse) ((oef) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new sef();
            case 2:
                return new oef(zzi);
            case 3:
                return new wnf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", iue.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                hnf hnfVar2 = zzj;
                if (hnfVar2 == null) {
                    synchronized (yse.class) {
                        hnf hnfVar3 = zzj;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            hnfVar = obj;
                        }
                    }
                    return hnfVar;
                }
                return hnfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                pod.b();
                break;
        }
        return null;
    }

    public final void k(long j) {
        this.zzc |= 2;
        this.zze = j;
    }

    public final void l(long j) {
        this.zzc |= 4;
        this.zzf = j;
    }

    public final void m(long j) {
        this.zzc |= 8;
        this.zzg = j;
    }

    public final void n(long j) {
        this.zzc |= 16;
        this.zzh = j;
    }
}
