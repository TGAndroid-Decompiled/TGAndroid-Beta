package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class xp0 extends View {
    public final ewb a;
    public final yp0 b;
    public final k6c c;
    public int d;
    public float e;

    public xp0(int i, ewb ewbVar, Context context) {
        super(context);
        this.a = ewbVar;
        this.b = new yp0(i, ewbVar, context);
        k6c k6cVar = new k6c(i, this, ewbVar, true);
        this.c = k6cVar;
        k6cVar.e = new ysb("", 14.0f, am.o());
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
        yp0 yp0Var = this.b;
        int i = ((measuredWidth - yp0Var.h) + sideMenuWidth) / 2;
        int M = am.M(34.0f);
        int measuredWidth2 = getMeasuredWidth();
        float f = sideMenuWidth;
        float f2 = f / 2.0f;
        int i2 = this.d;
        float f3 = this.e;
        ewb ewbVar = this.a;
        if (ewbVar != null) {
            ewbVar.c(f2, f3, measuredWidth2, i2);
        } else {
            jwb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        yp0Var.setBounds(i, M, yp0Var.h + i, yp0Var.i + M);
        yp0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), zr8.B(40.0f, this.b.i, 1073741824));
    }

    public void setDialogId(long j) {
        yp0 yp0Var = this.b;
        ysb ysbVar = yp0Var.d;
        TLRPC.User X1 = li7.s1(yp0Var.b).X1(Long.valueOf(j));
        ysb ysbVar2 = yp0Var.e;
        ysbVar2.l(1);
        ysbVar2.o(9999.0f);
        ysbVar2.p(jh6.a0(null, null, 2131753057, rjc.r(X1)));
        float b = (ysbVar2.b() / 2.0f) * 1.2f;
        ysbVar2.l(4);
        float f = (int) (am.q.x * 0.95f);
        ysbVar2.o(Math.min(f, b));
        if (ysbVar2.b.getLineCount() > 2) {
            ysbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, ysbVar2.b()), ysbVar.b()) + am.M(32.0f), f);
        float h = ysbVar.h();
        float h2 = ysbVar2.h();
        yp0Var.h = (int) min;
        yp0Var.i = (int) (h2 + h + am.M(17.0f) + 0.0f + am.M(70.0f) + am.M(14.0f) + am.M(4.0f) + am.M(2.0f) + am.M(20.0f) + am.M(5.0f));
    }
}
