package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
public class wo7 extends zy0 implements vsb {
    public oec O1;
    public final ViewGroup P1;
    public final Paint Q1;
    public float R1;

    public wo7(Context context, ViewGroup viewGroup, ysb ysbVar) {
        super(context, null, true, false, ysbVar);
        this.Q1 = new Paint();
        this.q1 = 0.1f;
        this.P1 = viewGroup;
        tb9 tb9Var = this.j1;
        int i = this.s0;
        tb9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.O1.O(false);
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(tb9Var, getContext(), this.a, 0, true, new fw4(this, (byte) 22), this.H0);
        this.O1 = oecVar;
        return oecVar;
    }

    @Override
    public void J0(float f) {
        this.R1 = f;
        if (this.E != null) {
            this.E.setTranslationY(Math.max((this.b.getY() + f) + this.r0, this.E.getHeight() + (gl.M(56.0f) + gl.m)) - this.E.getBottom());
        }
    }

    @Override
    public final void T(Canvas canvas) {
        float width;
        float f;
        px0 px0Var = this.c;
        float height = px0Var.getHeight();
        float max = Math.max(height - gl.n, this.b.getY() + this.R1 + this.r0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < px0Var.getWidth()) {
            f = this.b.getX() + this.s0;
            width = (this.b.getX() + this.b.getWidth()) - this.s0;
        } else {
            width = px0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.Q1);
    }

    public int T0() {
        return ctb.v0(ctb.a7, this.H0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.a7));
    }

    @Override
    public void show() {
        boolean z;
        if (getWindow() != null) {
            gl.T(getWindow());
        }
        super.show();
        int T0 = T0();
        t0(T0);
        if (gl.B(T0) > 0.721f) {
            z = true;
        } else {
            z = false;
        }
        gl.j3(this, z);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override
    public final void t0(int i) {
        super.t0(i);
        gl.p3(this, 0, false, null);
    }

    @Override
    public final void updateColors() {
        int T0 = T0();
        this.Q1.setColor(T0);
        o0(T0);
        H(T0);
        ViewGroup viewGroup = this.P1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
