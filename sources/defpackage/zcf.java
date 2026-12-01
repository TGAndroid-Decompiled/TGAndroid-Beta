package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class zcf extends dpf {
    private static final hpf zzb = new Object();
    private static final zcf zzd;
    private int zze;
    private sdf zzf;
    private nif zzg;
    private lpf zzh = zqf.d;
    private gpf zzi = epf.d;

    static {
        zcf zcfVar = new zcf();
        zzd = zcfVar;
        dpf.e(zcf.class, zcfVar);
    }

    public static wcf l() {
        return (wcf) zzd.j();
    }

    public static void m(zcf zcfVar, sdf sdfVar) {
        zcfVar.zzf = sdfVar;
        zcfVar.zze |= 1;
    }

    public static void n(zcf zcfVar, ArrayList arrayList) {
        int i;
        gpf gpfVar = zcfVar.zzi;
        if (!((tnf) gpfVar).a) {
            int size = gpfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            epf epfVar = (epf) gpfVar;
            if (i >= epfVar.c) {
                zcfVar.zzi = new epf(Arrays.copyOf(epfVar.b, i), epfVar.c, true);
            } else {
                af8.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((epf) zcfVar.zzi).zzh(((tbf) obj).a);
        }
    }

    @Override
    public final Object h(int i, dpf dpfVar) {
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
                    return new cpf(zzd);
                }
                return new zcf();
            }
            return new arf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", hif.class, "zzi", r9f.E});
        }
        return (byte) 1;
    }
}
