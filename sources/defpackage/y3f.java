package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class y3f extends TextView {
    public boolean a;
    public final sn b;
    public xj2 c;

    public y3f(Activity activity) {
        super(activity);
        this.b = new sn(this, 0L, 350L, h63.h);
    }

    public final void a(boolean z, boolean z2) {
        this.a = z;
        boolean z3 = true;
        if (!z2) {
            this.b.g(z, true);
        }
        if (!isPressed() && !z) {
            z3 = false;
        }
        super.setPressed(z3);
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.b.e(this.a);
        if (e > 0.0f) {
            if (e < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - e) * 255.0f), 31);
                float f = 1.0f - (0.2f * e);
                canvas2.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
                canvas2.translate(0.0f, nm.M(-12.0f) * e);
                super.onDraw(canvas2);
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            if (this.c == null) {
                xj2 xj2Var = new xj2(nm.M(16.0f), nm.M(2.0f), getCurrentTextColor());
                this.c = xj2Var;
                xj2Var.setCallback(this);
            }
            this.c.b(getCurrentTextColor());
            float f2 = 1.0f - e;
            this.c.setBounds(getWidth() / 2, (getHeight() / 2) + ((int) (nm.M(12.0f) * f2)), getWidth() / 2, (getHeight() / 2) + ((int) (f2 * nm.M(12.0f))));
            this.c.setAlpha((int) (e * 255.0f));
            this.c.draw(canvas2);
            invalidate();
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void setPressed(boolean z) {
        boolean z2;
        if (!z && !this.a) {
            z2 = false;
        } else {
            z2 = true;
        }
        super.setPressed(z2);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
