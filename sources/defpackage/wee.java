package defpackage;
public final class wee extends j1f {
    private static final q2f zzd = new xid((byte) 2);
    private static final wee zze;
    private static volatile z9f zzf;
    private v2f zzc = j1f.i();

    static {
        wee weeVar = new wee();
        zze = weeVar;
        j1f.g(wee.class, weeVar);
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new wee();
            case 2:
                return new f1f(zze);
            case 3:
                return new oaf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", xge.h});
            case 4:
                return zze;
            case 5:
                z9f z9fVar2 = zzf;
                if (z9fVar2 == null) {
                    synchronized (wee.class) {
                        z9f z9fVar3 = zzf;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
