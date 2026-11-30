package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class wxc {
    public static final Rect f = new Rect();
    public final l05 a = new l05();
    public final k05 b = new k05();
    public final vy6 c = new vy6(new wtb((byte) 25));
    public final vy6 d = new vy6(new wtb((byte) 26));
    public final vy6 e = new vy6(new wtb((byte) 27));

    public final int a(j05 j05Var) {
        if (j05Var instanceof l05) {
            return ((l05) j05Var).b;
        }
        if (j05Var instanceof k05) {
            return ((Integer) this.d.H(((k05) j05Var).d)).intValue();
        } else if (j05Var instanceof p05) {
            return a(((p05) j05Var).a);
        } else {
            return 0;
        }
    }

    public final int b(j05 j05Var) {
        if (j05Var instanceof l05) {
            return ((l05) j05Var).b;
        }
        if (j05Var instanceof k05) {
            return ((Integer) this.e.H(((k05) j05Var).d)).intValue();
        } else if (j05Var instanceof p05) {
            return b(((p05) j05Var).a);
        } else {
            return 0;
        }
    }

    public final j05 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        l05 l05Var = this.a;
        if (z) {
            l05Var.a(((ColorDrawable) drawable).getColor());
            return l05Var;
        }
        boolean z2 = drawable instanceof pi7;
        k05 k05Var = this.b;
        if (z2) {
            pi7 pi7Var = (pi7) drawable;
            if (pi7Var.q < 0) {
                l05Var.a(-16777216);
                return l05Var;
            }
            k05Var.a(pi7Var.k);
            return k05Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        vy6 vy6Var = this.c;
        if (z3) {
            k05Var.a((Bitmap) vy6Var.H(((BitmapDrawable) drawable).getBitmap()));
            return k05Var;
        } else if (drawable instanceof m82) {
            return c(((m82) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = k05Var.f;
                if (bitmap != null && !bitmap.isRecycled() && k05Var.f.getWidth() == 120 && k05Var.f.getHeight() == 120) {
                    k05Var.f.eraseColor(0);
                } else {
                    k05Var.f = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(k05Var.f);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = f;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                k05Var.a(k05Var.f);
                k05Var.f = null;
                k05Var.a((Bitmap) vy6Var.H(k05Var.d));
            }
            return k05Var;
        }
    }
}
