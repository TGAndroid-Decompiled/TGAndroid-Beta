package defpackage;
public final class z8e extends bve {
    private static final z8e zzj;
    private static volatile r3f zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        ?? bveVar = new bve();
        zzj = bveVar;
        bve.g(z8e.class, bveVar);
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new bve();
            case 2:
                return new xue(zzj);
            case 3:
                return new g4f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                r3f r3fVar2 = zzk;
                if (r3fVar2 == null) {
                    synchronized (z8e.class) {
                        r3f r3fVar3 = zzk;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            r3fVar = obj;
                        }
                    }
                    return r3fVar;
                }
                return r3fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                m6d.a();
                break;
        }
        return null;
    }
}
