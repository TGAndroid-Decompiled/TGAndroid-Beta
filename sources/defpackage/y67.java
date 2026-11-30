package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class y67 extends View implements hqb {
    public final gn a;
    public final kqb b;
    public final u67 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public y67(Context context, int i, String str, int i2, String str2, kqb kqbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = kqbVar;
        int i3 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar), 2, -1);
        jrb M = nrb.M(i3);
        setBackground(f0);
        nrb.j(this, f0, null, M, kqbVar);
        gn gnVar = new gn(true, true, true);
        this.a = gnVar;
        gnVar.n(0.35f, 300L, t43.h);
        gnVar.w(gl.M(16.0f));
        gnVar.u(pqb.v0(pqb.E8, kqbVar));
        gnVar.setCallback(this);
        gnVar.q(!sc6.a0);
        if (sc6.a0) {
            gnVar.b = 5;
        }
        TextPaint textPaint = gnVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + gl.M(77.0f));
        this.n = max;
        gnVar.N = max;
        u67 u67Var = new u67((byte) 0);
        j49 j49Var = new j49(i, gl.M(24.0f), gl.M(24.0f));
        u67Var.c = j49Var;
        j49Var.M(this);
        j49Var.E(true);
        j49Var.h = true;
        j49Var.F(0);
        j49 j49Var2 = new j49(i2, gl.M(24.0f), gl.M(24.0f));
        u67Var.d = j49Var2;
        j49Var2.M(this);
        j49Var2.E(true);
        j49Var2.h = true;
        j49Var2.F(0);
        u67Var.e = j49Var;
        this.c = u67Var;
        nrb.x(this, u67Var, pqb.F8, kqbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        j49 j49Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !sc6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        gn gnVar = this.a;
        gnVar.t(str, z3, true);
        u67 u67Var = this.c;
        j49 j49Var2 = (j49) u67Var.d;
        j49 j49Var3 = (j49) u67Var.c;
        u67Var.b = z;
        if (z2) {
            if (z) {
                j49Var = j49Var3;
            } else {
                j49Var = j49Var2;
            }
            u67Var.e = j49Var;
            j49Var3.H(0);
            j49Var2.H(0);
            ((j49) u67Var.e).start();
        } else {
            if (z) {
                j49Var2 = j49Var3;
            }
            u67Var.e = j49Var2;
            j49Var2.H(j49Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(gnVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.E8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = sc6.a0;
        gn gnVar = this.a;
        u67 u67Var = this.c;
        if (z) {
            u67Var.setBounds(getMeasuredWidth() - gl.M(41.0f), km8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - gl.M(17.0f), (gl.M(24.0f) + getMeasuredHeight()) / 2);
            gnVar.setBounds(0, 0, getMeasuredWidth() - gl.M(59.0f), getMeasuredHeight());
        } else {
            u67Var.setBounds(gl.M(17.0f), km8.D(24.0f, getMeasuredHeight(), 2), gl.M(41.0f), (gl.M(24.0f) + getMeasuredHeight()) / 2);
            gnVar.setBounds(gl.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        gnVar.draw(canvas);
        u67Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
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
            gn gnVar = this.a;
            if (gnVar != null) {
                gnVar.u(pqb.v0(pqb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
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
