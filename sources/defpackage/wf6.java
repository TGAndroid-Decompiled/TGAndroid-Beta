package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class wf6 extends LinearLayout {
    public u9b a;
    Path b;
    public final ag6 c;

    public wf6(ag6 ag6Var, Context context) {
        super(context);
        this.c = ag6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            u9b u9bVar = this.a;
            if (u9bVar == null) {
                u9bVar = new u9b(1, 250);
                this.a = u9bVar;
            }
            u9bVar.f(0, 0, getWidth(), getHeight());
            u9b u9bVar2 = this.a;
            u9bVar2.h = 30.0f;
            u9bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
