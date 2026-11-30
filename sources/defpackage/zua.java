package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class zua extends n15 implements d94 {
    public static final int w = 0;
    public final e94 f;
    public final hl9 h;
    public final m15[] n;
    public final trb r;
    public int s;

    public zua(Context context, trb trbVar, hl9 hl9Var) {
        super(context);
        this.f = new e94(0, this, v43.h, 1600L);
        this.h = hl9Var;
        this.r = trbVar;
        int i = xrb.Nl;
        int p1 = xrb.p1(0.09411765f, xrb.v0(i, trbVar));
        xrb.p1(0.1254902f, xrb.v0(i, trbVar));
        this.e.setColor(p1);
        this.n = new m15[]{m15.c(context, trbVar, l15.I, 2131749406), m15.c(context, trbVar, l15.x, 2131749423), m15.c(context, trbVar, l15.L, 2131749404)};
        int i2 = 0;
        while (true) {
            m15[] m15VarArr = this.n;
            if (i2 < m15VarArr.length) {
                this.a.addView(m15VarArr[i2], rwe.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 25));
                i2++;
            } else {
                m15VarArr[0].f(true, false);
                return;
            }
        }
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            m15[] m15VarArr = this.n;
            m15VarArr[i2].f(false, true);
            m15VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        int measuredHeight = getMeasuredHeight() - hl.M(8.0f);
        Rect rect = this.c;
        rect.set(hl.V1(f / 3.0f, hl.M(8.0f), getMeasuredWidth() - hl.M(8.0f)), hl.M(8.0f), hl.V1((f + 1.0f) / 3.0f, hl.M(8.0f), getMeasuredWidth() - hl.M(8.0f)), measuredHeight);
        int M = hl.M(this.b * 7.0f);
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
    public final void X(float f, int i) {
    }
}
