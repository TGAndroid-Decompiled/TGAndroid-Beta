package defpackage;
public final class xhi extends asi {
    private static final xhi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? asiVar = new asi();
        zzb = asiVar;
        asi.e(xhi.class, asiVar);
    }

    public static vhi l() {
        return (vhi) zzb.j();
    }

    public static void m(xhi xhiVar, int i) {
        xhiVar.zzd |= 2;
        xhiVar.zzf = i;
    }

    public static void n(xhi xhiVar, int i) {
        xhiVar.zzd |= 4;
        xhiVar.zzg = i;
    }

    public static void o(xhi xhiVar, int i) {
        xhiVar.zzd |= 8;
        xhiVar.zzh = i;
    }

    public static void p(xhi xhiVar, int i) {
        xhiVar.zze = i - 1;
        xhiVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, asi asiVar) {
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
                    return new zri(zzb);
                }
                return new asi();
            }
            return new xti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", ojh.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
