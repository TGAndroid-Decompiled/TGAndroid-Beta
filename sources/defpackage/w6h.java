package defpackage;
public final class w6h extends ith {
    private static final w6h zzf;
    private static volatile x1i zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        w6h w6hVar = new w6h();
        zzf = w6hVar;
        ith.g(w6h.class, w6hVar);
    }

    public static v6h k() {
        return (v6h) ((eth) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new w6h();
            case 2:
                return new eth(zzf);
            case 3:
                return new n2i(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                x1i x1iVar2 = zzg;
                if (x1iVar2 == null) {
                    synchronized (w6h.class) {
                        x1i x1iVar3 = zzg;
                        x1iVar = x1iVar3;
                        if (x1iVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
