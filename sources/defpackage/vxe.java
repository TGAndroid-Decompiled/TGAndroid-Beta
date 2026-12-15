package defpackage;
public final class vxe extends the {
    private static final vxe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        vxe vxeVar = new vxe();
        zzb = vxeVar;
        the.k(vxe.class, vxeVar);
    }

    public static void o(vxe vxeVar, tze tzeVar) {
        vxeVar.zzh = tzeVar.a;
        vxeVar.zzd |= 2;
    }

    public static void p(vxe vxeVar, v3f v3fVar) {
        vxeVar.zzf = v3fVar;
        vxeVar.zze = 4;
    }

    public static void q(vxe vxeVar, t6f t6fVar) {
        vxeVar.zzf = t6fVar;
        vxeVar.zze = 3;
    }

    public static void r(vxe vxeVar, int i) {
        vxeVar.zzg = i - 1;
        vxeVar.zzd |= 1;
    }

    public static dxe s() {
        return (dxe) zzb.f();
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
                    return new vfe(zzb);
                }
                return new vxe();
            }
            return new lqe(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", p6e.c, b2f.class, t6f.class, v3f.class, "zzh", p6e.e});
        }
        return (byte) 1;
    }

    public final v3f n() {
        if (this.zze == 4) {
            return (v3f) this.zzf;
        }
        return v3f.o();
    }
}
