package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class z0b extends i75 implements lc4 {
    public static final int w = 0;
    public final mc4 f;
    public final fq9 h;
    public final h75[] n;
    public final ule r;
    public int s;

    public z0b(Context context, ule uleVar, fq9 fq9Var) {
        super(context);
        this.f = new mc4(0, this, i63.h, 1600L);
        this.h = fq9Var;
        this.r = uleVar;
        int i = yle.Fl;
        int q1 = yle.q1(0.09411765f, yle.u0(i, uleVar));
        yle.q1(0.1254902f, yle.u0(i, uleVar));
        this.e.setColor(q1);
        this.n = new h75[]{h75.c(context, uleVar, g75.L, 2131749314), h75.c(context, uleVar, g75.x, 2131749331), h75.c(context, uleVar, g75.O, 2131749312)};
        int i2 = 0;
        while (true) {
            h75[] h75VarArr = this.n;
            if (i2 < h75VarArr.length) {
                this.a.addView(h75VarArr[i2], euh.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new v0(this, i2, (byte) 27));
                i2++;
            } else {
                h75VarArr[0].f(true, false);
                return;
            }
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            h75[] h75VarArr = this.n;
            h75VarArr[i2].f(false, true);
            h75VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - nm.M(8.0f);
        Rect rect = this.c;
        rect.set(nm.Y1(f / 3.0f, nm.M(8.0f), getMeasuredWidth() - nm.M(8.0f)), nm.M(8.0f), nm.Y1((f + 1.0f) / 3.0f, nm.M(8.0f), getMeasuredWidth() - nm.M(8.0f)), measuredHeight);
        int M = nm.M(this.b * 7.0f);
        Rect rect2 = this.d;
        rect2.set(rect);
        int i = -M;
        rect2.inset(i, i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override
    public final void V(float f, int i) {
    }
}
