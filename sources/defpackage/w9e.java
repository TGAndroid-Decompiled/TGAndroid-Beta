package defpackage;
public final class w9e extends nve {
    private static final w9e zzh;
    private static volatile d4f zzi;
    private int zzc;
    private d9e zzd;
    private int zze;
    private n9e zzf;
    private c9e zzg;

    static {
        ?? nveVar = new nve();
        zzh = nveVar;
        nve.g(w9e.class, nveVar);
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new nve();
            case 2:
                return new jve(zzh);
            case 3:
                return new s4f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                d4f d4fVar2 = zzi;
                if (d4fVar2 == null) {
                    synchronized (w9e.class) {
                        d4f d4fVar3 = zzi;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            d4fVar = obj;
                        }
                    }
                    return d4fVar;
                }
                return d4fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                w3d.b();
                break;
        }
        return null;
    }
}
