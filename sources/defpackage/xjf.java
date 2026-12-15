package defpackage;
public final class xjf extends luf {
    private static final xjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? lufVar = new luf();
        zzb = lufVar;
        luf.e(xjf.class, lufVar);
    }

    public static wjf l() {
        return (wjf) zzb.j();
    }

    public static void m(xjf xjfVar, int i) {
        xjfVar.zzd |= 2;
        xjfVar.zzf = i;
    }

    public static void n(xjf xjfVar, int i) {
        xjfVar.zzd |= 4;
        xjfVar.zzg = i;
    }

    public static void o(xjf xjfVar, boolean z) {
        xjfVar.zzd |= 8;
        xjfVar.zzh = z;
    }

    public static void p(xjf xjfVar, int i) {
        xjfVar.zze = i - 1;
        xjfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, luf lufVar) {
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
                    return new kuf(zzb);
                }
                return new luf();
            }
            return new iwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
