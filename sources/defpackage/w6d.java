package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class w6d implements n7d {
    public final sy2 a;
    public final String b;
    public final j7d c;
    public final stb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public o7d h;
    public int n;
    public boolean r;

    public w6d(sy2 sy2Var, int i, TLRPC.BotInlineResult botInlineResult, stb stbVar) {
        this.a = sy2Var;
        this.d = stbVar;
        String w = c7d.w(i, botInlineResult);
        this.b = w;
        this.c = c7d.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        j7d j7dVar = this.c;
        if (j7dVar != null && (i = this.n) > 0) {
            int min = Math.min(c7d.c(this.b, j7dVar, i), ol.M(320.0f));
            float M = ol.M(mka.T0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(xtb.v0(xtb.rb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            o7d o7dVar = this.h;
            if (o7dVar != null && o7dVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        j7d j7dVar = this.c;
        if (j7dVar != null && i > 0) {
            this.n = i;
            j7dVar.m(i);
            if (!this.r) {
                this.r = true;
                j7dVar.k(v7d.a(this.d, true));
                o7d o7dVar = this.h;
                if (o7dVar == null) {
                    o7dVar = new o7d(this, ol.p);
                    this.h = o7dVar;
                }
                o7dVar.b(j7dVar);
                this.h.q(true);
                c7d.u(j7dVar);
            }
        }
    }

    @Override
    public final void i() {
        this.a.invalidate();
    }

    @Override
    public final void k() {
        sy2 sy2Var = this.a;
        sy2Var.requestLayout();
        sy2Var.invalidate();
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
