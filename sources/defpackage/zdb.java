package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class zdb extends bc1 {
    private final Path R1;
    public final jeb S1;

    public zdb(jeb jebVar, Activity activity, FrameLayout frameLayout, jpa jpaVar, FrameLayout frameLayout2, g63 g63Var, tl0 tl0Var) {
        super(activity, frameLayout, jpaVar, frameLayout2, g63Var, tl0Var);
        this.S1 = jebVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        w21 w21Var;
        if (ce7.s1(this.V).M3() || ((w21Var = w21.x) != null && w21Var.a == 2)) {
            return false;
        }
        int f = ce7.s1(this.V).l4.r1.f();
        SpannableStringBuilder T2 = gl.T2(sc6.G(Math.round(f / ce7.s1(this.V).l4.q1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = T2.toString().indexOf("__");
        if (indexOf >= 0) {
            T2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = T2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                T2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                T2.setSpan(new fp4(pqb.Xc, this.a), indexOf, indexOf2, 33);
                T2.setSpan(new b31(this, (byte) 10), indexOf, indexOf2, 33);
            }
        }
        w21 I = new e31(this.S1.m0, this.a).I(2131623970, sc6.M0(2131752529, null), T2);
        I.a = 2;
        I.j = 5000;
        I.k(false);
        return true;
    }

    @Override
    public final boolean g() {
        return this.S1.s0.c();
    }

    @Override
    public final int getTimelineHeight() {
        avb avbVar;
        jeb jebVar = this.S1;
        if (jebVar.Z0 != null && (avbVar = jebVar.a1) != null && avbVar.getVisibility() == 0) {
            return jebVar.a1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(xl0 xl0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R1.rewind();
        this.R1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R1);
        canvas.translate(f2, f3);
        xl0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.S1.n.X(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        jeb jebVar = this.S1;
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null && ndbVar.B0 != null) {
            zdb zdbVar = jebVar.d1;
            if (!zdbVar.p0) {
                float x = zdbVar.getX() + f;
                float y = jebVar.d1.getY() + f2;
                float x2 = jebVar.m0.getX() + x;
                float y2 = jebVar.m0.getY() + y;
                float x3 = x2 - jebVar.i0.getX();
                float y3 = y2 - jebVar.i0.getY();
                for (int i = 0; i < jebVar.w1.B0.getChildCount(); i++) {
                    View childAt = jebVar.w1.B0.getChildAt(i);
                    if (childAt instanceof q44) {
                        i89 selectionBounds = ((q44) childAt).getSelectionBounds();
                        RectF rectF = gl.P;
                        float f3 = selectionBounds.a;
                        float f4 = selectionBounds.b;
                        rectF.set(f3, f4, selectionBounds.c + f3, selectionBounds.d + f4);
                        if (rectF.contains(x3, y3)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void n() {
        vs8 vs8Var = this.S1.u0;
        if (vs8Var != null) {
            vs8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        rab rabVar;
        jeb jebVar = this.S1;
        no8 no8Var = jebVar.c1;
        if (!jebVar.O1 && !z) {
            s8b O1 = ce7.s1(this.V).O1();
            int A = jebVar.A();
            wx n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((rabVar = jebVar.L1) != null && rabVar.g)) {
                z2 = true;
                no8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        no8Var.setShareEnabled(z2);
    }
}
