package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class xa7 extends t92 {
    public final bb7 B0;

    public xa7(bb7 bb7Var, Context context) {
        super(context, null, false, null);
        this.B0 = bb7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        bb7 bb7Var = this.B0;
        bb7Var.X.i0(bb7Var.c0.getAvatarImageView().getX(), bb7Var.c0.getAvatarImageView().getY(), bb7Var.c0.getAvatarImageView().getWidth(), bb7Var.c0.getAvatarImageView().getHeight());
        if (bb7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, bb7Var.X.r(), bb7Var.X.s());
            bb7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (bb7Var.Y) {
            int r = (int) (bb7Var.X.r() - (wtb.T0.getIntrinsicWidth() / 2));
            int s = (int) (bb7Var.X.s() - (wtb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = wtb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, wtb.T0.getIntrinsicHeight() + s);
            wtb.T0.draw(canvas);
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
