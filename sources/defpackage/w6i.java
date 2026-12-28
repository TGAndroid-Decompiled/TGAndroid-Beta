package defpackage;
public final class w6i extends vgi {
    private static final w6i zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? vgiVar = new vgi();
        zzb = vgiVar;
        vgi.e(w6i.class, vgiVar);
    }

    public static u6i l() {
        return (u6i) zzb.j();
    }

    public static void m(w6i w6iVar, int i) {
        w6iVar.zzd |= 2;
        w6iVar.zzf = i;
    }

    public static void n(w6i w6iVar, int i) {
        w6iVar.zze = i - 1;
        w6iVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, vgi vgiVar) {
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
                    return new ugi(zzb);
                }
                return new vgi();
            }
            return new sii(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", chi.y, "zzf"});
        }
        return (byte) 1;
    }
}
