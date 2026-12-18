package defpackage;
public final class zqe extends odf {
    private static final zqe zzf;
    private static volatile dmf zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        zqe zqeVar = new zqe();
        zzf = zqeVar;
        odf.g(zqe.class, zqeVar);
    }

    public static yqe k() {
        return (yqe) ((kdf) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new zqe();
            case 2:
                return new kdf(zzf);
            case 3:
                return new smf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                dmf dmfVar2 = zzg;
                if (dmfVar2 == null) {
                    synchronized (zqe.class) {
                        dmf dmfVar3 = zzg;
                        dmfVar = dmfVar3;
                        if (dmfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
