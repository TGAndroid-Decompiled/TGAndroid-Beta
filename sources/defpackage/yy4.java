package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class yy4 extends LruCache {
    public final byte a;

    public yy4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !zy4.i0.containsKey(str)) {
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
                return ((r65) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                return ((Bitmap) obj2).getByteCount() / 1024;
            case 3:
                Long l3 = (Long) obj;
                to8 to8Var = (to8) obj2;
                return Math.max(1, yo8.a(to8Var.q) + yo8.a(to8Var.o) + yo8.a(to8Var.n) + yo8.a(to8Var.m) + yo8.a(to8Var.l) + yo8.a(to8Var.k) + yo8.a(to8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
