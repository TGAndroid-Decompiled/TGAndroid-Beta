package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class vx4 extends LruCache {
    public final byte a;

    public vx4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                Bitmap bitmap2 = (Bitmap) obj3;
                if (!bitmap.isRecycled() && !wx4.f0.containsKey(str)) {
                    bitmap.recycle();
                    return;
                }
                return;
            default:
                super.entryRemoved(z, obj, obj2, obj3);
                return;
        }
    }

    @Override
    public final int sizeOf(Object obj, Object obj2) {
        switch (this.a) {
            case 1:
                Long l = (Long) obj;
                return ((z45) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                kn8 kn8Var = (kn8) obj2;
                return Math.max(1, pn8.a(kn8Var.q) + pn8.a(kn8Var.o) + pn8.a(kn8Var.n) + pn8.a(kn8Var.m) + pn8.a(kn8Var.l) + pn8.a(kn8Var.k) + pn8.a(kn8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
