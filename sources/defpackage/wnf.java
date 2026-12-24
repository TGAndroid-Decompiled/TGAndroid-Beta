package defpackage;
public final class wnf extends xxf {
    private static final wnf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? xxfVar = new xxf();
        zzb = xxfVar;
        xxf.e(wnf.class, xxfVar);
    }

    public static unf l() {
        return (unf) zzb.j();
    }

    public static void m(wnf wnfVar, int i) {
        wnfVar.zzd |= 2;
        wnfVar.zzf = i;
    }

    public static void n(wnf wnfVar, int i) {
        wnfVar.zze = i - 1;
        wnfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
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
                    return new wxf(zzb);
                }
                return new xxf();
            }
            return new uzf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", qof.y, "zzf"});
        }
        return (byte) 1;
    }
}
