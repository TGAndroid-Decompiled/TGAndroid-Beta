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
public final class wt8 {
    public static wt8 j;
    public final vt8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public ut8 f;
    public ut8 g;
    public final ut8 h;
    public int i;

    public wt8() {
        vt8 vt8Var = new vt8(eyb.uk, eyb.vk, eyb.wk, eyb.xk, null);
        this.a = vt8Var;
        vt8 vt8Var2 = new vt8(eyb.Ok, eyb.Pk, -1, -1, null);
        this.b = vt8Var.f;
        this.e = a.b.getDrawable(2131232317).mutate();
        this.f = c(a.b.getDrawable(2131232372), vt8Var);
        this.h = c(a.b.getDrawable(2131232372), vt8Var2);
        this.g = c(a.b.getDrawable(2131232319), vt8Var);
        this.d = a.b.getDrawable(2131232317).mutate();
        vt8Var.a();
        b();
    }

    public static ut8 c(Drawable drawable, vt8 vt8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        vt8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        vt8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, vt8Var.f);
        vt8Var.f.setXfermode(null);
        int[] iArr = vt8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static wt8 d() {
        wt8 wt8Var = j;
        if (wt8Var == null) {
            wt8 wt8Var2 = new wt8();
            j = wt8Var2;
            return wt8Var2;
        }
        return wt8Var;
    }

    public final ut8 a(ut8 ut8Var) {
        vt8 vt8Var = this.a;
        int[] iArr = vt8Var.l;
        int i = iArr[0];
        int[] iArr2 = ut8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return ut8Var;
        }
        return c(ut8Var.b, vt8Var);
    }

    public final void b() {
        int i = eyb.t9;
        if (eyb.v0(null, i, false) != this.i) {
            this.i = eyb.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (mj7.s1(glc.t0).N3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(eyb.v0(null, eyb.xi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
