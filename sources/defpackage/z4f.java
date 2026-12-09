package defpackage;
public final class z4f extends yfe {
    private static final z4f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? yfeVar = new yfe();
        zzb = yfeVar;
        yfe.k(z4f.class, yfeVar);
    }

    public static void n(z4f z4fVar, boolean z) {
        z4fVar.zzd |= 8;
        z4fVar.zzh = z;
    }

    public static void o(z4f z4fVar, int i) {
        z4fVar.zzd |= 16;
        z4fVar.zzi = i;
    }

    public static void p(z4f z4fVar, long j) {
        z4fVar.zzd |= 4;
        z4fVar.zzg = j;
    }

    public static void q(z4f z4fVar) {
        z4fVar.zzd |= 2;
        z4fVar.zzf = true;
    }

    public static r4f r() {
        return (r4f) zzb.f();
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
                    return new aee(zzb);
                }
                return new yfe();
            }
            return new qoe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
