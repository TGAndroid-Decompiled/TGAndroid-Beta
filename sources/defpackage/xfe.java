package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class xfe extends dse {
    private static final xfe zzb;
    private bte zzd = p0f.e;

    static {
        xfe xfeVar = new xfe();
        zzb = xfeVar;
        dse.k(xfe.class, xfeVar);
    }

    public static qfe n() {
        return (qfe) zzb.f();
    }

    public static void o(xfe xfeVar, ArrayList arrayList) {
        bte bteVar = xfeVar.zzd;
        if (!((cie) bteVar).a) {
            bteVar = bteVar.zzd(bteVar.size() << 1);
            xfeVar.zzd = bteVar;
        }
        Charset charset = ite.a;
        int size = arrayList.size();
        if (bteVar instanceof ArrayList) {
            ((ArrayList) bteVar).ensureCapacity(bteVar.size() + size);
        } else if (bteVar instanceof p0f) {
            p0f p0fVar = (p0f) bteVar;
            int i = p0fVar.c + size;
            int length = p0fVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    p0fVar.b = Arrays.copyOf(p0fVar.b, length);
                } else {
                    p0fVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = bteVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String p = nk4.p(bteVar.size() - size2, "Element at index ", " is null.");
                int size4 = bteVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        bteVar.remove(size4);
                    } else {
                        ild.c(p);
                        return;
                    }
                }
            } else {
                bteVar.add(obj);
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
                    return new fqe(zzb);
                }
                return new xfe();
            }
            return new v0f(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", jfe.class});
        }
        return (byte) 1;
    }
}
