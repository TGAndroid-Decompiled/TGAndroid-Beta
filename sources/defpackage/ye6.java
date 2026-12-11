package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class ye6 extends LinearLayout {
    public e8b a;
    Path b;
    public final cf6 c;

    public ye6(cf6 cf6Var, Context context) {
        super(context);
        this.c = cf6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, am.M(13.0f), am.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            e8b e8bVar = this.a;
            if (e8bVar == null) {
                e8bVar = new e8b(1, 250);
                this.a = e8bVar;
            }
            e8bVar.f(0, 0, getWidth(), getHeight());
            e8b e8bVar2 = this.a;
            e8bVar2.h = 30.0f;
            e8bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
