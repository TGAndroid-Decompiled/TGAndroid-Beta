package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class ydf extends cqf {
    private static final gqf zzb = new Object();
    private static final ydf zzd;
    private int zze;
    private ref zzf;
    private mjf zzg;
    private kqf zzh = yrf.d;
    private fqf zzi = dqf.d;

    static {
        ydf ydfVar = new ydf();
        zzd = ydfVar;
        cqf.e(ydf.class, ydfVar);
    }

    public static vdf l() {
        return (vdf) zzd.j();
    }

    public static void m(ydf ydfVar, ref refVar) {
        ydfVar.zzf = refVar;
        ydfVar.zze |= 1;
    }

    public static void n(ydf ydfVar, ArrayList arrayList) {
        int i;
        fqf fqfVar = ydfVar.zzi;
        if (!((sof) fqfVar).a) {
            int size = fqfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            dqf dqfVar = (dqf) fqfVar;
            if (i >= dqfVar.c) {
                ydfVar.zzi = new dqf(Arrays.copyOf(dqfVar.b, i), dqfVar.c, true);
            } else {
                zf8.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((dqf) ydfVar.zzi).zzh(((scf) obj).a);
        }
    }

    @Override
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzd;
                    }
                    return new bqf(zzd);
                }
                return new ydf();
            }
            return new zrf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", gjf.class, "zzi", qaf.E});
        }
        return (byte) 1;
    }
}
