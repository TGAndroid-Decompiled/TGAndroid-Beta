package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class xj7 extends cc2 {
    public final bk7 E0;

    public xj7(bk7 bk7Var, Context context) {
        super(context, null, false, null);
        this.E0 = bk7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        bk7 bk7Var = this.E0;
        bk7Var.a0.h0(bk7Var.f0.getAvatarImageView().getX(), bk7Var.f0.getAvatarImageView().getY(), bk7Var.f0.getAvatarImageView().getWidth(), bk7Var.f0.getAvatarImageView().getHeight());
        if (bk7Var.c0) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, bk7Var.a0.q(), bk7Var.a0.r());
            bk7Var.a0.g(canvas);
            canvas.restore();
        }
        if (bk7Var.b0) {
            int q = (int) (bk7Var.a0.q() - (d7c.R0.getIntrinsicWidth() / 2));
            int r = (int) (bk7Var.a0.r() - (d7c.R0.getIntrinsicHeight() / 2));
            Drawable drawable = d7c.R0;
            drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, d7c.R0.getIntrinsicHeight() + r);
            d7c.R0.draw(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0.a0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0.a0.J();
    }
}
