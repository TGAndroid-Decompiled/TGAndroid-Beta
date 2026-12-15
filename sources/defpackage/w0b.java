package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class w0b extends q55 implements pb4 {
    public static final int w = 0;
    public final qb4 f;
    public final hp9 h;
    public final p55[] n;
    public final yxb r;
    public int s;

    public w0b(Context context, yxb yxbVar, hp9 hp9Var) {
        super(context);
        this.f = new qb4(0, this, f73.h, 1600L);
        this.h = hp9Var;
        this.r = yxbVar;
        int i = cyb.Fl;
        int p1 = cyb.p1(0.09411765f, cyb.u0(i, yxbVar));
        cyb.p1(0.1254902f, cyb.u0(i, yxbVar));
        this.e.setColor(p1);
        this.n = new p55[]{p55.c(context, yxbVar, o55.I, 2131749381), p55.c(context, yxbVar, o55.x, 2131749398), p55.c(context, yxbVar, o55.L, 2131749379)};
        int i2 = 0;
        while (true) {
            p55[] p55VarArr = this.n;
            if (i2 < p55VarArr.length) {
                this.a.addView(p55VarArr[i2], h3f.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 27));
                i2++;
            } else {
                p55VarArr[0].f(true, false);
                return;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            p55[] p55VarArr = this.n;
            p55VarArr[i2].f(false, true);
            p55VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - bm.M(8.0f);
        Rect rect = this.c;
        rect.set(bm.X1(f / 3.0f, bm.M(8.0f), getMeasuredWidth() - bm.M(8.0f)), bm.M(8.0f), bm.X1((f + 1.0f) / 3.0f, bm.M(8.0f), getMeasuredWidth() - bm.M(8.0f)), measuredHeight);
        int M = bm.M(this.b * 7.0f);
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
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        b();
        invalidate();
    }

    @Override
    public final void E(float f, int i) {
    }
}
