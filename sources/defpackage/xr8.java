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
public final class xr8 {
    public static xr8 j;
    public final wr8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public vr8 f;
    public vr8 g;
    public final vr8 h;
    public int i;

    public xr8() {
        wr8 wr8Var = new wr8(svb.Ak, svb.Bk, svb.Ck, svb.Dk, null);
        this.a = wr8Var;
        wr8 wr8Var2 = new wr8(svb.Uk, svb.Vk, -1, -1, null);
        this.b = wr8Var.f;
        this.e = a.b.getDrawable(2131232315).mutate();
        this.f = c(a.b.getDrawable(2131232370), wr8Var);
        this.h = c(a.b.getDrawable(2131232370), wr8Var2);
        this.g = c(a.b.getDrawable(2131232317), wr8Var);
        this.d = a.b.getDrawable(2131232315).mutate();
        wr8Var.a();
        b();
    }

    public static vr8 c(Drawable drawable, wr8 wr8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        wr8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        wr8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, wr8Var.f);
        wr8Var.f.setXfermode(null);
        int[] iArr = wr8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static xr8 d() {
        xr8 xr8Var = j;
        if (xr8Var == null) {
            xr8 xr8Var2 = new xr8();
            j = xr8Var2;
            return xr8Var2;
        }
        return xr8Var;
    }

    public final vr8 a(vr8 vr8Var) {
        wr8 wr8Var = this.a;
        int[] iArr = wr8Var.l;
        int i = iArr[0];
        int[] iArr2 = vr8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return vr8Var;
        }
        return c(vr8Var.b, wr8Var);
    }

    public final void b() {
        int i = svb.z9;
        if (svb.x0(null, i, false) != this.i) {
            this.i = svb.x0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (qh7.s1(uic.t0).N3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(svb.x0(null, svb.Di, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
