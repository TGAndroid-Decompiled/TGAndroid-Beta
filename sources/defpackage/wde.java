package defpackage;
public final class wde extends l0f {
    private static final wde zzf;
    private static volatile a9f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        wde wdeVar = new wde();
        zzf = wdeVar;
        l0f.g(wde.class, wdeVar);
    }

    public static vde k() {
        return (vde) ((h0f) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new wde();
            case 2:
                return new h0f(zzf);
            case 3:
                return new p9f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                a9f a9fVar2 = zzg;
                if (a9fVar2 == null) {
                    synchronized (wde.class) {
                        a9f a9fVar3 = zzg;
                        a9fVar = a9fVar3;
                        if (a9fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
