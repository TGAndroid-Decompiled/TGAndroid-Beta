package defpackage;
public final class yee extends p0f {
    private static final yee zzh;
    private static volatile f9f zzi;
    private int zzc;
    private fee zzd;
    private int zze;
    private pee zzf;
    private eee zzg;

    static {
        ?? p0fVar = new p0f();
        zzh = p0fVar;
        p0f.g(yee.class, p0fVar);
    }

    @Override
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new p0f();
            case 2:
                return new l0f(zzh);
            case 3:
                return new u9f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                f9f f9fVar2 = zzi;
                if (f9fVar2 == null) {
                    synchronized (yee.class) {
                        f9f f9fVar3 = zzi;
                        f9fVar = f9fVar3;
                        if (f9fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            f9fVar = obj;
                        }
                    }
                    return f9fVar;
                }
                return f9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i8d.b();
                break;
        }
        return null;
    }
}
