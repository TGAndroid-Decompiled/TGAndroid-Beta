package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
public class xp7 extends mz0 implements evb {
    public ahc O1;
    public final ViewGroup P1;
    public final Paint Q1;
    public float R1;

    public xp7(Context context, ViewGroup viewGroup, hvb hvbVar) {
        super(context, null, true, false, hvbVar);
        this.Q1 = new Paint();
        this.q1 = 0.1f;
        this.P1 = viewGroup;
        td9 td9Var = this.j1;
        int i = this.s0;
        td9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.O1.O(false);
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, true, new ix4(this, (byte) 22), this.H0);
        this.O1 = ahcVar;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public void J0(float f) {
        this.R1 = f;
        if (this.E != null) {
            this.E.setTranslationY(Math.max((this.b.getY() + f) + this.r0, this.E.getHeight() + (pl.M(56.0f) + pl.m)) - this.E.getBottom());
        }
    }

    @Override
    public final void T(Canvas canvas) {
        float width;
        float f;
        cy0 cy0Var = this.c;
        float height = cy0Var.getHeight();
        float max = Math.max(height - pl.n, this.b.getY() + this.R1 + this.r0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < cy0Var.getWidth()) {
            f = this.b.getX() + this.s0;
            width = (this.b.getX() + this.b.getWidth()) - this.s0;
        } else {
            width = cy0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.Q1);
    }

    public int T0() {
        return lvb.v0(lvb.a7, this.H0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.a7));
    }

    @Override
    public void show() {
        boolean z;
        if (getWindow() != null) {
            pl.T(getWindow());
        }
        super.show();
        int T0 = T0();
        t0(T0);
        if (pl.B(T0) > 0.721f) {
            z = true;
        } else {
            z = false;
        }
        pl.k3(this, z);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override
    public final void t0(int i) {
        super.t0(i);
        pl.q3(this, 0, false, null);
    }

    @Override
    public final void updateColors() {
        int T0 = T0();
        this.Q1.setColor(T0);
        o0(T0);
        G(T0);
        ViewGroup viewGroup = this.P1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
