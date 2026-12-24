package defpackage;
public final class xnf extends xxf {
    private static final xnf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? xxfVar = new xxf();
        zzb = xxfVar;
        xxf.e(xnf.class, xxfVar);
    }

    public static vnf l() {
        return (vnf) zzb.j();
    }

    public static void m(xnf xnfVar, int i) {
        xnfVar.zzd |= 2;
        xnfVar.zzf = i;
    }

    public static void n(xnf xnfVar, int i) {
        xnfVar.zze = i - 1;
        xnfVar.zzd |= 1;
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
            return new uzf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", rof.y, "zzf"});
        }
        return (byte) 1;
    }
}
