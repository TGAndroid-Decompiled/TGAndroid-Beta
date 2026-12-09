package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class wp0 extends View {
    public final iwb a;
    public final xp0 b;
    public final q6c c;
    public int d;
    public float e;

    public wp0(int i, iwb iwbVar, Context context) {
        super(context);
        this.a = iwbVar;
        this.b = new xp0(i, iwbVar, context);
        q6c q6cVar = new q6c(i, this, iwbVar, true);
        this.c = q6cVar;
        q6cVar.e = new dtb("", 14.0f, bm.o());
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
        xp0 xp0Var = this.b;
        int i = ((measuredWidth - xp0Var.h) + sideMenuWidth) / 2;
        int M = bm.M(34.0f);
        int measuredWidth2 = getMeasuredWidth();
        float f = sideMenuWidth;
        float f2 = f / 2.0f;
        int i2 = this.d;
        float f3 = this.e;
        iwb iwbVar = this.a;
        if (iwbVar != null) {
            iwbVar.c(f2, f3, measuredWidth2, i2);
        } else {
            nwb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        xp0Var.setBounds(i, M, xp0Var.h + i, xp0Var.i + M);
        xp0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), js8.B(40.0f, this.b.i, 1073741824));
    }

    public void setDialogId(long j) {
        xp0 xp0Var = this.b;
        dtb dtbVar = xp0Var.d;
        TLRPC.User X1 = xi7.s1(xp0Var.b).X1(Long.valueOf(j));
        dtb dtbVar2 = xp0Var.e;
        dtbVar2.l(1);
        dtbVar2.o(9999.0f);
        dtbVar2.p(kh6.a0(null, null, 2131753056, bkc.r(X1)));
        float b = (dtbVar2.b() / 2.0f) * 1.2f;
        dtbVar2.l(4);
        float f = (int) (bm.q.x * 0.95f);
        dtbVar2.o(Math.min(f, b));
        if (dtbVar2.b.getLineCount() > 2) {
            dtbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, dtbVar2.b()), dtbVar.b()) + bm.M(32.0f), f);
        float h = dtbVar.h();
        float h2 = dtbVar2.h();
        xp0Var.h = (int) min;
        xp0Var.i = (int) (h2 + h + bm.M(17.0f) + 0.0f + bm.M(70.0f) + bm.M(14.0f) + bm.M(4.0f) + bm.M(2.0f) + bm.M(20.0f) + bm.M(5.0f));
    }
}
