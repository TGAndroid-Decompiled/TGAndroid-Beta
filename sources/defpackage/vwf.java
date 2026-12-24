package defpackage;
public final class vwf extends h7g {
    private static final vwf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? h7gVar = new h7g();
        zzb = h7gVar;
        h7g.e(vwf.class, h7gVar);
    }

    public static twf l() {
        return (twf) zzb.j();
    }

    public static void m(vwf vwfVar, int i) {
        vwfVar.zzd |= 2;
        vwfVar.zzf = i;
    }

    public static void n(vwf vwfVar, int i) {
        vwfVar.zzd |= 4;
        vwfVar.zzg = i;
    }

    public static void o(vwf vwfVar, boolean z) {
        vwfVar.zzd |= 8;
        vwfVar.zzh = z;
    }

    public static void p(vwf vwfVar, int i) {
        vwfVar.zze = i - 1;
        vwfVar.zzd |= 1;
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
                return new h7g();
            }
            return new e9g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", nu7.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
