package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class zx8 extends View {
    public final Drawable a;
    public final fp0 b;
    public final byte c;
    public ay8 d;

    public zx8(Context context, int i) {
        super(context);
        this.b = new fp0(380L, this, m93.h);
        this.c = i;
        Drawable e = y50.e(context, 2131232520);
        this.a = e;
        n9c.x(this, e, l8c.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(ay8 ay8Var, boolean z) {
        boolean z2;
        ay8 ay8Var2;
        ay8 ay8Var3;
        if (ay8Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.a(z2, z);
        if (isAttachedToWindow() && (ay8Var3 = this.d) != null) {
            ay8Var3.b();
        }
        this.d = ay8Var;
        if (isAttachedToWindow() && (ay8Var2 = this.d) != null) {
            ay8Var2.a(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay8 ay8Var = this.d;
        if (ay8Var != null) {
            ay8Var.a(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay8 ay8Var = this.d;
        if (ay8Var != null) {
            ay8Var.b();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = this.b.e;
        if (f < 1.0f) {
            canvas.save();
            float f2 = 1.0f - f;
            canvas.scale(f2, f2, width, height);
            this.a.draw(canvas);
            canvas.restore();
        }
        if (f > 0.0f) {
            float f3 = this.c;
            int M = cn.M(f3);
            canvas.save();
            canvas.translate((getWidth() - M) / 2, (getHeight() - M) / 2);
            canvas.scale(f, f, cn.M(f3) / 2.0f, cn.M(f3) / 2.0f);
            ay8 ay8Var = this.d;
            if (ay8Var != null) {
                ay8Var.c(canvas, cn.M(f3), cn.M(f3));
            }
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = cn.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
