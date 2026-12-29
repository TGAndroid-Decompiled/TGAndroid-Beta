package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class vvg extends a8h {
    private static final vvg zzb;
    private y8h zzd = kgh.e;

    static {
        vvg vvgVar = new vvg();
        zzb = vvgVar;
        a8h.k(vvg.class, vvgVar);
    }

    public static ovg n() {
        return (ovg) zzb.f();
    }

    public static void o(vvg vvgVar, ArrayList arrayList) {
        y8h y8hVar = vvgVar.zzd;
        if (!((ayg) y8hVar).a) {
            y8hVar = y8hVar.zzd(y8hVar.size() << 1);
            vvgVar.zzd = y8hVar;
        }
        Charset charset = f9h.a;
        int size = arrayList.size();
        if (y8hVar instanceof ArrayList) {
            ((ArrayList) y8hVar).ensureCapacity(y8hVar.size() + size);
        } else if (y8hVar instanceof kgh) {
            kgh kghVar = (kgh) y8hVar;
            int i = kghVar.c + size;
            int length = kghVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    kghVar.b = Arrays.copyOf(kghVar.b, length);
                } else {
                    kghVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = y8hVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String p = sh4.p(y8hVar.size() - size2, "Element at index ", " is null.");
                int size4 = y8hVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        y8hVar.remove(size4);
                    } else {
                        i3g.j(p);
                        return;
                    }
                }
            } else {
                y8hVar.add(obj);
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
                    return new c6h(zzb);
                }
                return new vvg();
            }
            return new qgh(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", hvg.class});
        }
        return (byte) 1;
    }
}
