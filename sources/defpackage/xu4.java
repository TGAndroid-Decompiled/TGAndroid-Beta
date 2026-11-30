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
                return ((a15) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                ai8 ai8Var = (ai8) obj2;
                return Math.max(1, fi8.a(ai8Var.q) + fi8.a(ai8Var.o) + fi8.a(ai8Var.n) + fi8.a(ai8Var.m) + fi8.a(ai8Var.l) + fi8.a(ai8Var.k) + fi8.a(ai8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
