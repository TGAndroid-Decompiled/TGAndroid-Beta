package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class zdf extends dqf {
    private static final hqf zzb = new Object();
    private static final zdf zzd;
    private int zze;
    private sef zzf;
    private njf zzg;
    private lqf zzh = zrf.d;
    private gqf zzi = eqf.d;

    static {
        zdf zdfVar = new zdf();
        zzd = zdfVar;
        dqf.e(zdf.class, zdfVar);
    }

    public static wdf l() {
        return (wdf) zzd.j();
    }

    public static void m(zdf zdfVar, sef sefVar) {
        zdfVar.zzf = sefVar;
        zdfVar.zze |= 1;
    }

    public static void n(zdf zdfVar, ArrayList arrayList) {
        int i;
        gqf gqfVar = zdfVar.zzi;
        if (!((tof) gqfVar).a) {
            int size = gqfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            eqf eqfVar = (eqf) gqfVar;
            if (i >= eqfVar.c) {
                zdfVar.zzi = new eqf(Arrays.copyOf(eqfVar.b, i), eqfVar.c, true);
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
            ((eqf) zdfVar.zzi).zzh(((tcf) obj).a);
        }
    }

    @Override
    public final Object h(int i, dqf dqfVar) {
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
                    return new cqf(zzd);
                }
                return new zdf();
            }
            return new asf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", hjf.class, "zzi", raf.E});
        }
        return (byte) 1;
    }
}
