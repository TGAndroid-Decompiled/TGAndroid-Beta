package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class zad implements obd {
    public final mz2 a;
    public final String b;
    public final kbd c;
    public final rxb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public pbd h;
    public int n;
    public boolean r;

    public zad(mz2 mz2Var, int i, TLRPC.BotInlineResult botInlineResult, rxb rxbVar) {
        this.a = mz2Var;
        this.d = rxbVar;
        String w = ebd.w(i, botInlineResult);
        this.b = w;
        this.c = ebd.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        kbd kbdVar = this.c;
        if (kbdVar != null && (i = this.n) > 0) {
            int min = Math.min(ebd.c(this.b, kbdVar, i), bm.M(320.0f));
            float M = bm.M(doa.U0);
            canvas.save();
            canvas.translate(f, f2);
            this.f.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, this.n, min);
            this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.f);
            Paint paint = this.e;
            paint.setColor(vxb.u0(vxb.lb, this.d) | (-16777216));
            canvas.drawRect(rectF, paint);
            pbd pbdVar = this.h;
            if (pbdVar != null && pbdVar.c(canvas, this.n)) {
                this.a.postInvalidateOnAnimation();
            }
            canvas.restore();
        }
    }

    public final void c(int i) {
        kbd kbdVar = this.c;
        if (kbdVar != null && i > 0) {
            this.n = i;
            kbdVar.m(i);
            if (!this.r) {
                this.r = true;
                kbdVar.k(vbd.a(this.d, true));
                pbd pbdVar = this.h;
                if (pbdVar == null) {
                    pbdVar = new pbd(this, bm.p);
                    this.h = pbdVar;
                }
                pbdVar.b(kbdVar);
                this.h.q(true);
                ebd.u(kbdVar);
            }
        }
    }

    @Override
    public final void h() {
        this.a.invalidate();
    }

    @Override
    public final void j() {
        mz2 mz2Var = this.a;
        mz2Var.requestLayout();
        mz2Var.invalidate();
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
