package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.a;
public final class yt8 {
    public static yt8 j;
    public final xt8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public wt8 f;
    public wt8 g;
    public final wt8 h;
    public int i;

    public yt8() {
        xt8 xt8Var = new xt8(gyb.uk, gyb.vk, gyb.wk, gyb.xk, null);
        this.a = xt8Var;
        xt8 xt8Var2 = new xt8(gyb.Ok, gyb.Pk, -1, -1, null);
        this.b = xt8Var.f;
        this.e = a.b.getDrawable(2131232317).mutate();
        this.f = c(a.b.getDrawable(2131232372), xt8Var);
        this.h = c(a.b.getDrawable(2131232372), xt8Var2);
        this.g = c(a.b.getDrawable(2131232319), xt8Var);
        this.d = a.b.getDrawable(2131232317).mutate();
        xt8Var.a();
        b();
    }

    public static wt8 c(Drawable drawable, xt8 xt8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        xt8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        xt8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, xt8Var.f);
        xt8Var.f.setXfermode(null);
        int[] iArr = xt8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static yt8 d() {
        yt8 yt8Var = j;
        if (yt8Var == null) {
            yt8 yt8Var2 = new yt8();
            j = yt8Var2;
            return yt8Var2;
        }
        return yt8Var;
    }

    public final wt8 a(wt8 wt8Var) {
        xt8 xt8Var = this.a;
        int[] iArr = xt8Var.l;
        int i = iArr[0];
        int[] iArr2 = wt8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return wt8Var;
        }
        return c(wt8Var.b, xt8Var);
    }

    public final void b() {
        int i = gyb.t9;
        if (gyb.v0(null, i, false) != this.i) {
            this.i = gyb.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (oj7.s1(ilc.t0).N3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(gyb.v0(null, gyb.xi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
