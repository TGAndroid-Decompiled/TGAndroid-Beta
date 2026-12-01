package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class y22 extends View implements ssb {
    public final xqa a;
    public final Paint b;
    public float c;
    public qua d;
    public final vsb e;

    public y22(Context context, vsb vsbVar) {
        super(context);
        xqa xqaVar = new xqa(new x22((byte) 0), new x22((byte) 1));
        xqaVar.c = 100.0f;
        this.a = xqaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = vsbVar;
        paint.setColor(zsb.v0(zsb.Fi, vsbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.c > 0.0f) {
            Paint paint = this.b;
            float height = getHeight() - (paint.getStrokeWidth() / 2.0f);
            canvas.drawLine(0.0f, height, getWidth() * this.c, height, paint);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qua quaVar = new qua(this, this.a);
        rua ruaVar = new rua();
        ruaVar.b(400.0f);
        ruaVar.a(1.0f);
        quaVar.m = ruaVar;
        this.d = quaVar;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.d();
        this.d = null;
    }

    public void setLoadProgress(float f) {
        this.c = f;
        invalidate();
    }

    public void setLoadProgressAnimated(float f) {
        qua quaVar = this.d;
        if (quaVar == null) {
            setLoadProgress(f);
            return;
        }
        quaVar.m.i = f * 100.0f;
        quaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(zsb.v0(zsb.Fi, this.e));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
