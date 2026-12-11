package defpackage;

import java.util.List;
public final class wee extends a1f {
    private static final wee zzl;
    private static volatile q9f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private x2f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private x2f zzk;

    static {
        wee weeVar = new wee();
        zzl = weeVar;
        a1f.g(wee.class, weeVar);
    }

    public wee() {
        haf hafVar = haf.d;
        this.zzf = hafVar;
        this.zzh = "";
        this.zzk = hafVar;
    }

    public static vee m() {
        return (vee) ((w0f) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new wee();
            case 2:
                return new w0f(zzl);
            case 3:
                return new faf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", qge.c, "zzh", "zzi", "zzj", "zzk", kfe.class});
            case 4:
                return zzl;
            case 5:
                q9f q9fVar2 = zzm;
                if (q9fVar2 == null) {
                    synchronized (wee.class) {
                        q9f q9fVar3 = zzm;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            q9fVar = obj;
                        }
                    }
                    return q9fVar;
                }
                return q9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                t8d.b();
                break;
        }
        return null;
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        int i;
        x2f x2fVar = this.zzk;
        if (!x2fVar.zza()) {
            int size = x2fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = x2fVar.zza(i);
        }
        dre.a(list, this.zzk);
    }

    public final void l(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void n(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }
}
