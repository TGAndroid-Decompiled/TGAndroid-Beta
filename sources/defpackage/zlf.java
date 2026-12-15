package defpackage;
public final class zlf extends nuf {
    private static final zlf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        zlf zlfVar = new zlf();
        zzb = zlfVar;
        nuf.e(zlf.class, zlfVar);
    }

    public static xlf l() {
        return (xlf) zzb.j();
    }

    public static void m(zlf zlfVar, String str) {
        str.getClass();
        zlfVar.zzd |= 1;
        zlfVar.zze = str;
    }

    @Override
    public final Object h(int i, nuf nufVar) {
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
                    return new muf(zzb);
                }
                return new zlf();
            }
            return new kwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
