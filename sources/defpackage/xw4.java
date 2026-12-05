package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class xw4 extends LruCache {
    public final byte a;

    public xw4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !yw4.f0.containsKey(str)) {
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
                return ((b35) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                dl8 dl8Var = (dl8) obj2;
                return Math.max(1, il8.a(dl8Var.q) + il8.a(dl8Var.o) + il8.a(dl8Var.n) + il8.a(dl8Var.m) + il8.a(dl8Var.l) + il8.a(dl8Var.k) + il8.a(dl8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
