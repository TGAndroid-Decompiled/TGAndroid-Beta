package defpackage;
public final class wpf extends puf {
    private static final wpf zzb;
    private int zzd;
    private String zze = "";
    private xuf zzf;
    private xuf zzg;
    private boolean zzh;

    static {
        wpf wpfVar = new wpf();
        zzb = wpfVar;
        puf.e(wpf.class, wpfVar);
    }

    public wpf() {
        lwf lwfVar = lwf.d;
        this.zzf = lwfVar;
        this.zzg = lwfVar;
    }

    @Override
    public final Object h(int i, puf pufVar) {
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
                    return new ouf(zzb);
                }
                return new wpf();
            }
            return new mwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", ymf.class, "zzg", bmf.class, "zzh"});
        }
        return (byte) 1;
    }
}
