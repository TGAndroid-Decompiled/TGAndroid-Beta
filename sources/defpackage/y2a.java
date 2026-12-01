package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class y2a extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final wm4 f;
    public final tua h;
    public final pm n;
    public final SecretMediaViewer r;

    public y2a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        wm4 wm4Var = new wm4(0.0f);
        this.f = wm4Var;
        tua tuaVar = new tua(wm4Var);
        tuaVar.m = pp1.j(0.0f, 750.0f, 1.0f);
        tuaVar.b(new s10(this, (byte) 15));
        this.h = tuaVar;
        this.n = new pm("progress", (byte) 16);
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
        mg8 mg8Var = secretMediaViewer.E;
        if (mg8Var != null) {
            f = ((float) mg8Var.S()) / ((float) secretMediaViewer.E.U());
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
        ((FrameLayout.LayoutParams) secretMediaViewer.R.getLayoutParams()).rightMargin = gl.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        mg8 mg8Var = secretMediaViewer.E;
        long j = 0;
        if (mg8Var != null) {
            long U = mg8Var.U();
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
        tua tuaVar = this.h;
        tuaVar.d();
        int i3 = this.e;
        wm4 wm4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (wm4Var.a != f) {
                tuaVar.m.i = f;
                tuaVar.h();
                this.e = ceil;
            }
        }
        wkc wkcVar = secretMediaViewer.P;
        int y = sw6.y(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        wkcVar.h = y;
        wkcVar.i = measuredHeight;
        View view = wkcVar.v;
        if (view != null) {
            view.invalidate();
        }
        wm4Var.a = ceil;
        this.e = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.P.e(motionEvent.getX() - gl.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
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
