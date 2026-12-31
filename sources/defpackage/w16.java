package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class w16 extends i18 {
    private Path r3;
    public final oh8 s3;

    public w16(oh8 oh8Var, Context context) {
        super(context);
        this.s3 = oh8Var;
        this.r3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        oh8 oh8Var = this.s3;
        barView = oh8Var.getBarView();
        RectF rectF = pm.P;
        rectF.set(pm.Y1(oh8Var.s1, barView.getLeft() - getLeft(), 0), pm.Y1(oh8Var.s1, barView.getTop() - getTop(), 0), pm.Y1(oh8Var.s1, barView.getRight() - getLeft(), getWidth()), pm.Y1(oh8Var.s1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, pm.M(32.0f), pm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
