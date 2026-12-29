package defpackage;
public final class z9i extends pki {
    private static final z9i zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? pkiVar = new pki();
        zzb = pkiVar;
        pki.e(z9i.class, pkiVar);
    }

    public static x9i l() {
        return (x9i) zzb.j();
    }

    public static void m(z9i z9iVar, int i) {
        z9iVar.zzd |= 2;
        z9iVar.zzf = i;
    }

    public static void n(z9i z9iVar, int i) {
        z9iVar.zzd |= 4;
        z9iVar.zzg = i;
    }

    public static void o(z9i z9iVar, int i) {
        z9iVar.zzd |= 8;
        z9iVar.zzh = i;
    }

    public static void p(z9i z9iVar, int i) {
        z9iVar.zzd |= 16;
        z9iVar.zzi = i;
    }

    public static void q(z9i z9iVar, int i) {
        z9iVar.zze = i - 1;
        z9iVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, pki pkiVar) {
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
                    return new oki(zzb);
                }
                return new pki();
            }
            return new mmi(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", fm5.x, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
