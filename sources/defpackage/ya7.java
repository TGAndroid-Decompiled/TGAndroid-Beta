package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class ya7 extends t92 {
    public final cb7 B0;

    public ya7(cb7 cb7Var, Context context) {
        super(context, null, false, null);
        this.B0 = cb7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        cb7 cb7Var = this.B0;
        cb7Var.X.i0(cb7Var.c0.getAvatarImageView().getX(), cb7Var.c0.getAvatarImageView().getY(), cb7Var.c0.getAvatarImageView().getWidth(), cb7Var.c0.getAvatarImageView().getHeight());
        if (cb7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, cb7Var.X.r(), cb7Var.X.s());
            cb7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (cb7Var.Y) {
            int r = (int) (cb7Var.X.r() - (xtb.T0.getIntrinsicWidth() / 2));
            int s = (int) (cb7Var.X.s() - (xtb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = xtb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, xtb.T0.getIntrinsicHeight() + s);
            xtb.T0.draw(canvas);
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
