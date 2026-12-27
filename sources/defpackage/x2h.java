package defpackage;
public final class x2h extends ydg {
    private static final x2h zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? ydgVar = new ydg();
        zzb = ydgVar;
        ydg.k(x2h.class, ydgVar);
    }

    public static void n(x2h x2hVar, boolean z) {
        x2hVar.zzd |= 8;
        x2hVar.zzh = z;
    }

    public static void o(x2h x2hVar) {
        x2hVar.zzd |= 16;
        x2hVar.zzi = 0;
    }

    public static void p(x2h x2hVar, long j) {
        x2hVar.zzd |= 4;
        x2hVar.zzg = j;
    }

    public static void q(x2h x2hVar) {
        x2hVar.zzd |= 2;
        x2hVar.zzf = true;
    }

    public static p2h r() {
        return (p2h) zzb.f();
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
                return new ydg();
            }
            return new pmg(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
