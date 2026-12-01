package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class y22 extends View implements vsb {
    public final ara a;
    public final Paint b;
    public float c;
    public tua d;
    public final ysb e;

    public y22(Context context, ysb ysbVar) {
        super(context);
        ara araVar = new ara(new x22((byte) 0), new x22((byte) 1));
        araVar.c = 100.0f;
        this.a = araVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = ysbVar;
        paint.setColor(ctb.v0(ctb.Fi, ysbVar));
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
        tua tuaVar = new tua(this, this.a);
        uua uuaVar = new uua();
        uuaVar.b(400.0f);
        uuaVar.a(1.0f);
        tuaVar.m = uuaVar;
        this.d = tuaVar;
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
        tua tuaVar = this.d;
        if (tuaVar == null) {
            setLoadProgress(f);
            return;
        }
        tuaVar.m.i = f * 100.0f;
        tuaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(ctb.v0(ctb.Fi, this.e));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
