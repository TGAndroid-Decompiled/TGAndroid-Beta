package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class z15 extends LruCache {
    public final byte a;

    public z15(int i, byte b) {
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
                if (!bitmap.isRecycled() && !a25.i0.containsKey(str)) {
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
                return ((p95) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                return ((Bitmap) obj2).getByteCount() / 1024;
            case 3:
                Long l3 = (Long) obj;
                du8 du8Var = (du8) obj2;
                return Math.max(1, iu8.a(du8Var.q) + iu8.a(du8Var.o) + iu8.a(du8Var.n) + iu8.a(du8Var.m) + iu8.a(du8Var.l) + iu8.a(du8Var.k) + iu8.a(du8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
