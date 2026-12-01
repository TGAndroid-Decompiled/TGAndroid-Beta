package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class xdb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final ydb e;

    public xdb(ydb ydbVar, Activity activity) {
        super(activity);
        this.e = ydbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        FrameLayout frameLayout;
        ydb ydbVar = this.e;
        if (i <= -1) {
            frameLayout = ydbVar.b;
        } else if (i >= 1) {
            frameLayout = ydbVar.f;
        } else {
            frameLayout = ydbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - gl.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ydb ydbVar = this.e;
        RectF rectF = this.a;
        a(rectF, (int) Math.floor(ydbVar.r));
        int ceil = (int) Math.ceil(ydbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = ydbVar.r;
        float floor = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        gl.W1(floor, rectF, rectF2, rectF3);
        int p1 = ctb.p1(0.15f, yn2.f(ydbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
