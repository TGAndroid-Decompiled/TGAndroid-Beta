package defpackage;
public final class x3f extends vhe {
    private static final x3f zzb;
    private int zzd;
    private tie zze = hqe.e;
    private String zzf = "";
    private boolean zzg;

    static {
        x3f x3fVar = new x3f();
        zzb = x3fVar;
        vhe.k(x3f.class, x3fVar);
    }

    public static void n(x3f x3fVar, boolean z) {
        x3fVar.zzd |= 2;
        x3fVar.zzg = z;
    }

    public static x3f o() {
        return zzb;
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
                    return new xfe(zzb);
                }
                return new x3f();
            }
            return new nqe(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", n3f.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
