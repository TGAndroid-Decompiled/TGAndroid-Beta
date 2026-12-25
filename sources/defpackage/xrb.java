package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class xrb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final yrb e;

    public xrb(yrb yrbVar, Activity activity) {
        super(activity);
        this.e = yrbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        yrb yrbVar = this.e;
        if (i <= -1) {
            frameLayout = yrbVar.b;
        } else if (i >= 1) {
            frameLayout = yrbVar.f;
        } else {
            frameLayout = yrbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - cn.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yrb yrbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(yrbVar.r));
        int ceil = (int) Math.ceil(yrbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = yrbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        cn.Z1(floor, rectF, rectF2, rectF3);
        int q1 = d7c.q1(0.15f, mr2.f(yrbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
