package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class wi7 extends View implements hrd {
    public final hp a;
    public final krd b;
    public final si7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public wi7(Context context, int i, String str, int i2, String str2, krd krdVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = krdVar;
        int i3 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i3, krdVar), 2, -1);
        msd M = qsd.M(i3);
        setBackground(d0);
        qsd.j(this, d0, null, M, krdVar);
        hp hpVar = new hp(true, true, true);
        this.a = hpVar;
        hpVar.n(0.35f, 300L, d93.h);
        hpVar.w(an.M(16.0f));
        hpVar.u(ord.u0(ord.y8, krdVar));
        hpVar.setCallback(this);
        hpVar.q(!qo6.a0);
        if (qo6.a0) {
            hpVar.b = 5;
        }
        TextPaint textPaint = hpVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + an.M(77.0f));
        this.n = max;
        hpVar.N = max;
        si7 si7Var = new si7((byte) 0);
        qj9 qj9Var = new qj9(i, an.M(24.0f), an.M(24.0f));
        si7Var.c = qj9Var;
        qj9Var.N(this);
        qj9Var.F(true);
        qj9Var.h = true;
        qj9Var.G(0);
        qj9 qj9Var2 = new qj9(i2, an.M(24.0f), an.M(24.0f));
        si7Var.d = qj9Var2;
        qj9Var2.N(this);
        qj9Var2.F(true);
        qj9Var2.h = true;
        qj9Var2.G(0);
        si7Var.e = qj9Var;
        this.c = si7Var;
        qsd.x(this, si7Var, ord.z8, krdVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        qj9 qj9Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !qo6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        hp hpVar = this.a;
        hpVar.t(str, z3, true);
        si7 si7Var = this.c;
        qj9 qj9Var2 = (qj9) si7Var.d;
        qj9 qj9Var3 = (qj9) si7Var.c;
        si7Var.b = z;
        if (z2) {
            if (z) {
                qj9Var = qj9Var3;
            } else {
                qj9Var = qj9Var2;
            }
            si7Var.e = qj9Var;
            qj9Var3.I(0);
            qj9Var2.I(0);
            ((qj9) si7Var.e).start();
        } else {
            if (z) {
                qj9Var2 = qj9Var3;
            }
            si7Var.e = qj9Var2;
            qj9Var2.I(qj9Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(hpVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.y8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = qo6.a0;
        hp hpVar = this.a;
        si7 si7Var = this.c;
        if (z) {
            si7Var.setBounds(getMeasuredWidth() - an.M(41.0f), g19.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - an.M(17.0f), (an.M(24.0f) + getMeasuredHeight()) / 2);
            hpVar.setBounds(0, 0, getMeasuredWidth() - an.M(59.0f), getMeasuredHeight());
        } else {
            si7Var.setBounds(an.M(17.0f), g19.E(24.0f, getMeasuredHeight(), 2), an.M(41.0f), (an.M(24.0f) + getMeasuredHeight()) / 2);
            hpVar.setBounds(an.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        hpVar.draw(canvas);
        si7Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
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
            hp hpVar = this.a;
            if (hpVar != null) {
                hpVar.u(ord.u0(ord.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
