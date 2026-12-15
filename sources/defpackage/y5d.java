package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class y5d {
    public static final Rect h = new Rect();
    public xn7 c;
    public kx8 d;
    public final i55 a = new i55();
    public final h55 b = new h55();
    public final v37 e = new v37(new nfc((byte) 15));
    public final v37 f = new v37(new nfc((byte) 16));
    public final v37 g = new v37(new nfc((byte) 17));

    public final int a(d55 d55Var) {
        if (d55Var instanceof i55) {
            return ((i55) d55Var).b;
        }
        if (d55Var instanceof h55) {
            return ((Integer) this.f.H(((h55) d55Var).f)).intValue();
        } else if (d55Var instanceof n55) {
            return a(((n55) d55Var).a);
        } else {
            return 0;
        }
    }

    public final int b(d55 d55Var) {
        if (d55Var instanceof i55) {
            return ((i55) d55Var).b;
        }
        if (d55Var instanceof h55) {
            return ((Integer) this.g.H(((h55) d55Var).f)).intValue();
        } else if (d55Var instanceof n55) {
            return b(((n55) d55Var).a);
        } else {
            return 0;
        }
    }

    public final d55 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        i55 i55Var = this.a;
        if (z) {
            i55Var.a(((ColorDrawable) drawable).getColor());
            return i55Var;
        }
        boolean z2 = drawable instanceof xn7;
        g55 g55Var = h55.x;
        h55 h55Var = this.b;
        if (z2) {
            xn7 xn7Var = (xn7) drawable;
            if (xn7Var.s < 0) {
                i55Var.a(-16777216);
                return i55Var;
            }
            h55Var.c(xn7Var.h);
            if (this.c != xn7Var) {
                this.c = xn7Var;
                int i = mwa.T;
                this.d = new kx8(xn7Var, (byte) 17);
            }
            g55 g55Var2 = this.d;
            if (g55Var2 != null) {
                g55Var = g55Var2;
            }
            h55Var.d = g55Var;
            return h55Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        v37 v37Var = this.e;
        if (z3) {
            h55Var.c((Bitmap) v37Var.H(((BitmapDrawable) drawable).getBitmap()));
            h55Var.d = g55Var;
            return h55Var;
        } else if (drawable instanceof ba2) {
            return c(((ba2) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = h55Var.w;
                if (bitmap != null && !bitmap.isRecycled() && h55Var.w.getWidth() == 120 && h55Var.w.getHeight() == 120) {
                    h55Var.w.eraseColor(0);
                } else {
                    h55Var.w = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(h55Var.w);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                h55Var.c(h55Var.w);
                h55Var.w = null;
                h55Var.c((Bitmap) v37Var.H(h55Var.f));
                h55Var.d = g55Var;
            }
            return h55Var;
        }
    }
}
