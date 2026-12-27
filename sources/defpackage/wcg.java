package defpackage;
public final class wcg extends hzg {
    private static final p0h zzd = new boe((byte) 3);
    private static final wcg zze;
    private static volatile x7h zzf;
    private t0h zzc = hzg.i();

    static {
        wcg wcgVar = new wcg();
        zze = wcgVar;
        hzg.g(wcg.class, wcgVar);
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new wcg();
            case 2:
                return new dzg(zze);
            case 3:
                return new m8h(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", xeg.h});
            case 4:
                return zze;
            case 5:
                x7h x7hVar2 = zzf;
                if (x7hVar2 == null) {
                    synchronized (wcg.class) {
                        x7h x7hVar3 = zzf;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            x7hVar = obj;
                        }
                    }
                    return x7hVar;
                }
                return x7hVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                yaf.a();
                break;
        }
        return null;
    }
}
