package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class zfi extends asi {
    private static final esi zzb = new yof((byte) 5);
    private static final zfi zzd;
    private int zze;
    private qgi zzf;
    private lli zzg;
    private isi zzh = wti.d;
    private dsi zzi = bsi.d;

    static {
        zfi zfiVar = new zfi();
        zzd = zfiVar;
        asi.e(zfi.class, zfiVar);
    }

    public static wfi l() {
        return (wfi) zzd.j();
    }

    public static void m(zfi zfiVar, qgi qgiVar) {
        zfiVar.zzf = qgiVar;
        zfiVar.zze |= 1;
    }

    public static void n(zfi zfiVar, ArrayList arrayList) {
        int i;
        dsi dsiVar = zfiVar.zzi;
        if (!((qqi) dsiVar).a) {
            int size = dsiVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            bsi bsiVar = (bsi) dsiVar;
            if (i >= bsiVar.c) {
                zfiVar.zzi = new bsi(Arrays.copyOf(bsiVar.b, i), bsiVar.c, true);
            } else {
                h58.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((bsi) zfiVar.zzi).zzh(((sei) obj).a);
        }
    }

    @Override
    public final Object h(int i, asi asiVar) {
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
                    return new zri(zzd);
                }
                return new zfi();
            }
            return new xti(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", fli.class, "zzi", wii.H});
        }
        return (byte) 1;
    }
}
