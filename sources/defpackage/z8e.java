package defpackage;
public final class z8e extends nve {
    private static final z8e zzf;
    private static volatile d4f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        z8e z8eVar = new z8e();
        zzf = z8eVar;
        nve.g(z8e.class, z8eVar);
    }

    public static y8e k() {
        return (y8e) ((jve) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new z8e();
            case 2:
                return new jve(zzf);
            case 3:
                return new s4f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                d4f d4fVar2 = zzg;
                if (d4fVar2 == null) {
                    synchronized (z8e.class) {
                        d4f d4fVar3 = zzg;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            d4fVar = obj;
                        }
                    }
                    return d4fVar;
                }
                return d4fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                w3d.b();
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
