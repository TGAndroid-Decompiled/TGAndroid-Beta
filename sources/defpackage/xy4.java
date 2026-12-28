package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class xy4 extends LruCache {
    public final byte a;

    public xy4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !yy4.i0.containsKey(str)) {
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
                return ((q65) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                bn8 bn8Var = (bn8) obj2;
                return Math.max(1, gn8.a(bn8Var.q) + gn8.a(bn8Var.o) + gn8.a(bn8Var.n) + gn8.a(bn8Var.m) + gn8.a(bn8Var.l) + gn8.a(bn8Var.k) + gn8.a(bn8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
