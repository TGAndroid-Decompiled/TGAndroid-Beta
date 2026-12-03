package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class wwa extends e35 implements sa4 {
    public static final int w = 0;
    public final ta4 f;
    public final an9 h;
    public final d35[] n;
    public final rtb r;
    public int s;

    public wwa(Context context, rtb rtbVar, an9 an9Var) {
        super(context);
        this.f = new ta4(0, this, j63.h, 1600L);
        this.h = an9Var;
        this.r = rtbVar;
        int i = wtb.Nl;
        int p1 = wtb.p1(0.09411765f, wtb.v0(i, rtbVar));
        wtb.p1(0.1254902f, wtb.v0(i, rtbVar));
        this.e.setColor(p1);
        this.n = new d35[]{d35.c(context, rtbVar, c35.I, 2131749406), d35.c(context, rtbVar, c35.x, 2131749423), d35.c(context, rtbVar, c35.L, 2131749404)};
        int i2 = 0;
        while (true) {
            d35[] d35VarArr = this.n;
            if (i2 < d35VarArr.length) {
                this.a.addView(d35VarArr[i2], sye.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 26));
                i2++;
            } else {
                d35VarArr[0].f(true, false);
                return;
            }
        }
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            d35[] d35VarArr = this.n;
            d35VarArr[i2].f(false, true);
            d35VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - ol.M(8.0f);
        Rect rect = this.c;
        rect.set(ol.V1(f / 3.0f, ol.M(8.0f), getMeasuredWidth() - ol.M(8.0f)), ol.M(8.0f), ol.V1((f + 1.0f) / 3.0f, ol.M(8.0f), getMeasuredWidth() - ol.M(8.0f)), measuredHeight);
        int M = ol.M(this.b * 7.0f);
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
