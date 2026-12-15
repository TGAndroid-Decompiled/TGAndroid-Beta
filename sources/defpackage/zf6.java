package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class zf6 extends LinearLayout {
    public x9b a;
    Path b;
    public final dg6 c;

    public zf6(dg6 dg6Var, Context context) {
        super(context);
        this.c = dg6Var;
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
            x9b x9bVar = this.a;
            if (x9bVar == null) {
                x9bVar = new x9b(1, 250);
                this.a = x9bVar;
            }
            x9bVar.f(0, 0, getWidth(), getHeight());
            x9b x9bVar2 = this.a;
            x9bVar2.h = 30.0f;
            x9bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
