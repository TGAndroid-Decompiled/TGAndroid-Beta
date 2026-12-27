package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class x25 extends LruCache {
    public final byte a;

    public x25(int i, byte b) {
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
                if (!bitmap.isRecycled() && !y25.i0.containsKey(str)) {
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
                return ((sa5) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                return ((Bitmap) obj2).getByteCount() / 1024;
            case 3:
                Long l3 = (Long) obj;
                lv8 lv8Var = (lv8) obj2;
                return Math.max(1, qv8.a(lv8Var.q) + qv8.a(lv8Var.o) + qv8.a(lv8Var.n) + qv8.a(lv8Var.m) + qv8.a(lv8Var.l) + qv8.a(lv8Var.k) + qv8.a(lv8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
