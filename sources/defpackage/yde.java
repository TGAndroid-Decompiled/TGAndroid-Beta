package defpackage;
public final class yde extends l0f {
    private static final s1f zzd = new yhd((byte) 2);
    private static final yde zze;
    private static volatile a9f zzf;
    private x1f zzc = l0f.i();

    static {
        yde ydeVar = new yde();
        zze = ydeVar;
        l0f.g(yde.class, ydeVar);
    }

    @Override
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new yde();
            case 2:
                return new h0f(zze);
            case 3:
                return new p9f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", zfe.h});
            case 4:
                return zze;
            case 5:
                a9f a9fVar2 = zzf;
                if (a9fVar2 == null) {
                    synchronized (yde.class) {
                        a9f a9fVar3 = zzf;
                        a9fVar = a9fVar3;
                        if (a9fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            a9fVar = obj;
                        }
                    }
                    return a9fVar;
                }
                return a9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                b8d.b();
                break;
        }
        return null;
    }
}
