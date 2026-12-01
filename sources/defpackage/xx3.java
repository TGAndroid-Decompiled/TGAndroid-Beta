package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class xx3 extends sx3 {
    public final nx3 b;
    public final wx3 c;
    public final r85 d;
    public final ux3 e;
    public final by3 f;
    public byte h;
    public float n;
    public boolean r;
    public final iy3 s;

    public xx3(iy3 iy3Var, Context context) {
        super(context);
        this.s = iy3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        nx3 nx3Var = new nx3(context);
        this.b = nx3Var;
        wx3 wx3Var = new wx3(this);
        this.c = wx3Var;
        nx3Var.setAdapter(wx3Var);
        r85 r85Var = new r85(this.h);
        this.d = r85Var;
        nx3Var.setLayoutManager(r85Var);
        nx3Var.setClipToPadding(true);
        nx3Var.setVerticalScrollBarEnabled(false);
        r85Var.O = new nr1(this, (byte) 4);
        nx3Var.setOnItemClickListener(new u(this, (byte) 23));
        nx3Var.setOnScrollListener(new tp2(this, (byte) 8));
        fd3 fd3Var = new fd3();
        fd3Var.c = (short) 220;
        fd3Var.e = (short) 220;
        fd3Var.f = (short) 160;
        fd3Var.g = (short) 160;
        fd3Var.i = q53.g;
        nx3Var.setItemAnimator(fd3Var);
        addView(nx3Var, vxe.c(-1.0f, -1));
        int i = iy3.y1;
        by3 by3Var = new by3(context, iy3Var.H0);
        this.f = by3Var;
        by3Var.x = new o92(this, (byte) 23);
        addView(by3Var, vxe.e(-1, -2, 48));
        ux3 ux3Var = new ux3(this, context, iy3Var.H0);
        this.e = ux3Var;
        addView(ux3Var, vxe.c(36.0f, -1));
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
        wx3 wx3Var = this.c;
        if (!z2) {
            wx3Var.D(null);
        }
        iy3 iy3Var = this.s;
        int i3 = iy3Var.i1;
        by3 by3Var = this.f;
        if (i3 >= 0) {
            by3Var.s = true;
            by3Var.e.setText("");
            by3Var.s = false;
            ay3 ay3Var = by3Var.h;
            if (ay3Var != null) {
                ay3Var.N1(iy3Var.i1);
                by3Var.h.L1();
                if (by3Var.h.getSelectedCategory() != null) {
                    wx3Var.I = by3Var.h.getSelectedCategory().a;
                    zw3 zw3Var = wx3Var.N;
                    gl.r(zw3Var);
                    gl.d3(zw3Var);
                }
            }
        } else if (!TextUtils.isEmpty(iy3Var.h1)) {
            by3Var.e.setText(iy3Var.h1);
            ay3 ay3Var2 = by3Var.h;
            if (ay3Var2 != null) {
                ay3Var2.O1(null);
                by3Var.h.M1();
            }
            gl.r(wx3Var.N);
            gl.d3(wx3Var.N);
        } else {
            by3Var.b();
        }
        by3Var.a(i, iy3Var.p1);
        nv6 d0 = nv6.d0(iy3Var.a);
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
            nx3 nx3Var = this.b;
            if (i >= nx3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = nx3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return m00.d(102.0f, childAt.getBottom(), 0);
            }
            i++;
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(gl.M(16.0f) + max);
        this.f.setTranslationY(gl.M(52.0f) + max);
        nx3 nx3Var = this.b;
        nx3Var.h3 = max + nx3Var.getPaddingTop();
        nx3Var.i3 = nx3Var.getHeight() - nx3Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = iy3.y1;
        iy3 iy3Var = this.s;
        int i4 = iy3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(gl.M(16.0f));
        this.f.setTranslationY(gl.M(52.0f));
        int M = gl.M(5.0f);
        int M2 = gl.M(102.0f);
        int M3 = gl.M(5.0f);
        int i5 = gl.n;
        if (iy3Var.o1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, gl.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
