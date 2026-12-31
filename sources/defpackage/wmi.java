package defpackage;
public final class wmi extends asi {
    private static final wmi zzb;
    private int zzd;
    private isi zze;
    private isi zzf;
    private lni zzg;

    static {
        wmi wmiVar = new wmi();
        zzb = wmiVar;
        asi.e(wmi.class, wmiVar);
    }

    public wmi() {
        wti wtiVar = wti.d;
        this.zze = wtiVar;
        this.zzf = wtiVar;
    }

    @Override
    public final Object h(int i, asi asiVar) {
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
                    return new zri(zzb);
                }
                return new wmi();
            }
            return new xti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", uni.class, "zzf", kji.class, "zzg"});
        }
        return (byte) 1;
    }
}
