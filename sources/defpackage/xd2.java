package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class xd2 extends View implements rle {
    public final c9f a;
    public final xia b;
    public int c;
    public int d;
    public id2 e;
    public float f;
    public int h;

    public xd2(Context context, ule uleVar) {
        super(context);
        this.b = new xia(uleVar);
        c9f c9fVar = new c9f();
        this.a = c9fVar;
        c9fVar.setCallback(this);
        c9fVar.n = fj6.M0(2131743242, null);
        c9fVar.o = fj6.M0(2131743243, null);
        c9fVar.p = fj6.M0(2131743241, null);
        c9fVar.j = new wa2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float f = this.f;
        xia xiaVar = this.b;
        xiaVar.c(getMeasuredWidth(), this.h, 0.0f, f);
        RectF rectF = nm.P;
        rectF.set(nm.M(18.0f), nm.M(6.0f), nm.M(18.0f) + this.c, nm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), xiaVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        c9f c9fVar = this.a;
        c9fVar.setBounds(nm.M(18.0f), nm.M(6.0f), nm.M(18.0f) + this.c, nm.M(6.0f) + this.d);
        c9fVar.draw(canvas);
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

    public void setDelegate(id2 id2Var) {
        this.e = id2Var;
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
