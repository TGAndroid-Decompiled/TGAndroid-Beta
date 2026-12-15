package defpackage;
public final class z3f extends xhe {
    private static final z3f zzb;
    private int zzd;
    private vie zze = jqe.e;
    private String zzf = "";
    private boolean zzg;

    static {
        z3f z3fVar = new z3f();
        zzb = z3fVar;
        xhe.k(z3f.class, z3fVar);
    }

    public static void n(z3f z3fVar, boolean z) {
        z3fVar.zzd |= 2;
        z3fVar.zzg = z;
    }

    public static z3f o() {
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
                    return new zfe(zzb);
                }
                return new z3f();
            }
            return new pqe(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", p3f.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
