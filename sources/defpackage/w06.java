package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class w06 extends jy7 {
    private Path o3;
    public final pf8 p3;

    public w06(pf8 pf8Var, Context context) {
        super(context);
        this.p3 = pf8Var;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        pf8 pf8Var = this.p3;
        barView = pf8Var.getBarView();
        RectF rectF = hl.P;
        rectF.set(hl.V1(pf8Var.D1, barView.getLeft() - getLeft(), 0), hl.V1(pf8Var.D1, barView.getTop() - getTop(), 0), hl.V1(pf8Var.D1, barView.getRight() - getLeft(), getWidth()), hl.V1(pf8Var.D1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, hl.M(32.0f), hl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
