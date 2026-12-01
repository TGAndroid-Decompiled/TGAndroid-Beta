package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class z5d implements o6d {
    public final zx2 a;
    public final String b;
    public final k6d c;
    public final atb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public p6d h;
    public int n;
    public boolean r;

    public z5d(zx2 zx2Var, int i, TLRPC.BotInlineResult botInlineResult, atb atbVar) {
        this.a = zx2Var;
        this.d = atbVar;
        String w = e6d.w(i, botInlineResult);
        this.b = w;
        this.c = e6d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        k6d k6dVar = this.c;
        if (k6dVar != null && (i = this.n) > 0) {
            int min = Math.min(e6d.c(this.b, k6dVar, i), gl.M(320.0f));
            float M = gl.M(wja.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(etb.v0(etb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            p6d p6dVar = this.h;
            if (p6dVar != null && p6dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        k6d k6dVar = this.c;
        if (k6dVar != null && i > 0) {
            this.n = i;
            k6dVar.m(i);
            if (!this.r) {
                this.r = true;
                k6dVar.k(w6d.a(this.d, true));
                p6d p6dVar = this.h;
                if (p6dVar == null) {
                    p6dVar = new p6d(this, gl.p);
                    this.h = p6dVar;
                }
                p6dVar.b(k6dVar);
                this.h.q(true);
                e6d.u(k6dVar);
            }
        }
    }

    @Override
    public final void i() {
        this.a.invalidate();
    }

    @Override
    public final void k() {
        zx2 zx2Var = this.a;
        zx2Var.requestLayout();
        zx2Var.invalidate();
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
