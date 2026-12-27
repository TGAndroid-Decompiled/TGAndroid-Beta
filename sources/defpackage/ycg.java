package defpackage;
public final class ycg extends hzg {
    private static final ycg zzd;
    private static volatile x7h zze;
    private e1h zzc = o8h.d;

    static {
        ycg ycgVar = new ycg();
        zzd = ycgVar;
        hzg.g(ycg.class, ycgVar);
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new ycg();
            case 2:
                return new dzg(zzd);
            case 3:
                return new m8h(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", qdg.class});
            case 4:
                return zzd;
            case 5:
                x7h x7hVar2 = zze;
                if (x7hVar2 == null) {
                    synchronized (ycg.class) {
                        x7h x7hVar3 = zze;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            x7hVar = obj;
                        }
                    }
                    return x7hVar;
                }
                return x7hVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                yaf.a();
                break;
        }
        return null;
    }
}
