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
public final class wjb extends jd1 {
    private final Path R1;
    public final gkb S1;

    public wjb(gkb gkbVar, Activity activity, FrameLayout frameLayout, hva hvaVar, FrameLayout frameLayout2, g83 g83Var, bn0 bn0Var) {
        super(activity, frameLayout, hvaVar, frameLayout2, g83Var, bn0Var);
        this.S1 = gkbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        e41 e41Var;
        if (xi7.s1(this.V).N3() || ((e41Var = e41.x) != null && e41Var.a == 2)) {
            return false;
        }
        int f = xi7.s1(this.V).n4.u1.f();
        SpannableStringBuilder V2 = bm.V2(kh6.G(Math.round(f / xi7.s1(this.V).n4.t1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = V2.toString().indexOf("__");
        if (indexOf >= 0) {
            V2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = V2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                V2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                V2.setSpan(new rr4(nwb.Xc, this.a), indexOf, indexOf2, 33);
                V2.setSpan(new j41(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        e41 I = new m41(this.S1.m0, this.a).I(2131623970, kh6.M0(2131752530, null), V2);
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
        y0c y0cVar;
        gkb gkbVar = this.S1;
        if (gkbVar.Z0 != null && (y0cVar = gkbVar.a1) != null && y0cVar.getVisibility() == 0) {
            return gkbVar.a1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(fn0 fn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R1.rewind();
        this.R1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R1);
        canvas.translate(f2, f3);
        fn0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.S1.n.R(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        gkb gkbVar = this.S1;
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null && kjbVar.r0 != null) {
            wjb wjbVar = gkbVar.d1;
            if (!wjbVar.p0) {
                float x = wjbVar.getX() + f;
                float y = gkbVar.d1.getY() + f2;
                float x2 = gkbVar.m0.getX() + x;
                float y2 = gkbVar.m0.getY() + y;
                float x3 = x2 - gkbVar.i0.getX();
                float y3 = y2 - gkbVar.i0.getY();
                for (int i = 0; i < gkbVar.w1.r0.getChildCount(); i++) {
                    View childAt = gkbVar.w1.r0.getChildAt(i);
                    if (childAt instanceof r64) {
                        ee9 selectionBounds = ((r64) childAt).getSelectionBounds();
                        RectF rectF = bm.P;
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
        uy8 uy8Var = this.S1.u0;
        if (uy8Var != null) {
            uy8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        pgb pgbVar;
        gkb gkbVar = this.S1;
        lu8 lu8Var = gkbVar.c1;
        if (!gkbVar.O1 && !z) {
            reb O1 = xi7.s1(this.V).O1();
            int A = gkbVar.A();
            uy n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((pgbVar = gkbVar.L1) != null && pgbVar.g)) {
                z2 = true;
                lu8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        lu8Var.setShareEnabled(z2);
    }
}
