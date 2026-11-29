package defpackage;

import android.graphics.Bitmap;
import java.io.IOException;
import java.util.ArrayDeque;
public final class zee implements lge, zcd {
    public Object a;

    public zee(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        int size = arrayDeque.size();
        long c = c();
        throw new IOException("data item not completed, stackSize: " + size + " scope: " + c);
    }

    public final void b(long j) {
        long c = c();
        if (c != j) {
            if (c != -1) {
                if (c == -2) {
                    c = -2;
                } else {
                    return;
                }
            }
            StringBuilder o = um8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(c);
            throw new IOException(o.toString());
        }
    }

    public final long c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void d(int i, Object obj, sof sofVar) {
        gmf gmfVar = (gmf) this.a;
        gmfVar.i(i, 3);
        sofVar.e((ilf) obj, gmfVar.a);
        gmfVar.i(i, 4);
    }

    public final void e(int i, Object obj, sof sofVar) {
        ilf ilfVar = (ilf) obj;
        gmf gmfVar = (gmf) this.a;
        gmfVar.j((i << 3) | 2);
        gmfVar.j(ilfVar.a(sofVar));
        sofVar.e(ilfVar, gmfVar.a);
    }

    @Override
    public final void g(Bitmap bitmap) {
        ((jof) this.a).e(3, bitmap);
    }

    @Override
    public final vie zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            lge lgeVar = ((lge[]) this.a)[i];
            if (lgeVar.zzc(cls)) {
                return lgeVar.zzb(cls);
            }
        }
        xjc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((lge[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
