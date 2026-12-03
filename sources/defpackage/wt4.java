package defpackage;

import android.graphics.Bitmap;
public final class wt4 implements xu4 {
    public final byte a;
    public final Object b;

    public wt4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                au4 au4Var = (au4) obj2;
                n7c n7cVar = (n7c) obj;
                if (n7cVar == null) {
                    return null;
                }
                if ((au4Var.b & 2048) != 0 && jm2.e(n7cVar.g)) {
                    return null;
                }
                return n7cVar;
            case 1:
                bm7 bm7Var = (bm7) obj2;
                n7c n7cVar2 = (n7c) obj;
                if (n7cVar2 == null) {
                    return null;
                }
                if ((bm7Var.b & 1024) != 0 && jm2.e(n7cVar2.g)) {
                    return null;
                }
                return n7cVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                gs5 gs5Var = (gs5) ((em4) obj2).c;
                if (gs5Var.a(Math.max(height, width))) {
                    if (gs5Var.a(height)) {
                        height--;
                    }
                    if (gs5Var.a(width)) {
                        width--;
                    }
                    return vy.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
                }
                return bitmap;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((md) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return vy.r(bitmap2);
        }
    }
}
