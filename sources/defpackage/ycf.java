package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class ycf extends cpf {
    private static final gpf zzb = new Object();
    private static final ycf zzd;
    private int zze;
    private rdf zzf;
    private mif zzg;
    private kpf zzh = yqf.d;
    private fpf zzi = dpf.d;

    static {
        ycf ycfVar = new ycf();
        zzd = ycfVar;
        cpf.e(ycf.class, ycfVar);
    }

    public static vcf l() {
        return (vcf) zzd.j();
    }

    public static void m(ycf ycfVar, rdf rdfVar) {
        ycfVar.zzf = rdfVar;
        ycfVar.zze |= 1;
    }

    public static void n(ycf ycfVar, ArrayList arrayList) {
        int i;
        fpf fpfVar = ycfVar.zzi;
        if (!((snf) fpfVar).a) {
            int size = fpfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            dpf dpfVar = (dpf) fpfVar;
            if (i >= dpfVar.c) {
                ycfVar.zzi = new dpf(Arrays.copyOf(dpfVar.b, i), dpfVar.c, true);
            } else {
                ze8.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((dpf) ycfVar.zzi).zzh(((sbf) obj).a);
        }
    }

    @Override
    public final Object h(int i, cpf cpfVar) {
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
                    return new bpf(zzd);
                }
                return new ycf();
            }
            return new zqf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", gif.class, "zzi", q9f.E});
        }
        return (byte) 1;
    }
}
