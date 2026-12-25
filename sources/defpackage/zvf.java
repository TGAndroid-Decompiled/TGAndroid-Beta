package defpackage;
public final class zvf extends y5g {
    private static final zvf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? y5gVar = new y5g();
        zzb = y5gVar;
        y5g.e(zvf.class, y5gVar);
    }

    public static xvf l() {
        return (xvf) zzb.j();
    }

    public static void m(zvf zvfVar, int i) {
        zvfVar.zzd |= 2;
        zvfVar.zzf = i;
    }

    public static void n(zvf zvfVar, int i) {
        zvfVar.zze = i - 1;
        zvfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, y5g y5gVar) {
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
                    return new x5g(zzb);
                }
                return new y5g();
            }
            return new v7g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", f6g.y, "zzf"});
        }
        return (byte) 1;
    }
}
