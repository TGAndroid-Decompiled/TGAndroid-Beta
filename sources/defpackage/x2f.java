package defpackage;
public final class x2f extends afe {
    private static final x2f zzb;
    private int zzd;
    private cwe zze;
    private long zzf;

    static {
        ?? afeVar = new afe();
        zzb = afeVar;
        afe.k(x2f.class, afeVar);
    }

    public static void n(x2f x2fVar, cwe cweVar) {
        x2fVar.zze = cweVar;
        x2fVar.zzd |= 1;
    }

    public static void o(x2f x2fVar, long j) {
        x2fVar.zzd |= 2;
        x2fVar.zzf = j;
    }

    public static m2f p() {
        return (m2f) zzb.f();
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
                    return new cde(zzb);
                }
                return new afe();
            }
            return new rne(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
