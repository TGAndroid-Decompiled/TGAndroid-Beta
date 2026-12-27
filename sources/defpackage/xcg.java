package defpackage;
public final class xcg extends hzg {
    private static final xcg zzg;
    private static volatile x7h zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        xcg xcgVar = new xcg();
        zzg = xcgVar;
        hzg.g(xcg.class, xcgVar);
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new xcg();
            case 2:
                return new dzg(zzg);
            case 3:
                return new m8h(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", xeg.h, "zze", xeg.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                x7h x7hVar2 = zzh;
                if (x7hVar2 == null) {
                    synchronized (xcg.class) {
                        x7h x7hVar3 = zzh;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
