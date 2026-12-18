package defpackage;
public final class yre extends odf {
    private static final yre zzi;
    private static volatile dmf zzj;
    private int zzc;
    private fre zzd;
    private tre zze;
    private pre zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? odfVar = new odf();
        zzi = odfVar;
        odf.g(yre.class, odfVar);
    }

    public static xre k() {
        return (xre) ((kdf) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new odf();
            case 2:
                return new kdf(zzi);
            case 3:
                return new smf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                dmf dmfVar2 = zzj;
                if (dmfVar2 == null) {
                    synchronized (yre.class) {
                        dmf dmfVar3 = zzj;
                        dmfVar = dmfVar3;
                        if (dmfVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(pre preVar) {
        this.zzf = preVar;
        this.zzc |= 4;
    }
}
