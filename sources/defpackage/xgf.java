package defpackage;
public final class xgf extends isf {
    private static final xgf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        xgf xgfVar = new xgf();
        zzb = xgfVar;
        isf.e(xgf.class, xgfVar);
    }

    public static ugf l() {
        return (ugf) zzb.j();
    }

    public static void m(xgf xgfVar, String str) {
        str.getClass();
        xgfVar.zzd |= 1;
        xgfVar.zze = str;
    }

    public static void n(xgf xgfVar, String str) {
        str.getClass();
        xgfVar.zzd |= 2;
        xgfVar.zzf = str;
    }

    @Override
    public final Object h(int i, isf isfVar) {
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
                    return new hsf(zzb);
                }
                return new xgf();
            }
            return new fuf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
