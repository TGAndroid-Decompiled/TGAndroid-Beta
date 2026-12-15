package defpackage;
public final class wge extends h3f {
    private static final wge zzg;
    private static volatile xbf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        wge wgeVar = new wge();
        zzg = wgeVar;
        h3f.g(wge.class, wgeVar);
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new wge();
            case 2:
                return new d3f(zzg);
            case 3:
                return new mcf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", wie.h, "zze", wie.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                xbf xbfVar2 = zzh;
                if (xbfVar2 == null) {
                    synchronized (wge.class) {
                        xbf xbfVar3 = zzh;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            xbfVar = obj;
                        }
                    }
                    return xbfVar;
                }
                return xbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                bbd.b();
                break;
        }
        return null;
    }
}
