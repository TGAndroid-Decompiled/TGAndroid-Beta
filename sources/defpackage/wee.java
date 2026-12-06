package defpackage;
public final class wee extends p0f {
    private static final wee zzf;
    private static volatile f9f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? p0fVar = new p0f();
        zzf = p0fVar;
        p0f.g(wee.class, p0fVar);
    }

    @Override
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new p0f();
            case 2:
                return new l0f(zzf);
            case 3:
                return new u9f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                f9f f9fVar2 = zzg;
                if (f9fVar2 == null) {
                    synchronized (wee.class) {
                        f9f f9fVar3 = zzg;
                        f9fVar = f9fVar3;
                        if (f9fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
