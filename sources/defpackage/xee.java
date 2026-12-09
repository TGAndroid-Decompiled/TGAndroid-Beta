package defpackage;
public final class xee extends j1f {
    private static final xee zzg;
    private static volatile z9f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        xee xeeVar = new xee();
        zzg = xeeVar;
        j1f.g(xee.class, xeeVar);
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new xee();
            case 2:
                return new f1f(zzg);
            case 3:
                return new oaf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", xge.h, "zze", xge.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                z9f z9fVar2 = zzh;
                if (z9fVar2 == null) {
                    synchronized (xee.class) {
                        z9f z9fVar3 = zzh;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            z9fVar = obj;
                        }
                    }
                    return z9fVar;
                }
                return z9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                c9d.b();
                break;
        }
        return null;
    }
}
