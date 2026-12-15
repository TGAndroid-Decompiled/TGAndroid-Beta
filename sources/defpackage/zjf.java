package defpackage;
public final class zjf extends nuf {
    private static final zjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? nufVar = new nuf();
        zzb = nufVar;
        nuf.e(zjf.class, nufVar);
    }

    public static yjf l() {
        return (yjf) zzb.j();
    }

    public static void m(zjf zjfVar, int i) {
        zjfVar.zzd |= 2;
        zjfVar.zzf = i;
    }

    public static void n(zjf zjfVar, int i) {
        zjfVar.zzd |= 4;
        zjfVar.zzg = i;
    }

    public static void o(zjf zjfVar, boolean z) {
        zjfVar.zzd |= 8;
        zjfVar.zzh = z;
    }

    public static void p(zjf zjfVar, int i) {
        zjfVar.zze = i - 1;
        zjfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, nuf nufVar) {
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
                    return new muf(zzb);
                }
                return new nuf();
            }
            return new kwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
