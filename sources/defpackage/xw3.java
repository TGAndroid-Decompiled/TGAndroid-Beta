package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class xw3 extends rw3 {
    public final mw3 b;
    public final ww3 c;
    public final r65 d;
    public final tw3 e;
    public final bx3 f;
    public byte h;
    public float n;
    public boolean r;
    public final ix3 s;

    public xw3(ix3 ix3Var, Context context) {
        super(context);
        this.s = ix3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        mw3 mw3Var = new mw3(context);
        this.b = mw3Var;
        ww3 ww3Var = new ww3(this);
        this.c = ww3Var;
        mw3Var.setAdapter(ww3Var);
        r65 r65Var = new r65(this.h);
        this.d = r65Var;
        mw3Var.setLayoutManager(r65Var);
        mw3Var.setClipToPadding(true);
        mw3Var.setVerticalScrollBarEnabled(false);
        r65Var.O = new cr1(this, (byte) 4);
        mw3Var.setOnItemClickListener(new u(this, (byte) 23));
        mw3Var.setOnScrollListener(new cp2(this, (byte) 7));
        ic3 ic3Var = new ic3();
        ic3Var.c = (short) 220;
        ic3Var.e = (short) 220;
        ic3Var.f = (short) 160;
        ic3Var.g = (short) 160;
        ic3Var.i = t43.g;
        mw3Var.setItemAnimator(ic3Var);
        addView(mw3Var, que.c(-1.0f, -1));
        int i = ix3.C1;
        bx3 bx3Var = new bx3(context, ix3Var.J0);
        this.f = bx3Var;
        bx3Var.x = new t82(this, (byte) 23);
        addView(bx3Var, que.e(-1, -2, 48));
        tw3 tw3Var = new tw3(this, context, ix3Var.J0);
        this.e = tw3Var;
        addView(tw3Var, que.c(36.0f, -1));
    }

    @Override
    public final void a(int i) {
        boolean z;
        byte b;
        this.a = i;
        int i2 = 0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.b.g3 = z;
        if (i == 0) {
            b = 8;
        } else {
            b = 5;
        }
        this.h = b;
        this.d.x1(b);
        boolean z2 = this.r;
        ww3 ww3Var = this.c;
        if (!z2) {
            ww3Var.D(null);
        }
        ix3 ix3Var = this.s;
        int i3 = ix3Var.m1;
        bx3 bx3Var = this.f;
        if (i3 >= 0) {
            bx3Var.s = true;
            bx3Var.e.setText("");
            bx3Var.s = false;
            ax3 ax3Var = bx3Var.h;
            if (ax3Var != null) {
                ax3Var.K1(ix3Var.m1);
                bx3Var.h.I1();
                if (bx3Var.h.getSelectedCategory() != null) {
                    ww3Var.I = bx3Var.h.getSelectedCategory().a;
                    uw3 uw3Var = ww3Var.N;
                    gl.r(uw3Var);
                    gl.d3(uw3Var);
                }
            }
        } else if (!TextUtils.isEmpty(ix3Var.l1)) {
            bx3Var.e.setText(ix3Var.l1);
            ax3 ax3Var2 = bx3Var.h;
            if (ax3Var2 != null) {
                ax3Var2.L1(null);
                bx3Var.h.J1();
            }
            gl.r(ww3Var.N);
            gl.d3(ww3Var.N);
        } else {
            bx3Var.b();
        }
        bx3Var.a(i, ix3Var.t1);
        ot6 d0 = ot6.d0(ix3Var.a);
        if (i == 0) {
            i2 = 5;
        }
        d0.D(i2);
    }

    @Override
    public final float b() {
        View childAt;
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            mw3 mw3Var = this.b;
            if (i >= mw3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = mw3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return b00.d(102.0f, childAt.getBottom(), 0);
            }
            i++;
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(gl.M(16.0f) + max);
        this.f.setTranslationY(gl.M(52.0f) + max);
        mw3 mw3Var = this.b;
        mw3Var.h3 = max + mw3Var.getPaddingTop();
        mw3Var.i3 = mw3Var.getHeight() - mw3Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = ix3.C1;
        ix3 ix3Var = this.s;
        int i4 = ix3Var.u0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(gl.M(16.0f));
        this.f.setTranslationY(gl.M(52.0f));
        int M = gl.M(5.0f);
        int M2 = gl.M(102.0f);
        int M3 = gl.M(5.0f);
        int i5 = gl.n;
        if (ix3Var.s1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, gl.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
