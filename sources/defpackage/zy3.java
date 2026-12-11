package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class zy3 extends uy3 {
    public final py3 b;
    public final yy3 c;
    public final gb5 d;
    public final wy3 e;
    public final dz3 f;
    public byte h;
    public float n;
    public boolean r;
    public final kz3 s;

    public zy3(kz3 kz3Var, Context context) {
        super(context);
        this.s = kz3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        py3 py3Var = new py3(context);
        this.b = py3Var;
        yy3 yy3Var = new yy3(this);
        this.c = yy3Var;
        py3Var.setAdapter(yy3Var);
        gb5 gb5Var = new gb5(this.h);
        this.d = gb5Var;
        py3Var.setLayoutManager(gb5Var);
        py3Var.setClipToPadding(true);
        py3Var.setVerticalScrollBarEnabled(false);
        gb5Var.O = new js1(this, (byte) 4);
        py3Var.setOnItemClickListener(new u(this, (byte) 23));
        py3Var.setOnScrollListener(new pq2(this, (byte) 8));
        he3 he3Var = new he3();
        he3Var.c = (short) 220;
        he3Var.e = (short) 220;
        he3Var.f = (short) 160;
        he3Var.g = (short) 160;
        he3Var.i = r63.g;
        py3Var.setItemAnimator(he3Var);
        addView(py3Var, b1f.c(-1.0f, -1));
        int i = kz3.y1;
        dz3 dz3Var = new dz3(context, kz3Var.H0);
        this.f = dz3Var;
        dz3Var.x = new ia2(this, (byte) 23);
        addView(dz3Var, b1f.e(-1, -2, 48));
        wy3 wy3Var = new wy3(this, context, kz3Var.H0);
        this.e = wy3Var;
        addView(wy3Var, b1f.c(36.0f, -1));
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
        this.b.h3 = z;
        if (i == 0) {
            b = 8;
        } else {
            b = 5;
        }
        this.h = b;
        this.d.x1(b);
        boolean z2 = this.r;
        yy3 yy3Var = this.c;
        if (!z2) {
            yy3Var.D(null);
        }
        kz3 kz3Var = this.s;
        int i3 = kz3Var.i1;
        dz3 dz3Var = this.f;
        if (i3 >= 0) {
            dz3Var.s = true;
            dz3Var.e.setText("");
            dz3Var.s = false;
            cz3 cz3Var = dz3Var.h;
            if (cz3Var != null) {
                cz3Var.O1(kz3Var.i1);
                dz3Var.h.M1();
                if (dz3Var.h.getSelectedCategory() != null) {
                    yy3Var.I = dz3Var.h.getSelectedCategory().a;
                    fy3 fy3Var = yy3Var.N;
                    am.r(fy3Var);
                    am.f3(fy3Var);
                }
            }
        } else if (!TextUtils.isEmpty(kz3Var.h1)) {
            dz3Var.e.setText(kz3Var.h1);
            cz3 cz3Var2 = dz3Var.h;
            if (cz3Var2 != null) {
                cz3Var2.P1(null);
                dz3Var.h.N1();
            }
            am.r(yy3Var.N);
            am.f3(yy3Var.N);
        } else {
            dz3Var.b();
        }
        dz3Var.a(i, kz3Var.p1);
        rx6 d0 = rx6.d0(kz3Var.a);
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
            py3 py3Var = this.b;
            if (i >= py3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = py3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return j10.d(102.0f, childAt.getBottom(), 0);
            }
            i++;
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(am.M(16.0f) + max);
        this.f.setTranslationY(am.M(52.0f) + max);
        py3 py3Var = this.b;
        py3Var.i3 = max + py3Var.getPaddingTop();
        py3Var.j3 = py3Var.getHeight() - py3Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = kz3.y1;
        kz3 kz3Var = this.s;
        int i4 = kz3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(am.M(16.0f));
        this.f.setTranslationY(am.M(52.0f));
        int M = am.M(5.0f);
        int M2 = am.M(102.0f);
        int M3 = am.M(5.0f);
        int i5 = am.n;
        if (kz3Var.o1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, am.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
