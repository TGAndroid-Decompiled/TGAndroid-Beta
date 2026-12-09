package defpackage;
public final class yee extends j1f {
    private static final yee zzd;
    private static volatile z9f zze;
    private g3f zzc = qaf.d;

    static {
        yee yeeVar = new yee();
        zzd = yeeVar;
        j1f.g(yee.class, yeeVar);
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new yee();
            case 2:
                return new f1f(zzd);
            case 3:
                return new oaf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", qfe.class});
            case 4:
                return zzd;
            case 5:
                z9f z9fVar2 = zze;
                if (z9fVar2 == null) {
                    synchronized (yee.class) {
                        z9f z9fVar3 = zze;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            z9fVar = obj;
                        }
                    }
                    return z9fVar;
                }
                return z9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                c9d.b();
                break;
        }
        return null;
    }
}
