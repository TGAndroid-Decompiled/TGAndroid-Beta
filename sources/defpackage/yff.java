package defpackage;
public final class yff extends dqf {
    private static final yff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? dqfVar = new dqf();
        zzb = dqfVar;
        dqf.e(yff.class, dqfVar);
    }

    public static wff l() {
        return (wff) zzb.j();
    }

    public static void m(yff yffVar, int i) {
        yffVar.zzd |= 2;
        yffVar.zzf = i;
    }

    public static void n(yff yffVar, int i) {
        yffVar.zzd |= 4;
        yffVar.zzg = i;
    }

    public static void o(yff yffVar, int i) {
        yffVar.zzd |= 8;
        yffVar.zzh = i;
    }

    public static void p(yff yffVar, int i) {
        yffVar.zze = i - 1;
        yffVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, dqf dqfVar) {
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
                    return new cqf(zzb);
                }
                return new dqf();
            }
            return new asf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", kj5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
