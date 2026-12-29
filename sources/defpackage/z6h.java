package defpackage;
public final class z6h extends ith {
    private static final z6h zzg;
    private static volatile x1i zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        z6h z6hVar = new z6h();
        zzg = z6hVar;
        ith.g(z6h.class, z6hVar);
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new z6h();
            case 2:
                return new eth(zzg);
            case 3:
                return new n2i(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", z8h.h, "zze", z8h.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                x1i x1iVar2 = zzh;
                if (x1iVar2 == null) {
                    synchronized (z6h.class) {
                        x1i x1iVar3 = zzh;
                        x1iVar = x1iVar3;
                        if (x1iVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            x1iVar = obj;
                        }
                    }
                    return x1iVar;
                }
                return x1iVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i3g.b();
                break;
        }
        return null;
    }
}
