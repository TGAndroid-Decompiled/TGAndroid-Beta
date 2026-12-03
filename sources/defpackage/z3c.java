package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public abstract class z3c extends View {
    public final a4c a;
    public pic b;
    public final rtb c;
    public int d;

    public z3c(int i, rtb rtbVar, Context context) {
        super(context);
        this.c = rtbVar;
        a4c a4cVar = new a4c(i, this, rtbVar, false);
        this.a = a4cVar;
        a4cVar.s = new cyb(this, (byte) 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        rtb rtbVar = this.c;
        if (rtbVar != null) {
            rtbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            wtb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(33.0f), 1073741824));
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.d(motionEvent, false) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void set(s87 s87Var) {
        a4c a4cVar = this.a;
        a4cVar.e(s87Var);
        if (isAttachedToWindow()) {
            a4cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(pic picVar) {
        this.b = picVar;
    }
}
