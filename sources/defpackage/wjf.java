package defpackage;
public final class wjf extends nuf {
    private static final wjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? nufVar = new nuf();
        zzb = nufVar;
        nuf.e(wjf.class, nufVar);
    }

    public static ujf l() {
        return (ujf) zzb.j();
    }

    public static void m(wjf wjfVar, int i) {
        wjfVar.zzd |= 2;
        wjfVar.zzf = i;
    }

    public static void n(wjf wjfVar, int i) {
        wjfVar.zzd |= 4;
        wjfVar.zzg = i;
    }

    public static void o(wjf wjfVar, int i) {
        wjfVar.zzd |= 8;
        wjfVar.zzh = i;
    }

    public static void p(wjf wjfVar, int i) {
        wjfVar.zzd |= 16;
        wjfVar.zzi = i;
    }

    public static void q(wjf wjfVar, int i) {
        wjfVar.zze = i - 1;
        wjfVar.zzd |= 1;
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
            return new kwf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", uuf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
