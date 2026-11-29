package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class w87 extends i92 {
    public final a97 B0;

    public w87(a97 a97Var, Context context) {
        super(context, null, false, null);
        this.B0 = a97Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        a97 a97Var = this.B0;
        a97Var.X.i0(a97Var.c0.getAvatarImageView().getX(), a97Var.c0.getAvatarImageView().getY(), a97Var.c0.getAvatarImageView().getWidth(), a97Var.c0.getAvatarImageView().getHeight());
        if (a97Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, a97Var.X.r(), a97Var.X.s());
            a97Var.X.h(canvas, null);
            canvas.restore();
        }
        if (a97Var.Y) {
            int r = (int) (a97Var.X.r() - (brb.T0.getIntrinsicWidth() / 2));
            int s = (int) (a97Var.X.s() - (brb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = brb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, brb.T0.getIntrinsicHeight() + s);
            brb.T0.draw(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.K();
    }
}
