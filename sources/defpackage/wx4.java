package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class wx4 extends LruCache {
    public final byte a;

    public wx4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !xx4.f0.containsKey(str)) {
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
                return ((a55) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                ln8 ln8Var = (ln8) obj2;
                return Math.max(1, qn8.a(ln8Var.q) + qn8.a(ln8Var.o) + qn8.a(ln8Var.n) + qn8.a(ln8Var.m) + qn8.a(ln8Var.l) + qn8.a(ln8Var.k) + qn8.a(ln8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
