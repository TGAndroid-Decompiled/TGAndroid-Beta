package defpackage;
public final class y6h extends ith {
    private static final quh zzd = new mif((byte) 3);
    private static final y6h zze;
    private static volatile x1i zzf;
    private vuh zzc = ith.i();

    static {
        y6h y6hVar = new y6h();
        zze = y6hVar;
        ith.g(y6h.class, y6hVar);
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new y6h();
            case 2:
                return new eth(zze);
            case 3:
                return new n2i(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", z8h.h});
            case 4:
                return zze;
            case 5:
                x1i x1iVar2 = zzf;
                if (x1iVar2 == null) {
                    synchronized (y6h.class) {
                        x1i x1iVar3 = zzf;
                        x1iVar = x1iVar3;
                        if (x1iVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
