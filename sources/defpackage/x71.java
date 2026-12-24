package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public class x71 extends FrameLayout implements h0c {
    public final kd a;
    public final io b;
    public final io c;

    public x71(Context context) {
        super(context);
        kd kdVar = new kd((byte) 6, context, this);
        this.a = kdVar;
        int i = p0c.xi;
        kdVar.setBackground(g0c.f(i, 24.0f));
        kdVar.setImportantForAccessibility(1);
        bdf.b(kdVar, 0.02f, 1.2f);
        if (wi6.a0) {
            TextView textView = new TextView(context);
            textView.setText(wi6.M0(2131752054, null));
            textView.setGravity(17);
            xu2.r(textView, 1, 14.0f);
            r1c.X(textView, p0c.Bi, null);
            kdVar.addView(textView, n6f.e(-2, -1, 17));
        }
        io ioVar = new io(true, true, true);
        this.b = ioVar;
        a73 a73Var = a73.h;
        ioVar.n(0.25f, 300L, a73Var);
        ioVar.setCallback(kdVar);
        ioVar.w(bm.M(14.0f));
        ioVar.t(wi6.M0(2131752054, null), true, true);
        ioVar.b = 5;
        ioVar.x(bm.o());
        int i2 = p0c.Bi;
        ioVar.u(p0c.v0(null, i2, false));
        io ioVar2 = new io(true, true, true);
        this.c = ioVar2;
        ioVar2.n(0.25f, 300L, a73Var);
        ioVar2.setCallback(kdVar);
        ioVar2.w(bm.M(14.0f));
        ioVar2.x(bm.o());
        ioVar2.u(p0c.s(p0c.v0(null, i, false), p0c.p1(0.7f, p0c.v0(null, i2, false))));
        ioVar2.t("", true, true);
        kdVar.setContentDescription(TextUtils.concat(ioVar.i, "\t", ioVar2.i));
        addView(kdVar, n6f.d(-1, 48.0f, 119, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0;
        String j0;
        boolean z2;
        if (z) {
            M0 = wi6.M0(2131752054, null);
        } else {
            M0 = wi6.M0(2131752006, null);
        }
        io ioVar = this.b;
        ioVar.t(M0, true, true);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i <= 0) {
            j0 = "";
        } else {
            j0 = bm.j0(j, false, false);
        }
        io ioVar2 = this.c;
        ioVar2.t(j0, true, true);
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setDisabled(z2);
        kd kdVar = this.a;
        kdVar.invalidate();
        kdVar.setContentDescription(TextUtils.concat(ioVar.i, "\t", ioVar2.i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDisabled(boolean z) {
        float f;
        kd kdVar = this.a;
        kdVar.animate().cancel();
        ViewPropertyAnimator animate = kdVar.animate();
        if (z) {
            f = 0.65f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        kdVar.setClickable(!z);
    }

    @Override
    public final void updateColors() {
        try {
            io ioVar = this.b;
            if (ioVar != null) {
                ioVar.u(p0c.v0(null, p0c.Bi, false));
            }
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(p0c.s(p0c.v0(null, p0c.xi, false), p0c.p1(0.7f, p0c.v0(null, p0c.Bi, false))));
            }
            kd kdVar = this.a;
            if (kdVar != null) {
                kdVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
