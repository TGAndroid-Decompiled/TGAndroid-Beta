package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class wsb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final xsb e;

    public wsb(xsb xsbVar, Activity activity) {
        super(activity);
        this.e = xsbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        xsb xsbVar = this.e;
        if (i <= -1) {
            frameLayout = xsbVar.b;
        } else if (i >= 1) {
            frameLayout = xsbVar.f;
        } else {
            frameLayout = xsbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - cn.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        xsb xsbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(xsbVar.r));
        int ceil = (int) Math.ceil(xsbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = xsbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        cn.Z1(floor, rectF, rectF2, rectF3);
        int q1 = l8c.q1(0.15f, or2.f(xsbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
