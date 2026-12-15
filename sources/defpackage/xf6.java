package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class xf6 extends LinearLayout {
    public v9b a;
    Path b;
    public final bg6 c;

    public xf6(bg6 bg6Var, Context context) {
        super(context);
        this.c = bg6Var;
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
            v9b v9bVar = this.a;
            if (v9bVar == null) {
                v9bVar = new v9b(1, 250);
                this.a = v9bVar;
            }
            v9bVar.f(0, 0, getWidth(), getHeight());
            v9b v9bVar2 = this.a;
            v9bVar2.h = 30.0f;
            v9bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
