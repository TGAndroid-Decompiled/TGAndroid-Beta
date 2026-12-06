package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class yn8 extends tn8 implements Drawable.Callback, wa4 {
    public final String b;
    public final Drawable d;
    public final xj2 f;
    public sn8 h;
    public TLRPC.WebPage n;
    public final in0 r;
    public final in0 s;
    public final cq c = new cq((byte) 11, false);
    public final Paint e = new Paint(1);

    public yn8(String str) {
        xj2 xj2Var = new xj2(-1);
        this.f = xj2Var;
        n63 n63Var = n63.h;
        this.r = new in0(0, this, n63Var, 320L, false);
        this.s = new in0(0, this, n63Var, 320L, false);
        this.b = str;
        this.a.q0(ul.M(7.0f));
        this.d = f10.e(a.b, 2131231752);
        xj2Var.setCallback(this);
        xj2Var.b(svb.x0(null, svb.o7, false));
        xj2Var.a = ul.M(15.0f);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (sn8) view;
    }

    @Override
    public final void b() {
        super.b();
        this.h = null;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        float f = i;
        float f2 = i2;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, f, f2);
        imageReceiver.h(canvas, null);
        xj2 xj2Var = this.f;
        xj2Var.setBounds(0, 0, i, i2);
        int x0 = svb.x0(null, svb.a7, false);
        in0 in0Var = this.s;
        int f3 = qo2.f(in0Var.e, x0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, ul.M(7.0f), ul.M(7.0f), paint);
        int f4 = qo2.f(in0Var.e, svb.x0(null, svb.o7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cq cqVar = this.c;
        cqVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) cqVar.c;
        if (porterDuffColorFilter == null || cqVar.b != f4 || ((PorterDuff.Mode) cqVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            cqVar.c = porterDuffColorFilter;
            cqVar.b = f4;
            cqVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        it3.e(this.d, f / 2.0f, f2 / 2.0f, ul.M(24.0f), ul.M(24.0f), 17);
        in0 in0Var2 = this.r;
        it3.b(canvas, drawable, 1.0f - in0Var2.e);
        it3.b(canvas, xj2Var, in0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        sn8 sn8Var = this.h;
        if (sn8Var != null) {
            sn8Var.invalidate();
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        sn8 sn8Var = this.h;
        if (sn8Var != null) {
            sn8Var.invalidate();
        }
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
