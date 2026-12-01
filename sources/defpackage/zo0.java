package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class zo0 extends View {
    public final vsb a;
    public final ap0 b;
    public final d3c c;
    public int d;
    public float e;

    public zo0(int i, vsb vsbVar, Context context) {
        super(context);
        this.a = vsbVar;
        this.b = new ap0(i, vsbVar, context);
        d3c d3cVar = new d3c(i, this, vsbVar, true);
        this.c = d3cVar;
        d3cVar.e = new ppb("", 14.0f, gl.o());
    }

    public final void a(float f, int i) {
        this.d = i;
        this.e = f;
    }

    public int getSideMenuWidth() {
        return 0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int sideMenuWidth = getSideMenuWidth();
        int measuredWidth = getMeasuredWidth();
        ap0 ap0Var = this.b;
        int i = ((measuredWidth - ap0Var.h) + sideMenuWidth) / 2;
        int M = gl.M(34.0f);
        int measuredWidth2 = getMeasuredWidth();
        float f = sideMenuWidth;
        float f2 = f / 2.0f;
        int i2 = this.d;
        float f3 = this.e;
        vsb vsbVar = this.a;
        if (vsbVar != null) {
            vsbVar.c(f2, f3, measuredWidth2, i2);
        } else {
            zsb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        ap0Var.setBounds(i, M, ap0Var.h + i, ap0Var.i + M);
        ap0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), vo8.E(40.0f, this.b.i, 1073741824));
    }

    public void setDialogId(long j) {
        ap0 ap0Var = this.b;
        ppb ppbVar = ap0Var.d;
        TLRPC.User X1 = fg7.s1(ap0Var.b).X1(Long.valueOf(j));
        ppb ppbVar2 = ap0Var.e;
        ppbVar2.l(1);
        ppbVar2.o(9999.0f);
        ppbVar2.p(ue6.a0(null, null, 2131753055, lgc.r(X1)));
        float b = (ppbVar2.b() / 2.0f) * 1.2f;
        ppbVar2.l(4);
        float f = (int) (gl.q.x * 0.95f);
        ppbVar2.o(Math.min(f, b));
        if (ppbVar2.b.getLineCount() > 2) {
            ppbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, ppbVar2.b()), ppbVar.b()) + gl.M(32.0f), f);
        float h = ppbVar.h();
        float h2 = ppbVar2.h();
        ap0Var.h = (int) min;
        ap0Var.i = (int) (h2 + h + gl.M(17.0f) + 0.0f + gl.M(70.0f) + gl.M(14.0f) + gl.M(4.0f) + gl.M(2.0f) + gl.M(20.0f) + gl.M(5.0f));
    }
}
