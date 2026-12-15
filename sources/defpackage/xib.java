package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class xib extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final yib e;

    public xib(yib yibVar, Activity activity) {
        super(activity);
        this.e = yibVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        yib yibVar = this.e;
        if (i <= -1) {
            frameLayout = yibVar.b;
        } else if (i >= 1) {
            frameLayout = yibVar.f;
        } else {
            frameLayout = yibVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - bm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yib yibVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(yibVar.r));
        int ceil = (int) Math.ceil(yibVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = yibVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        bm.Y1(floor, rectF, rectF2, rectF3);
        int p1 = cyb.p1(0.15f, hp2.f(yibVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
