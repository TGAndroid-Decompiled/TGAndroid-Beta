package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class yx4 extends LruCache {
    public final byte a;

    public yx4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !zx4.f0.containsKey(str)) {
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
                return ((c55) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                nn8 nn8Var = (nn8) obj2;
                return Math.max(1, sn8.a(nn8Var.q) + sn8.a(nn8Var.o) + sn8.a(nn8Var.n) + sn8.a(nn8Var.m) + sn8.a(nn8Var.l) + sn8.a(nn8Var.k) + sn8.a(nn8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
