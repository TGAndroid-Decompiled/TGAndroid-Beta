package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class w1a extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final yl4 f;
    public final pta h;
    public final qm n;
    public final SecretMediaViewer r;

    public w1a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        yl4 yl4Var = new yl4(0.0f);
        this.f = yl4Var;
        pta ptaVar = new pta(yl4Var);
        ptaVar.m = dp1.j(0.0f, 750.0f, 1.0f);
        ptaVar.b(new h10(this, (byte) 16));
        this.h = ptaVar;
        this.n = new qm("progress", (byte) 15);
        setWillNotDraw(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a = 0.0f;
        this.e = 0;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        super.onLayout(z, i, i2, i3, i4);
        SecretMediaViewer secretMediaViewer = this.r;
        if8 if8Var = secretMediaViewer.E;
        if (if8Var != null) {
            f = ((float) if8Var.S()) / ((float) secretMediaViewer.E.U());
        } else {
            f = 0.0f;
        }
        secretMediaViewer.P.h(false, f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Locale locale;
        String format;
        this.d = true;
        SecretMediaViewer secretMediaViewer = this.r;
        ((FrameLayout.LayoutParams) secretMediaViewer.R.getLayoutParams()).rightMargin = hl.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        if8 if8Var = secretMediaViewer.E;
        long j = 0;
        if (if8Var != null) {
            long U = if8Var.U();
            if (U != -9223372036854775807L) {
                j = U;
            }
        }
        long j2 = j / 1000;
        long j3 = j2 / 60;
        if (j3 > 60) {
            locale = Locale.ROOT;
            format = String.format(locale, "%02d:%02d:%02d", Long.valueOf(j3 / 60), Long.valueOf(j3 % 60), Long.valueOf(j2 % 60));
        } else {
            locale = Locale.ROOT;
            format = String.format(locale, "%02d:%02d", Long.valueOf(j3), Long.valueOf(j2 % 60));
        }
        int ceil = (int) Math.ceil(secretMediaViewer.R.getPaint().measureText(String.format(locale, "%1$s / %1$s", format)));
        pta ptaVar = this.h;
        ptaVar.d();
        int i3 = this.e;
        yl4 yl4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (yl4Var.a != f) {
                ptaVar.m.i = f;
                ptaVar.h();
                this.e = ceil;
            }
        }
        rjc rjcVar = secretMediaViewer.P;
        int y = uv6.y(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        rjcVar.h = y;
        rjcVar.i = measuredHeight;
        View view = rjcVar.v;
        if (view != null) {
            view.invalidate();
        }
        yl4Var.a = ceil;
        this.e = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.P.e(motionEvent.getX() - hl.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
            getParent().requestDisallowInterceptTouchEvent(true);
            secretMediaViewer.Q.invalidate();
        }
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.d) {
            return;
        }
        super.requestLayout();
    }
}
