package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class xy3 extends sy3 {
    public final ny3 b;
    public final wy3 c;
    public final ba5 d;
    public final uy3 e;
    public final bz3 f;
    public byte h;
    public float n;
    public boolean r;
    public final iz3 s;

    public xy3(iz3 iz3Var, Context context) {
        super(context);
        this.s = iz3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        ny3 ny3Var = new ny3(context);
        this.b = ny3Var;
        wy3 wy3Var = new wy3(this);
        this.c = wy3Var;
        ny3Var.setAdapter(wy3Var);
        ba5 ba5Var = new ba5(this.h);
        this.d = ba5Var;
        ny3Var.setLayoutManager(ba5Var);
        ny3Var.setClipToPadding(true);
        ny3Var.setVerticalScrollBarEnabled(false);
        ba5Var.O = new gs1(this, (byte) 4);
        ny3Var.setOnItemClickListener(new u(this, (byte) 23));
        ny3Var.setOnScrollListener(new lq2(this, (byte) 8));
        ee3 ee3Var = new ee3();
        ee3Var.c = (short) 220;
        ee3Var.e = (short) 220;
        ee3Var.f = (short) 160;
        ee3Var.g = (short) 160;
        ee3Var.i = n63.g;
        ny3Var.setItemAnimator(ee3Var);
        addView(ny3Var, n0f.c(-1.0f, -1));
        int i = iz3.y1;
        bz3 bz3Var = new bz3(context, iz3Var.H0);
        this.f = bz3Var;
        bz3Var.x = new ga2(this, (byte) 23);
        addView(bz3Var, n0f.e(-1, -2, 48));
        uy3 uy3Var = new uy3(this, context, iz3Var.H0);
        this.e = uy3Var;
        addView(uy3Var, n0f.c(36.0f, -1));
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
        wy3 wy3Var = this.c;
        if (!z2) {
            wy3Var.D(null);
        }
        iz3 iz3Var = this.s;
        int i3 = iz3Var.i1;
        bz3 bz3Var = this.f;
        if (i3 >= 0) {
            bz3Var.s = true;
            bz3Var.e.setText("");
            bz3Var.s = false;
            az3 az3Var = bz3Var.h;
            if (az3Var != null) {
                az3Var.O1(iz3Var.i1);
                bz3Var.h.M1();
                if (bz3Var.h.getSelectedCategory() != null) {
                    wy3Var.I = bz3Var.h.getSelectedCategory().a;
                    dy3 dy3Var = wy3Var.N;
                    ul.r(dy3Var);
                    ul.e3(dy3Var);
                }
            }
        } else if (!TextUtils.isEmpty(iz3Var.h1)) {
            bz3Var.e.setText(iz3Var.h1);
            az3 az3Var2 = bz3Var.h;
            if (az3Var2 != null) {
                az3Var2.P1(null);
                bz3Var.h.N1();
            }
            ul.r(wy3Var.N);
            ul.e3(wy3Var.N);
        } else {
            bz3Var.b();
        }
        bz3Var.a(i, iz3Var.p1);
        yw6 d0 = yw6.d0(iz3Var.a);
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
            ny3 ny3Var = this.b;
            if (i >= ny3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = ny3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return f10.d(102.0f, childAt.getBottom(), 0);
            }
            i++;
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(ul.M(16.0f) + max);
        this.f.setTranslationY(ul.M(52.0f) + max);
        ny3 ny3Var = this.b;
        ny3Var.i3 = max + ny3Var.getPaddingTop();
        ny3Var.j3 = ny3Var.getHeight() - ny3Var.getPaddingBottom();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3 = iz3.y1;
        iz3 iz3Var = this.s;
        int i4 = iz3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(ul.M(16.0f));
        this.f.setTranslationY(ul.M(52.0f));
        int M = ul.M(5.0f);
        int M2 = ul.M(102.0f);
        int M3 = ul.M(5.0f);
        int i5 = ul.n;
        if (iz3Var.o1) {
            f = 0.0f;
        } else {
            f = 40.0f;
        }
        this.b.setPadding(M, M2, M3, ul.M(f) + i5);
        super.onMeasure(i, i2);
    }
}
