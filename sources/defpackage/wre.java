package defpackage;
public final class wre extends odf {
    private static final wre zzh;
    private static volatile dmf zzi;
    private int zzc;
    private dre zzd;
    private int zze;
    private nre zzf;
    private cre zzg;

    static {
        ?? odfVar = new odf();
        zzh = odfVar;
        odf.g(wre.class, odfVar);
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new odf();
            case 2:
                return new kdf(zzh);
            case 3:
                return new smf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                dmf dmfVar2 = zzi;
                if (dmfVar2 == null) {
                    synchronized (wre.class) {
                        dmf dmfVar3 = zzi;
                        dmfVar = dmfVar3;
                        if (dmfVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            dmfVar = obj;
                        }
                    }
                    return dmfVar;
                }
                return dmfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hpd.a();
                break;
        }
        return null;
    }
}
