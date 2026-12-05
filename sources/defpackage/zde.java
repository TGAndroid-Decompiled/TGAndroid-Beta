package defpackage;
public final class zde extends l0f {
    private static final zde zzg;
    private static volatile a9f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        zde zdeVar = new zde();
        zzg = zdeVar;
        l0f.g(zde.class, zdeVar);
    }

    @Override
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new zde();
            case 2:
                return new h0f(zzg);
            case 3:
                return new p9f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", zfe.h, "zze", zfe.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                a9f a9fVar2 = zzh;
                if (a9fVar2 == null) {
                    synchronized (zde.class) {
                        a9f a9fVar3 = zzh;
                        a9fVar = a9fVar3;
                        if (a9fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            a9fVar = obj;
                        }
                    }
                    return a9fVar;
                }
                return a9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                b8d.b();
                break;
        }
        return null;
    }
}
