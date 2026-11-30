package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class z1c extends View {
    public final a2c a;
    public ngc b;
    public final trb c;
    public int d;

    public z1c(int i, trb trbVar, Context context) {
        super(context);
        this.c = trbVar;
        a2c a2cVar = new a2c(i, this, trbVar, false);
        this.a = a2cVar;
        a2cVar.s = new y1c(this, (byte) 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        trb trbVar = this.c;
        if (trbVar != null) {
            trbVar.b(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            xrb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
        }
        this.a.c(canvas, getWidth(), 0.0f, 0.0f, 0.75f, 1.0f, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(33.0f), 1073741824));
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.d(motionEvent, false) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void set(a77 a77Var) {
        a2c a2cVar = this.a;
        a2cVar.e(a77Var);
        if (isAttachedToWindow()) {
            a2cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(ngc ngcVar) {
        this.b = ngcVar;
    }
}
