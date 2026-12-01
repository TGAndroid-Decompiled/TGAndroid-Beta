package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class x5d implements n6d {
    public final zx2 a;
    public final String b;
    public final j6d c;
    public final ysb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public o6d h;
    public int n;
    public boolean r;

    public x5d(zx2 zx2Var, int i, TLRPC.BotInlineResult botInlineResult, ysb ysbVar) {
        this.a = zx2Var;
        this.d = ysbVar;
        String w = d6d.w(i, botInlineResult);
        this.b = w;
        this.c = d6d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        j6d j6dVar = this.c;
        if (j6dVar != null && (i = this.n) > 0) {
            int min = Math.min(d6d.c(this.b, j6dVar, i), gl.M(320.0f));
            float M = gl.M(vja.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(ctb.v0(ctb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            o6d o6dVar = this.h;
            if (o6dVar != null && o6dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        j6d j6dVar = this.c;
        if (j6dVar != null && i > 0) {
            this.n = i;
            j6dVar.m(i);
            if (!this.r) {
                this.r = true;
                j6dVar.k(v6d.a(this.d, true));
                o6d o6dVar = this.h;
                if (o6dVar == null) {
                    o6dVar = new o6d(this, gl.p);
                    this.h = o6dVar;
                }
                o6dVar.b(j6dVar);
                this.h.q(true);
                d6d.u(j6dVar);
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
    public final void b(boolean z) {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void setCursor(String str) {
    }
}
