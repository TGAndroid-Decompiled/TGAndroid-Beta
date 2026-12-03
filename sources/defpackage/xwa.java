package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class xwa extends g35 implements ta4 {
    public static final int w = 0;
    public final ua4 f;
    public final bn9 h;
    public final f35[] n;
    public final stb r;
    public int s;

    public xwa(Context context, stb stbVar, bn9 bn9Var) {
        super(context);
        this.f = new ua4(0, this, k63.h, 1600L);
        this.h = bn9Var;
        this.r = stbVar;
        int i = wtb.Nl;
        int p1 = wtb.p1(0.09411765f, wtb.v0(i, stbVar));
        wtb.p1(0.1254902f, wtb.v0(i, stbVar));
        this.e.setColor(p1);
        this.n = new f35[]{f35.c(context, stbVar, e35.I, 2131749406), f35.c(context, stbVar, e35.x, 2131749423), f35.c(context, stbVar, e35.L, 2131749404)};
        int i2 = 0;
        while (true) {
            f35[] f35VarArr = this.n;
            if (i2 < f35VarArr.length) {
                this.a.addView(f35VarArr[i2], sye.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 26));
                i2++;
            } else {
                f35VarArr[0].f(true, false);
                return;
            }
        }
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            f35[] f35VarArr = this.n;
            f35VarArr[i2].f(false, true);
            f35VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - pl.M(8.0f);
        Rect rect = this.c;
        rect.set(pl.W1(f / 3.0f, pl.M(8.0f), getMeasuredWidth() - pl.M(8.0f)), pl.M(8.0f), pl.W1((f + 1.0f) / 3.0f, pl.M(8.0f), getMeasuredWidth() - pl.M(8.0f)), measuredHeight);
        int M = pl.M(this.b * 7.0f);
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
    public final void G(float f, int i) {
    }
}
