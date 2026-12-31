package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
public final class z6f extends FrameLayout {
    public final wf0 a;
    public final Paint b;
    public final RectF c;
    public final un d;
    public y6f e;
    public String f;
    public en h;
    public int n;
    public boolean r;
    public final b7f s;

    public z6f(b7f b7fVar, Context context) {
        super(context);
        this.s = b7fVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new un(this, 0L, 260L, t43.h);
        setWillNotDraw(false);
        u8i.a(this);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        addView(wf0Var, g2i.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z6f.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        b7f b7fVar = this.s;
        TextPaint textPaint = b7fVar.o0;
        wue wueVar = b7fVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.d.f(false, f);
        int u0 = ave.u0(ave.lk, wueVar);
        float width = getWidth() - pm.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(pm.M(3.0f), (getHeight() - pm.M(28.0f)) / 2.0f, width, (pm.M(28.0f) + height) / 2.0f);
        int f3 = en2.f(f2, ave.u0(ave.I5, wueVar), u0);
        Paint paint = this.b;
        paint.setColor(f3);
        canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), paint);
        int f4 = en2.f(f2, ave.u0(ave.A6, wueVar), ave.u0(ave.ok, wueVar));
        en enVar = this.h;
        if (enVar != null && this.n != f4) {
            this.n = f4;
            enVar.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f4);
            canvas.drawText(this.f, pm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = pm.M(44.0f);
        } else {
            M = pm.M(15.0f) + pm.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
