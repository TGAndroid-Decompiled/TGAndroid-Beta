package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class zw8 extends View {
    public final Drawable a;
    public final ep0 b;
    public final byte c;
    public ax8 d;

    public zw8(Context context, int i) {
        super(context);
        this.b = new ep0(380L, this, k93.h);
        this.c = i;
        Drawable e = y50.e(context, 2131232520);
        this.a = e;
        f8c.x(this, e, d7c.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(ax8 ax8Var, boolean z) {
        boolean z2;
        ax8 ax8Var2;
        ax8 ax8Var3;
        if (ax8Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.a(z2, z);
        if (isAttachedToWindow() && (ax8Var3 = this.d) != null) {
            ax8Var3.b();
        }
        this.d = ax8Var;
        if (isAttachedToWindow() && (ax8Var2 = this.d) != null) {
            ax8Var2.a(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax8 ax8Var = this.d;
        if (ax8Var != null) {
            ax8Var.a(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax8 ax8Var = this.d;
        if (ax8Var != null) {
            ax8Var.b();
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
            ax8 ax8Var = this.d;
            if (ax8Var != null) {
                ax8Var.c(canvas, cn.M(f3), cn.M(f3));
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
