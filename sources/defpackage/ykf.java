package defpackage;
public final class ykf extends rrf {
    private static final ykf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        ykf ykfVar = new ykf();
        zzb = ykfVar;
        rrf.e(ykf.class, ykfVar);
    }

    @Override
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (rrfVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new qrf(zzb);
                }
                return new ykf();
            }
            return new otf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", tj5.s, "zzf", "zzg", yrf.F});
        }
        return Byte.valueOf(this.zzh);
    }
}
