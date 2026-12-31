package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class x87 extends View implements tue {
    public final wo a;
    public final wue b;
    public final t87 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public x87(Context context, int i, String str, int i2, String str2, wue wueVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = wueVar;
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i3, wueVar), 2, -1);
        xve M = bwe.M(i3);
        setBackground(d0);
        bwe.j(this, d0, null, M, wueVar);
        wo woVar = new wo(true, true, true);
        this.a = woVar;
        woVar.n(0.35f, 300L, t43.h);
        woVar.w(pm.M(16.0f));
        woVar.u(ave.u0(ave.y8, wueVar));
        woVar.setCallback(this);
        woVar.q(!rf6.a0);
        if (rf6.a0) {
            woVar.b = 5;
        }
        TextPaint textPaint = woVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + pm.M(77.0f));
        this.n = max;
        woVar.N = max;
        t87 t87Var = new t87((byte) 0);
        a79 a79Var = new a79(i, pm.M(24.0f), pm.M(24.0f));
        t87Var.c = a79Var;
        a79Var.N(this);
        a79Var.F(true);
        a79Var.h = true;
        a79Var.G(0);
        a79 a79Var2 = new a79(i2, pm.M(24.0f), pm.M(24.0f));
        t87Var.d = a79Var2;
        a79Var2.N(this);
        a79Var2.F(true);
        a79Var2.h = true;
        a79Var2.G(0);
        t87Var.e = a79Var;
        this.c = t87Var;
        bwe.x(this, t87Var, ave.z8, wueVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        a79 a79Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !rf6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        wo woVar = this.a;
        woVar.t(str, z3, true);
        t87 t87Var = this.c;
        a79 a79Var2 = (a79) t87Var.d;
        a79 a79Var3 = (a79) t87Var.c;
        t87Var.b = z;
        if (z2) {
            if (z) {
                a79Var = a79Var3;
            } else {
                a79Var = a79Var2;
            }
            t87Var.e = a79Var;
            a79Var3.I(0);
            a79Var2.I(0);
            ((a79) t87Var.e).start();
        } else {
            if (z) {
                a79Var2 = a79Var3;
            }
            t87Var.e = a79Var2;
            a79Var2.I(a79Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(woVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.y8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = rf6.a0;
        wo woVar = this.a;
        t87 t87Var = this.c;
        if (z) {
            t87Var.setBounds(getMeasuredWidth() - pm.M(41.0f), qp8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - pm.M(17.0f), (pm.M(24.0f) + getMeasuredHeight()) / 2);
            woVar.setBounds(0, 0, getMeasuredWidth() - pm.M(59.0f), getMeasuredHeight());
        } else {
            t87Var.setBounds(pm.M(17.0f), qp8.E(24.0f, getMeasuredHeight(), 2), pm.M(41.0f), (pm.M(24.0f) + getMeasuredHeight()) / 2);
            woVar.setBounds(pm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        woVar.draw(canvas);
        t87Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min;
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        if (mode == 1073741824) {
            min = Math.max(View.MeasureSpec.getSize(i), i3);
        } else {
            min = Math.min(View.MeasureSpec.getSize(i), i3);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() == 0 && getAlpha() >= 0.5f) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            wo woVar = this.a;
            if (woVar != null) {
                woVar.u(ave.u0(ave.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
