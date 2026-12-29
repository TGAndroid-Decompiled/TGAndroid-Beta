package defpackage;
public final class ywh extends a8h {
    private static final ywh zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? a8hVar = new a8h();
        zzb = a8hVar;
        a8h.k(ywh.class, a8hVar);
    }

    public static void n(ywh ywhVar, boolean z) {
        ywhVar.zzd |= 8;
        ywhVar.zzh = z;
    }

    public static void o(ywh ywhVar) {
        ywhVar.zzd |= 16;
        ywhVar.zzi = 0;
    }

    public static void p(ywh ywhVar, long j) {
        ywhVar.zzd |= 4;
        ywhVar.zzg = j;
    }

    public static void q(ywh ywhVar) {
        ywhVar.zzd |= 2;
        ywhVar.zzf = true;
    }

    public static qwh r() {
        return (qwh) zzb.f();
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
                    return new c6h(zzb);
                }
                return new a8h();
            }
            return new qgh(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
