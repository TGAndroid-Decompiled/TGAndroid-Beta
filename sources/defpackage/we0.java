package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class we0 implements Runnable {
    public final byte a = 0;
    public final bf0 b;
    public final Runnable[] c;
    public final uv5 d;
    public final int e;
    public final d1e[] f;

    public we0(bf0 bf0Var, uv5 uv5Var, Runnable[] runnableArr, int i, d1e[] d1eVarArr) {
        this.b = bf0Var;
        this.d = uv5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = d1eVarArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bf0 bf0Var = this.b;
                uv5 uv5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                d1e[] d1eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = bf0Var.getOrientation();
                    int[] iArr = bf0Var.a;
                    int i2 = uv5Var.a;
                    int i3 = uv5Var.b;
                    Rect d = bf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    ul.e3(new hf(bf0Var, runnableArr, createBitmap, uv5Var, i, d1eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    ul.e3(new we0(bf0Var, runnableArr, uv5Var, i, d1eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public we0(bf0 bf0Var, Runnable[] runnableArr, uv5 uv5Var, int i, d1e[] d1eVarArr) {
        this.b = bf0Var;
        this.c = runnableArr;
        this.d = uv5Var;
        this.e = i;
        this.f = d1eVarArr;
    }
}
