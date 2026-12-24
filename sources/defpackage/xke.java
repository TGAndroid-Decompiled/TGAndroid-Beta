package defpackage;
public final class xke extends p6f {
    private static final xke zzf;
    private static volatile fff zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? p6fVar = new p6f();
        zzf = p6fVar;
        p6f.g(xke.class, p6fVar);
    }

    @Override
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new p6f();
            case 2:
                return new l6f(zzf);
            case 3:
                return new uff(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                fff fffVar2 = zzg;
                if (fffVar2 == null) {
                    synchronized (xke.class) {
                        fff fffVar3 = zzg;
                        fffVar = fffVar3;
                        if (fffVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            fffVar = obj;
                        }
                    }
                    return fffVar;
                }
                return fffVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hed.b();
                break;
        }
        return null;
    }
}
