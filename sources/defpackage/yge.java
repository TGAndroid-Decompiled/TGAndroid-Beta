package defpackage;
public final class yge extends t2f {
    private static final yge zzi;
    private static volatile jbf zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? t2fVar = new t2f();
        zzi = t2fVar;
        t2f.g(yge.class, t2fVar);
    }

    public static xge j() {
        return (xge) ((p2f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new t2f();
            case 2:
                return new p2f(zzi);
            case 3:
                return new ybf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", iie.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                jbf jbfVar2 = zzj;
                if (jbfVar2 == null) {
                    synchronized (yge.class) {
                        jbf jbfVar3 = zzj;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            jbfVar = obj;
                        }
                    }
                    return jbfVar;
                }
                return jbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                oad.b();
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
