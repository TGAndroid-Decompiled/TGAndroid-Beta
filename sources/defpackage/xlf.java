package defpackage;
public final class xlf extends luf {
    private static final xlf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        xlf xlfVar = new xlf();
        zzb = xlfVar;
        luf.e(xlf.class, xlfVar);
    }

    public static vlf l() {
        return (vlf) zzb.j();
    }

    public static void m(xlf xlfVar, String str) {
        str.getClass();
        xlfVar.zzd |= 1;
        xlfVar.zze = str;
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
                return new xlf();
            }
            return new iwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
