package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class wz extends LinearLayout implements ut7 {
    public final gf0 a;
    public final ao b;
    public final ao c;
    public final ao d;
    public final ro2[] e;
    public boolean f;

    public wz(Context context, nvb nvbVar) {
        super(context);
        this.e = new ro2[1];
        setOrientation(0);
        ao aoVar = new ao(context, false, false, false);
        this.c = aoVar;
        int i = svb.G6;
        qwb.U(aoVar, i, nvbVar);
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        aoVar.setEllipsizeByGradient(true);
        ao aoVar2 = new ao(context, false, false, false);
        this.d = aoVar2;
        qwb.U(aoVar2, svb.y6, nvbVar);
        aoVar2.setTextSize(ul.M(15.0f));
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        ao aoVar3 = new ao(context, false, false, false);
        this.b = aoVar3;
        aoVar3.setTextSize(ul.M(15.0f));
        aoVar3.setPadding(ul.M(20.0f), 0, 0, 0);
        qwb.U(aoVar3, i, nvbVar);
        aoVar3.setTypeface(ul.o());
        aoVar3.setGravity(17);
        addView(aoVar3, n0f.p(66, -2, 0.0f, 16));
        addView(gf0Var, n0f.p(32, 32, 0.0f, 16));
        addView(aoVar, n0f.p(0, -2, 1.0f, 16));
        addView(aoVar2, n0f.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        ao aoVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                aoVar.c(yx3.o("🥇", aoVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                aoVar.c(yx3.o("🥈", aoVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                aoVar.c(yx3.o("🥉", aoVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            aoVar.setTextSize(ul.M(12.0f));
        } else if (i >= 1000) {
            aoVar.setTextSize(ul.M(14.0f));
        } else {
            aoVar.setTextSize(ul.M(15.0f));
        }
        aoVar.c(Integer.toString(i), z2, true);
    }

    public final void b(TLRPC.User user) {
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.q(user);
        gf0 gf0Var = this.a;
        gf0Var.g(user, uc0Var);
        gf0Var.setRoundRadius(ul.M(16.0f));
        this.c.setText(ijc.r(user));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(ul.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - ul.M(16.0f), getMeasuredHeight(), svb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(52.0f), 1073741824));
    }
}
