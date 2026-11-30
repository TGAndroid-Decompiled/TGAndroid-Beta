package defpackage;
public final class xaf extends imf {
    private static final xaf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        xaf xafVar = new xaf();
        zzb = xafVar;
        imf.e(xaf.class, xafVar);
    }

    public static uaf l() {
        return (uaf) zzb.j();
    }

    public static void m(xaf xafVar, String str) {
        str.getClass();
        xafVar.zzd |= 1;
        xafVar.zze = str;
    }

    public static void n(xaf xafVar, String str) {
        str.getClass();
        xafVar.zzd |= 2;
        xafVar.zzf = str;
    }

    @Override
    public final Object h(int i, imf imfVar) {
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
                    return new hmf(zzb);
                }
                return new xaf();
            }
            return new fof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
