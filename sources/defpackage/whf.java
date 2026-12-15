package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class whf extends buf {
    private static final fuf zzb = new Object();
    private static final whf zzd;
    private int zze;
    private pif zzf;
    private knf zzg;
    private juf zzh = xvf.d;
    private euf zzi = cuf.d;

    static {
        whf whfVar = new whf();
        zzd = whfVar;
        buf.e(whf.class, whfVar);
    }

    public static thf l() {
        return (thf) zzd.j();
    }

    public static void m(whf whfVar, pif pifVar) {
        whfVar.zzf = pifVar;
        whfVar.zze |= 1;
    }

    public static void n(whf whfVar, ArrayList arrayList) {
        int i;
        euf eufVar = whfVar.zzi;
        if (!((rsf) eufVar).a) {
            int size = eufVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            cuf cufVar = (cuf) eufVar;
            if (i >= cufVar.c) {
                whfVar.zzi = new cuf(Arrays.copyOf(cufVar.b, i), cufVar.c, true);
            } else {
                fd8.h();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((cuf) whfVar.zzi).zzh(((qgf) obj).a);
        }
    }

    @Override
    public final Object h(int i, buf bufVar) {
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
                    return new auf(zzd);
                }
                return new whf();
            }
            return new yvf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", enf.class, "zzi", oef.E});
        }
        return (byte) 1;
    }
}
