package defpackage;
public final class vuf extends v4g {
    private static final vuf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? v4gVar = new v4g();
        zzb = v4gVar;
        v4g.e(vuf.class, v4gVar);
    }

    public static tuf l() {
        return (tuf) zzb.j();
    }

    public static void m(vuf vufVar, int i) {
        vufVar.zzd |= 2;
        vufVar.zzf = i;
    }

    public static void n(vuf vufVar, int i) {
        vufVar.zze = i - 1;
        vufVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, v4g v4gVar) {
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
                    return new u4g(zzb);
                }
                return new v4g();
            }
            return new s6g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", c5g.y, "zzf"});
        }
        return (byte) 1;
    }
}
