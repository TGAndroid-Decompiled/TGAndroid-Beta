package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
public final class zd6 extends LinearLayout {
    public n7b a;
    final Path b;
    public final Paint c;
    public long d;
    public final zm e;
    public final ce6 f;

    public zd6(ce6 ce6Var, Context context) {
        super(context);
        this.f = ce6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new zm(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, ul.M(13.0f), ul.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        ce6 ce6Var = this.f;
        ee6 ee6Var = ce6Var.f;
        if (ee6Var != null) {
            int b = nk5.b(ee6Var.a, ee6Var.b(), 3);
            ee6 ee6Var2 = ce6Var.f;
            int b2 = nk5.b(ee6Var2.a, ee6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            ee6 ee6Var3 = ce6Var.f;
            int i = (j > ee6Var3.b ? 1 : (j == ee6Var3.b ? 0 : -1));
            zm zmVar = this.e;
            if (i != 0) {
                zmVar.e(true, ee6Var3.a());
            }
            float e = zmVar.e(false, ce6Var.f.a());
            this.d = ce6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(127);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        n7b n7bVar = this.a;
        if (n7bVar == null) {
            n7bVar = new n7b(1, 250);
            this.a = n7bVar;
        }
        n7bVar.f(0, 0, getWidth(), getHeight());
        n7b n7bVar2 = this.a;
        n7bVar2.h = 30.0f;
        n7bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
