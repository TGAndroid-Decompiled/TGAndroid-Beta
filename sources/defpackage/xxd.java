package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class xxd extends dae {
    private static final xxd zzb;
    private bbe zzd = pie.e;

    static {
        xxd xxdVar = new xxd();
        zzb = xxdVar;
        dae.k(xxd.class, xxdVar);
    }

    public static qxd n() {
        return (qxd) zzb.f();
    }

    public static void o(xxd xxdVar, ArrayList arrayList) {
        bbe bbeVar = xxdVar.zzd;
        if (!((b0e) bbeVar).a) {
            bbeVar = bbeVar.zzd(bbeVar.size() << 1);
            xxdVar.zzd = bbeVar;
        }
        Charset charset = ibe.a;
        int size = arrayList.size();
        if (bbeVar instanceof ArrayList) {
            ((ArrayList) bbeVar).ensureCapacity(bbeVar.size() + size);
        } else if (bbeVar instanceof pie) {
            pie pieVar = (pie) bbeVar;
            int i = pieVar.c + size;
            int length = pieVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    pieVar.b = Arrays.copyOf(pieVar.b, length);
                } else {
                    pieVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = bbeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = te4.n(bbeVar.size() - size2, "Element at index ", " is null.");
                int size4 = bbeVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        bbeVar.remove(size4);
                    } else {
                        w3d.j(n);
                        return;
                    }
                }
            } else {
                bbeVar.add(obj);
            }
        }
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new f8e(zzb);
                }
                return new xxd();
            }
            return new vie(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", jxd.class});
        }
        return (byte) 1;
    }
}
