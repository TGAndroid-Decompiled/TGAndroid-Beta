package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class zmd implements qnd {
    public final r13 a;
    public final String b;
    public final mnd c;
    public final z6c d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public rnd h;
    public int n;
    public boolean r;

    public zmd(r13 r13Var, int i, TLRPC.BotInlineResult botInlineResult, z6c z6cVar) {
        this.a = r13Var;
        this.d = z6cVar;
        String w = gnd.w(i, botInlineResult);
        this.b = w;
        this.c = gnd.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        mnd mndVar = this.c;
        if (mndVar != null && (i = this.n) > 0) {
            int min = Math.min(gnd.c(this.b, mndVar, i), cn.M(320.0f));
            float M = cn.M(xwa.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(d7c.u0(d7c.lb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            rnd rndVar = this.h;
            if (rndVar != null && rndVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        mnd mndVar = this.c;
        if (mndVar != null && i > 0) {
            this.n = i;
            mndVar.m(i);
            if (!this.r) {
                this.r = true;
                mndVar.k(xnd.a(this.d, true));
                rnd rndVar = this.h;
                if (rndVar == null) {
                    rndVar = new rnd(this, cn.p);
                    this.h = rndVar;
                }
                rndVar.b(mndVar);
                this.h.q(true);
                gnd.u(mndVar);
            }
        }
    }

    @Override
    public final void h() {
        this.a.invalidate();
    }

    @Override
    public final void k() {
        r13 r13Var = this.a;
        r13Var.requestLayout();
        r13Var.invalidate();
    }

    @Override
    public final void d() {
    }

    @Override
    public final void b(boolean z) {
    }

    @Override
    public final void setCursor(String str) {
    }
}
