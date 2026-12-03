package defpackage;
public final class ykf extends cqf {
    private static final ykf zzb;
    private int zzd;
    private kqf zze;
    private kqf zzf;
    private nlf zzg;

    static {
        ykf ykfVar = new ykf();
        zzb = ykfVar;
        cqf.e(ykf.class, ykfVar);
    }

    public ykf() {
        yrf yrfVar = yrf.d;
        this.zze = yrfVar;
        this.zzf = yrfVar;
    }

    @Override
    public final Object h(int i, cqf cqfVar) {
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
                    return new bqf(zzb);
                }
                return new ykf();
            }
            return new zrf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", wlf.class, "zzf", khf.class, "zzg"});
        }
        return (byte) 1;
    }
}
