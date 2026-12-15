package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class xp0 extends View {
    public final uha a;
    public final yp0 b;
    public final d8c c;
    public int d;
    public float e;

    public xp0(int i, rxb rxbVar, Context context) {
        super(context);
        uha uhaVar = new uha(rxbVar);
        this.a = uhaVar;
        this.b = new yp0(context, i, rxbVar, uhaVar);
        d8c d8cVar = new d8c(i, this, rxbVar, uhaVar, true);
        this.c = d8cVar;
        d8cVar.f = new mub("", 14.0f, bm.o());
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
        int i = ((measuredWidth - yp0Var.i) + sideMenuWidth) / 2;
        int M = bm.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        yp0Var.setBounds(i, M, yp0Var.i + i, yp0Var.j + M);
        yp0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(40.0f) + this.b.j, 1073741824));
    }

    public void setDialogId(long j) {
        yp0 yp0Var = this.b;
        mub mubVar = yp0Var.e;
        TLRPC.User X1 = ij7.s1(yp0Var.b).X1(Long.valueOf(j));
        mub mubVar2 = yp0Var.f;
        mubVar2.l(1);
        mubVar2.o(9999.0f);
        mubVar2.p(fi6.a0(null, null, 2131753057, klc.r(X1)));
        float b = (mubVar2.b() / 2.0f) * 1.2f;
        mubVar2.l(4);
        float f = (int) (bm.q.x * 0.95f);
        mubVar2.o(Math.min(f, b));
        if (mubVar2.b.getLineCount() > 2) {
            mubVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, mubVar2.b()), mubVar.b()) + bm.M(32.0f), f);
        float h = mubVar.h();
        float h2 = mubVar2.h();
        yp0Var.i = (int) min;
        yp0Var.j = (int) (h2 + h + bm.M(17.0f) + 0.0f + bm.M(70.0f) + bm.M(14.0f) + bm.M(4.0f) + bm.M(2.0f) + bm.M(20.0f) + bm.M(5.0f));
    }
}
