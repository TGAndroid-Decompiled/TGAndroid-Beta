package defpackage;
public final class xfh extends oqh {
    private static final xfh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? oqhVar = new oqh();
        zzb = oqhVar;
        oqh.e(xfh.class, oqhVar);
    }

    public static vfh l() {
        return (vfh) zzb.j();
    }

    public static void m(xfh xfhVar, int i) {
        xfhVar.zzd |= 2;
        xfhVar.zzf = i;
    }

    public static void n(xfh xfhVar, int i) {
        xfhVar.zzd |= 4;
        xfhVar.zzg = i;
    }

    public static void o(xfh xfhVar, int i) {
        xfhVar.zzd |= 8;
        xfhVar.zzh = i;
    }

    public static void p(xfh xfhVar, int i) {
        xfhVar.zzd |= 16;
        xfhVar.zzi = i;
    }

    public static void q(xfh xfhVar, int i) {
        xfhVar.zze = i - 1;
        xfhVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, oqh oqhVar) {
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
                    return new nqh(zzb);
                }
                return new oqh();
            }
            return new lsh(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", sr5.w, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
