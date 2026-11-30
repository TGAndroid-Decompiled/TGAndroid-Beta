package defpackage;
public final class yae extends uwe {
    private static final yae zzi;
    private static volatile j5f zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? uweVar = new uwe();
        zzi = uweVar;
        uwe.g(yae.class, uweVar);
    }

    public static xae j() {
        return (xae) ((qwe) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new uwe();
            case 2:
                return new qwe(zzi);
            case 3:
                return new y5f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", ice.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                j5f j5fVar2 = zzj;
                if (j5fVar2 == null) {
                    synchronized (yae.class) {
                        j5f j5fVar3 = zzj;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            j5fVar = obj;
                        }
                    }
                    return j5fVar;
                }
                return j5fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p4d.b();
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
