package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class zid {
    public static final Rect h = new Rect();
    public dv7 c;
    public eg9 d;
    public final hb5 a = new hb5();
    public final gb5 b = new gb5();
    public final bb7 e = new bb7(new w5c((byte) 29));
    public final bb7 f = new bb7(new yid((byte) 0));
    public final bb7 g = new bb7(new yid((byte) 1));

    public final int a(cb5 cb5Var) {
        if (cb5Var instanceof hb5) {
            return ((hb5) cb5Var).b;
        }
        if (cb5Var instanceof gb5) {
            return ((Integer) this.f.F(((gb5) cb5Var).f)).intValue();
        } else if (cb5Var instanceof mb5) {
            return a(((mb5) cb5Var).a);
        } else {
            return 0;
        }
    }

    public final int b(cb5 cb5Var) {
        if (cb5Var instanceof hb5) {
            return ((hb5) cb5Var).b;
        }
        if (cb5Var instanceof gb5) {
            return ((Integer) this.g.F(((gb5) cb5Var).f)).intValue();
        } else if (cb5Var instanceof mb5) {
            return b(((mb5) cb5Var).a);
        } else {
            return 0;
        }
    }

    public final cb5 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        hb5 hb5Var = this.a;
        if (z) {
            hb5Var.a(((ColorDrawable) drawable).getColor());
            return hb5Var;
        }
        boolean z2 = drawable instanceof dv7;
        fb5 fb5Var = gb5.s;
        gb5 gb5Var = this.b;
        if (z2) {
            dv7 dv7Var = (dv7) drawable;
            if (dv7Var.s < 0) {
                hb5Var.a(-16777216);
                return hb5Var;
            }
            gb5Var.b(dv7Var.h);
            if (this.c != dv7Var) {
                this.c = dv7Var;
                int i = i6b.W;
                this.d = new eg9(dv7Var, (byte) 15);
            }
            fb5 fb5Var2 = this.d;
            if (fb5Var2 != null) {
                fb5Var = fb5Var2;
            }
            gb5Var.d = fb5Var;
            return gb5Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        bb7 bb7Var = this.e;
        if (z3) {
            gb5Var.b((Bitmap) bb7Var.F(((BitmapDrawable) drawable).getBitmap()));
            gb5Var.d = fb5Var;
            return gb5Var;
        } else if (drawable instanceof fc2) {
            return c(((fc2) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = gb5Var.r;
                if (bitmap != null && !bitmap.isRecycled() && gb5Var.r.getWidth() == 120 && gb5Var.r.getHeight() == 120) {
                    gb5Var.r.eraseColor(0);
                } else {
                    gb5Var.r = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(gb5Var.r);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                gb5Var.b(gb5Var.r);
                gb5Var.r = null;
                gb5Var.b((Bitmap) bb7Var.F(gb5Var.f));
                gb5Var.d = fb5Var;
            }
            return gb5Var;
        }
    }
}
