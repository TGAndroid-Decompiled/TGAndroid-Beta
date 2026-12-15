package defpackage;
public final class yjf extends puf {
    private static final yjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? pufVar = new puf();
        zzb = pufVar;
        puf.e(yjf.class, pufVar);
    }

    public static wjf l() {
        return (wjf) zzb.j();
    }

    public static void m(yjf yjfVar, int i) {
        yjfVar.zzd |= 2;
        yjfVar.zzf = i;
    }

    public static void n(yjf yjfVar, int i) {
        yjfVar.zzd |= 4;
        yjfVar.zzg = i;
    }

    public static void o(yjf yjfVar, int i) {
        yjfVar.zzd |= 8;
        yjfVar.zzh = i;
    }

    public static void p(yjf yjfVar, int i) {
        yjfVar.zzd |= 16;
        yjfVar.zzi = i;
    }

    public static void q(yjf yjfVar, int i) {
        yjfVar.zze = i - 1;
        yjfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, puf pufVar) {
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
                    return new ouf(zzb);
                }
                return new puf();
            }
            return new mwf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", wuf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
