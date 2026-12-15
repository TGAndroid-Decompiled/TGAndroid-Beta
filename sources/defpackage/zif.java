package defpackage;
public final class zif extends luf {
    private static final zif zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        zif zifVar = new zif();
        zzb = zifVar;
        luf.e(zif.class, zifVar);
    }

    public static wif l() {
        return (wif) zzb.j();
    }

    public static void m(zif zifVar, String str) {
        str.getClass();
        zifVar.zzd |= 1;
        zifVar.zze = str;
    }

    public static void n(zif zifVar, String str) {
        str.getClass();
        zifVar.zzd |= 2;
        zifVar.zzf = str;
    }

    @Override
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new kuf(zzb);
                }
                return new zif();
            }
            return new iwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
