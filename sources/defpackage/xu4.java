package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class xu4 extends LruCache {
    public final byte a;

    public xu4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !yu4.f0.containsKey(str)) {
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
                return ((b15) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                bh8 bh8Var = (bh8) obj2;
                return Math.max(1, gh8.a(bh8Var.q) + gh8.a(bh8Var.o) + gh8.a(bh8Var.n) + gh8.a(bh8Var.m) + gh8.a(bh8Var.l) + gh8.a(bh8Var.k) + gh8.a(bh8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
