package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class yd2 extends View implements kvb {
    public final bic a;
    public final nvb b;
    public int c;
    public int d;
    public kd2 e;
    public float f;
    public int h;

    public yd2(Context context, nvb nvbVar) {
        super(context);
        this.b = nvbVar;
        bic bicVar = new bic();
        this.a = bicVar;
        bicVar.setCallback(this);
        bicVar.n = fg6.M0(2131743424, null);
        bicVar.o = fg6.M0(2131743425, null);
        bicVar.p = fg6.M0(2131743423, null);
        bicVar.j = new hp1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        Paint paint;
        boolean d1;
        nvb nvbVar = this.b;
        if (nvbVar != null) {
            nvbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            svb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = ul.M(18.0f);
        float M2 = ul.M(6.0f);
        float M3 = ul.M(18.0f) + this.c;
        float M4 = ul.M(6.0f) + this.d;
        float M5 = ul.M(18.0f);
        float M6 = ul.M(18.0f);
        if (nvbVar != null) {
            paint = nvbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = svb.U0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, paint);
        if (nvbVar != null) {
            d1 = nvbVar.h();
        } else {
            d1 = svb.d1();
        }
        if (d1) {
            canvas.drawRoundRect(ul.M(18.0f), ul.M(6.0f), ul.M(18.0f) + this.c, ul.M(6.0f) + this.d, ul.M(18.0f), ul.M(18.0f), svb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        bic bicVar = this.a;
        bicVar.setBounds(ul.M(18.0f), ul.M(6.0f), ul.M(18.0f) + this.c, ul.M(6.0f) + this.d);
        bicVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - ul.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, ul.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(kd2 kd2Var) {
        this.e = kd2Var;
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
