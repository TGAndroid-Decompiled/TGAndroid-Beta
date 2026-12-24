package defpackage;
public final class w7f extends gle {
    private static final w7f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private o4f zzg;
    private a5f zzh;

    static {
        w7f w7fVar = new w7f();
        zzb = w7fVar;
        gle.k(w7f.class, w7fVar);
    }

    public static void n(w7f w7fVar, h0f h0fVar) {
        w7fVar.zzf = h0fVar;
        w7fVar.zze = 2;
    }

    public static void o(w7f w7fVar, h1f h1fVar) {
        w7fVar.zzf = h1fVar;
        w7fVar.zze = 3;
    }

    public static void p(w7f w7fVar, x2f x2fVar) {
        x2fVar.getClass();
        w7fVar.zzf = x2fVar;
        w7fVar.zze = 7;
    }

    public static void q(w7f w7fVar, o4f o4fVar) {
        o4fVar.getClass();
        w7fVar.zzg = o4fVar;
        w7fVar.zzd |= 1;
    }

    public static void r(w7f w7fVar, c9f c9fVar) {
        w7fVar.zzf = c9fVar;
        w7fVar.zze = 8;
    }

    public static void s(w7f w7fVar, r9f r9fVar) {
        w7fVar.zzf = r9fVar;
        w7fVar.zze = 4;
    }

    public static o7f t() {
        return (o7f) zzb.f();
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
                    return new ije(zzb);
                }
                return new w7f();
            }
            return new xte(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", h0f.class, h1f.class, r9f.class, y3f.class, "zzh", x2f.class, c9f.class});
        }
        return (byte) 1;
    }
}
