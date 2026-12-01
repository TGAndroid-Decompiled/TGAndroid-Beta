package defpackage;
public final class xef extends cpf {
    private static final xef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? cpfVar = new cpf();
        zzb = cpfVar;
        cpf.e(xef.class, cpfVar);
    }

    public static vef l() {
        return (vef) zzb.j();
    }

    public static void m(xef xefVar, int i) {
        xefVar.zzd |= 2;
        xefVar.zzf = i;
    }

    public static void n(xef xefVar, int i) {
        xefVar.zzd |= 4;
        xefVar.zzg = i;
    }

    public static void o(xef xefVar, int i) {
        xefVar.zzd |= 8;
        xefVar.zzh = i;
    }

    public static void p(xef xefVar, int i) {
        xefVar.zze = i - 1;
        xefVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, cpf cpfVar) {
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
                    return new bpf(zzb);
                }
                return new cpf();
            }
            return new zqf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", qi5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
