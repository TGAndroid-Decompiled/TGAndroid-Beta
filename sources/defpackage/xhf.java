package defpackage;
public final class xhf extends xrf {
    private static final xhf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? xrfVar = new xrf();
        zzb = xrfVar;
        xrf.e(xhf.class, xrfVar);
    }

    public static vhf l() {
        return (vhf) zzb.j();
    }

    public static void m(xhf xhfVar, int i) {
        xhfVar.zzd |= 2;
        xhfVar.zzf = i;
    }

    public static void n(xhf xhfVar, int i) {
        xhfVar.zze = i - 1;
        xhfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, xrf xrfVar) {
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
                    return new wrf(zzb);
                }
                return new xrf();
            }
            return new utf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", rif.y, "zzf"});
        }
        return (byte) 1;
    }
}
