package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class zo0 extends View {
    public final ysb a;
    public final ap0 b;
    public final g3c c;
    public int d;
    public float e;

    public zo0(int i, ysb ysbVar, Context context) {
        super(context);
        this.a = ysbVar;
        this.b = new ap0(i, ysbVar, context);
        g3c g3cVar = new g3c(i, this, ysbVar, true);
        this.c = g3cVar;
        g3cVar.e = new spb("", 14.0f, gl.o());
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
        ysb ysbVar = this.a;
        if (ysbVar != null) {
            ysbVar.c(f2, f3, measuredWidth2, i2);
        } else {
            ctb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        ap0Var.setBounds(i, M, ap0Var.h + i, ap0Var.i + M);
        ap0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), yo8.E(40.0f, this.b.i, 1073741824));
    }

    public void setDialogId(long j) {
        ap0 ap0Var = this.b;
        spb spbVar = ap0Var.d;
        TLRPC.User X1 = fg7.s1(ap0Var.b).X1(Long.valueOf(j));
        spb spbVar2 = ap0Var.e;
        spbVar2.l(1);
        spbVar2.o(9999.0f);
        spbVar2.p(ve6.a0(null, null, 2131753055, ogc.r(X1)));
        float b = (spbVar2.b() / 2.0f) * 1.2f;
        spbVar2.l(4);
        float f = (int) (gl.q.x * 0.95f);
        spbVar2.o(Math.min(f, b));
        if (spbVar2.b.getLineCount() > 2) {
            spbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, spbVar2.b()), spbVar.b()) + gl.M(32.0f), f);
        float h = spbVar.h();
        float h2 = spbVar2.h();
        ap0Var.h = (int) min;
        ap0Var.i = (int) (h2 + h + gl.M(17.0f) + 0.0f + gl.M(70.0f) + gl.M(14.0f) + gl.M(4.0f) + gl.M(2.0f) + gl.M(20.0f) + gl.M(5.0f));
    }
}
