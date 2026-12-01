package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class zo0 extends View {
    public final atb a;
    public final ap0 b;
    public final i3c c;
    public int d;
    public float e;

    public zo0(int i, atb atbVar, Context context) {
        super(context);
        this.a = atbVar;
        this.b = new ap0(i, atbVar, context);
        i3c i3cVar = new i3c(i, this, atbVar, true);
        this.c = i3cVar;
        i3cVar.e = new upb("", 14.0f, gl.o());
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
        atb atbVar = this.a;
        if (atbVar != null) {
            atbVar.c(f2, f3, measuredWidth2, i2);
        } else {
            etb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        ap0Var.setBounds(i, M, ap0Var.h + i, ap0Var.i + M);
        ap0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), zo8.E(40.0f, this.b.i, 1073741824));
    }

    public void setDialogId(long j) {
        ap0 ap0Var = this.b;
        upb upbVar = ap0Var.d;
        TLRPC.User X1 = fg7.s1(ap0Var.b).X1(Long.valueOf(j));
        upb upbVar2 = ap0Var.e;
        upbVar2.l(1);
        upbVar2.o(9999.0f);
        upbVar2.p(ue6.a0(null, null, 2131753055, rgc.r(X1)));
        float b = (upbVar2.b() / 2.0f) * 1.2f;
        upbVar2.l(4);
        float f = (int) (gl.q.x * 0.95f);
        upbVar2.o(Math.min(f, b));
        if (upbVar2.b.getLineCount() > 2) {
            upbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, upbVar2.b()), upbVar.b()) + gl.M(32.0f), f);
        float h = upbVar.h();
        float h2 = upbVar2.h();
        ap0Var.h = (int) min;
        ap0Var.i = (int) (h2 + h + gl.M(17.0f) + 0.0f + gl.M(70.0f) + gl.M(14.0f) + gl.M(4.0f) + gl.M(2.0f) + gl.M(20.0f) + gl.M(5.0f));
    }
}
