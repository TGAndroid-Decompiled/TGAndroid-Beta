package defpackage;
public final class wvf extends h7g {
    private static final wvf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        wvf wvfVar = new wvf();
        zzb = wvfVar;
        h7g.e(wvf.class, wvfVar);
    }

    public static tvf l() {
        return (tvf) zzb.j();
    }

    public static void m(wvf wvfVar, String str) {
        str.getClass();
        wvfVar.zzd |= 1;
        wvfVar.zze = str;
    }

    public static void n(wvf wvfVar, String str) {
        str.getClass();
        wvfVar.zzd |= 2;
        wvfVar.zzf = str;
    }

    @Override
    public final Object h(int i, h7g h7gVar) {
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
                    return new g7g(zzb);
                }
                return new wvf();
            }
            return new e9g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
