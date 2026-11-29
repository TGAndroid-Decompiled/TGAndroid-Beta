package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class vy7 extends nx7 {
    private Path o3;
    public final wdb p3;

    public vy7(wdb wdbVar, Context context) {
        super(context);
        this.p3 = wdbVar;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        wdb wdbVar = this.p3;
        barView = wdbVar.getBarView();
        RectF rectF = hm.P;
        rectF.set(hm.U1(wdbVar.t1, barView.getLeft() - getLeft(), 0), hm.U1(wdbVar.t1, barView.getTop() - getTop(), 0), hm.U1(wdbVar.t1, barView.getRight() - getLeft(), getWidth()), hm.U1(wdbVar.t1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, hm.L(32.0f), hm.L(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
