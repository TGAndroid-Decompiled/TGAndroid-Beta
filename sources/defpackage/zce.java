package defpackage;
public final class zce extends uye {
    private static final zce zzi;
    private static volatile k7f zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? uyeVar = new uye();
        zzi = uyeVar;
        uye.g(zce.class, uyeVar);
    }

    public static yce j() {
        return (yce) ((qye) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new uye();
            case 2:
                return new qye(zzi);
            case 3:
                return new z7f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", jee.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                k7f k7fVar2 = zzj;
                if (k7fVar2 == null) {
                    synchronized (zce.class) {
                        k7f k7fVar3 = zzj;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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
