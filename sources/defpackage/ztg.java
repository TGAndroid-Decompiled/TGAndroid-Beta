package defpackage;
public final class ztg extends ydg {
    private static final ztg zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        ztg ztgVar = new ztg();
        zzb = ztgVar;
        ydg.k(ztg.class, ztgVar);
    }

    public static void o(ztg ztgVar, xvg xvgVar) {
        ztgVar.zzh = xvgVar.a;
        ztgVar.zzd |= 2;
    }

    public static void p(ztg ztgVar, zzg zzgVar) {
        ztgVar.zzf = zzgVar;
        ztgVar.zze = 4;
    }

    public static void q(ztg ztgVar, x2h x2hVar) {
        ztgVar.zzf = x2hVar;
        ztgVar.zze = 3;
    }

    public static void r(ztg ztgVar, int i) {
        ztgVar.zzg = i - 1;
        ztgVar.zzd |= 1;
    }

    public static htg s() {
        return (htg) zzb.f();
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new acg(zzb);
                }
                return new ztg();
            }
            return new pmg(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", u2g.c, fyg.class, x2h.class, zzg.class, "zzh", u2g.e});
        }
        return (byte) 1;
    }

    public final zzg n() {
        if (this.zze == 4) {
            return (zzg) this.zzf;
        }
        return zzg.o();
    }
}
