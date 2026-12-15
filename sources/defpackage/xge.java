package defpackage;
public final class xge extends h3f {
    private static final xge zzd;
    private static volatile xbf zze;
    private e5f zzc = ocf.d;

    static {
        xge xgeVar = new xge();
        zzd = xgeVar;
        h3f.g(xge.class, xgeVar);
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new xge();
            case 2:
                return new d3f(zzd);
            case 3:
                return new mcf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", phe.class});
            case 4:
                return zzd;
            case 5:
                xbf xbfVar2 = zze;
                if (xbfVar2 == null) {
                    synchronized (xge.class) {
                        xbf xbfVar3 = zze;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
