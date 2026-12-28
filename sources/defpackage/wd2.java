package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class wd2 extends View implements tie {
    public final l5f a;
    public final dha b;
    public int c;
    public int d;
    public hd2 e;
    public float f;
    public int h;

    public wd2(Context context, wie wieVar) {
        super(context);
        this.b = new dha(wieVar);
        l5f l5fVar = new l5f();
        this.a = l5fVar;
        l5fVar.setCallback(this);
        l5fVar.n = ki6.M0(2131743276, null);
        l5fVar.o = ki6.M0(2131743277, null);
        l5fVar.p = ki6.M0(2131743275, null);
        l5fVar.j = new va2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float f = this.f;
        dha dhaVar = this.b;
        dhaVar.c(getMeasuredWidth(), this.h, 0.0f, f);
        RectF rectF = nm.P;
        rectF.set(nm.M(18.0f), nm.M(6.0f), nm.M(18.0f) + this.c, nm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), dhaVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        l5f l5fVar = this.a;
        l5fVar.setBounds(nm.M(18.0f), nm.M(6.0f), nm.M(18.0f) + this.c, nm.M(6.0f) + this.d);
        l5fVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - nm.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, nm.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(hd2 hd2Var) {
        this.e = hd2Var;
    }

    @Override
    public final void updateColors() {
        this.a.b();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.a) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
