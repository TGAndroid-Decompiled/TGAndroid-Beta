package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class wbf extends aof {
    private static final eof zzb = new Object();
    private static final wbf zzd;
    private int zze;
    private pcf zzf;
    private khf zzg;
    private iof zzh = wpf.d;
    private dof zzi = bof.d;

    static {
        wbf wbfVar = new wbf();
        zzd = wbfVar;
        aof.e(wbf.class, wbfVar);
    }

    public static tbf l() {
        return (tbf) zzd.j();
    }

    public static void m(wbf wbfVar, pcf pcfVar) {
        wbfVar.zzf = pcfVar;
        wbfVar.zze |= 1;
    }

    public static void n(wbf wbfVar, ArrayList arrayList) {
        int i;
        dof dofVar = wbfVar.zzi;
        if (!((qmf) dofVar).a) {
            int size = dofVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            bof bofVar = (bof) dofVar;
            if (i >= bofVar.c) {
                wbfVar.zzi = new bof(Arrays.copyOf(bofVar.b, i), bofVar.c, true);
            } else {
                vd8.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((bof) wbfVar.zzi).zzh(((qaf) obj).a);
        }
    }

    @Override
    public final Object h(int i, aof aofVar) {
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
                    return new znf(zzd);
                }
                return new wbf();
            }
            return new xpf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", ehf.class, "zzi", o8f.E});
        }
        return (byte) 1;
    }
}
