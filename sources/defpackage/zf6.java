package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class zf6 extends LinearLayout {
    public r9b a;
    final Path b;
    public final Paint c;
    public long d;
    public final gn e;
    public final cg6 f;

    public zf6(cg6 cg6Var, Context context) {
        super(context);
        this.f = cg6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new gn(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        cg6 cg6Var = this.f;
        eg6 eg6Var = cg6Var.f;
        if (eg6Var != null) {
            int b = lm5.b(eg6Var.a, eg6Var.b(), 3);
            eg6 eg6Var2 = cg6Var.f;
            int b2 = lm5.b(eg6Var2.a, eg6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            eg6 eg6Var3 = cg6Var.f;
            int i = (j > eg6Var3.b ? 1 : (j == eg6Var3.b ? 0 : -1));
            gn gnVar = this.e;
            if (i != 0) {
                gnVar.e(true, eg6Var3.a());
            }
            float e = gnVar.e(false, cg6Var.f.a());
            this.d = cg6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        r9b r9bVar = this.a;
        if (r9bVar == null) {
            r9bVar = new r9b(1, 250);
            this.a = r9bVar;
        }
        r9bVar.f(0, 0, getWidth(), getHeight());
        r9b r9bVar2 = this.a;
        r9bVar2.h = 30.0f;
        r9bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
