package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class x0a extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final bm4 f;
    public final qsa h;
    public final qn n;
    public final SecretMediaViewer r;

    public x0a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        bm4 bm4Var = new bm4(0.0f);
        this.f = bm4Var;
        qsa qsaVar = new qsa(bm4Var);
        qsaVar.m = bq1.j(0.0f, 750.0f, 1.0f);
        qsaVar.b(new h20(this, (byte) 16));
        this.h = qsaVar;
        this.n = new qn("progress", (byte) 15);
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
        ke8 ke8Var = secretMediaViewer.E;
        if (ke8Var != null) {
            f = ((float) ke8Var.S()) / ((float) secretMediaViewer.E.U());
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
        ((FrameLayout.LayoutParams) secretMediaViewer.R.getLayoutParams()).rightMargin = hm.L(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        ke8 ke8Var = secretMediaViewer.E;
        long j = 0;
        if (ke8Var != null) {
            long U = ke8Var.U();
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
        qsa qsaVar = this.h;
        qsaVar.d();
        int i3 = this.e;
        bm4 bm4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (bm4Var.a != f) {
                qsaVar.m.i = f;
                qsaVar.h();
                this.e = ceil;
            }
        }
        uic uicVar = secretMediaViewer.P;
        int x = ow6.x(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        uicVar.h = x;
        uicVar.i = measuredHeight;
        View view = uicVar.v;
        if (view != null) {
            view.invalidate();
        }
        bm4Var.a = ceil;
        this.e = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.P.e(motionEvent.getX() - hm.L(2.0f), motionEvent.getY(), motionEvent.getAction())) {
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
