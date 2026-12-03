package defpackage;
public final class xff extends cqf {
    private static final xff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? cqfVar = new cqf();
        zzb = cqfVar;
        cqf.e(xff.class, cqfVar);
    }

    public static vff l() {
        return (vff) zzb.j();
    }

    public static void m(xff xffVar, int i) {
        xffVar.zzd |= 2;
        xffVar.zzf = i;
    }

    public static void n(xff xffVar, int i) {
        xffVar.zzd |= 4;
        xffVar.zzg = i;
    }

    public static void o(xff xffVar, int i) {
        xffVar.zzd |= 8;
        xffVar.zzh = i;
    }

    public static void p(xff xffVar, int i) {
        xffVar.zze = i - 1;
        xffVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, cqf cqfVar) {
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
                    return new bqf(zzb);
                }
                return new cqf();
            }
            return new zrf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", lj5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
