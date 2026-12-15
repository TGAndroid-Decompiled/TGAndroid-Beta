package defpackage;
public final class x6f extends xhe {
    private static final x6f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? xheVar = new xhe();
        zzb = xheVar;
        xhe.k(x6f.class, xheVar);
    }

    public static void n(x6f x6fVar, boolean z) {
        x6fVar.zzd |= 8;
        x6fVar.zzh = z;
    }

    public static void o(x6f x6fVar, int i) {
        x6fVar.zzd |= 16;
        x6fVar.zzi = i;
    }

    public static void p(x6f x6fVar, long j) {
        x6fVar.zzd |= 4;
        x6fVar.zzg = j;
    }

    public static void q(x6f x6fVar) {
        x6fVar.zzd |= 2;
        x6fVar.zzf = true;
    }

    public static p6f r() {
        return (p6f) zzb.f();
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
                    return new zfe(zzb);
                }
                return new xhe();
            }
            return new pqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
