package defpackage;
public final class y9e extends nve {
    private static final y9e zzi;
    private static volatile d4f zzj;
    private int zzc;
    private f9e zzd;
    private t9e zze;
    private p9e zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? nveVar = new nve();
        zzi = nveVar;
        nve.g(y9e.class, nveVar);
    }

    public static x9e k() {
        return (x9e) ((jve) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new nve();
            case 2:
                return new jve(zzi);
            case 3:
                return new s4f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                d4f d4fVar2 = zzj;
                if (d4fVar2 == null) {
                    synchronized (y9e.class) {
                        d4f d4fVar3 = zzj;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(p9e p9eVar) {
        this.zzf = p9eVar;
        this.zzc |= 4;
    }
}
