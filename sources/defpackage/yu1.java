package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.l;
import org.telegram.ui.Components.r;
public final class yu1 extends hva {
    public int T;
    public int U;
    public int V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public Paint d0;
    public int e0;
    public final wu1 f0;
    public final wu1 g0;
    public final RectF h0;
    public float i0;
    public float j0;
    public long k0;
    public boolean l0;
    public ColorDrawable m0;
    public final kw1 n0;

    public yu1(kw1 kw1Var, Context context, jq5 jq5Var) {
        super(context, jq5Var);
        this.n0 = kw1Var;
        this.T = 0;
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.f0 = new lo5(this) {
            public final yu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(enb enbVar, RectF rectF) {
                byte b = r2;
                enbVar.b = true;
            }

            @Override
            public final void f(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        kw1 kw1Var2 = this.b.n0;
                        if (kw1Var2.A0.e1() && kw1Var2.A0.getOverScrollMode() != 2) {
                            kw1Var2.A0.f(canvas, rectF);
                            return;
                        }
                        kw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = kw1Var2.A0.getChildCount();
                            hs1 hs1Var = kw1Var2.A0;
                            if (i < childCount) {
                                View childAt = hs1Var.getChildAt(i);
                                if (!kw1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof vd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        vd2 vd2Var = (vd2) childAt;
                                        if (vd2Var.K0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, vd2Var.V);
                                            vd2Var.L0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        kw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (vd2Var.k2()) {
                                            canvas.save();
                                            canvas.translate(vd2Var.getX(), vd2Var.getY());
                                            vd2Var.h1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof pm1;
                                        hs1 hs1Var2 = kw1Var2.A0;
                                        if (z) {
                                            hs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((pm1) childAt).H(canvas);
                                            canvas.restore();
                                        } else {
                                            hs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                hs1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        yu1 yu1Var = this.b;
                        kw1 kw1Var3 = yu1Var.n0;
                        RectF rectF2 = yu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, yu1Var.getWidth(), yu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = kw1Var3.Dd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, nwb.l0(nwb.r1(f * 0.85f, kw1Var3.getThemedColor(nwb.d6))));
                            }
                            dm0.b(yu1Var.f0, canvas, rectF, kw1Var3.A0, yu1Var, i2);
                            cv cvVar = kw1Var3.a4;
                            if (cvVar != null) {
                                dm0.b(cvVar, canvas, rectF, cvVar, yu1Var, i3);
                            }
                            ts1 ts1Var = kw1Var3.F1;
                            if (ts1Var != null && ts1Var.getVisibility() == 0) {
                                int childCount2 = kw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = kw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof sw1) && childAt2.getVisibility() == 0) {
                                        yu1 yu1Var2 = ((sw1) childAt2).a.m1;
                                        dm0.a(yu1Var2.g0, canvas, rectF, yu1Var2, yu1Var);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.g0 = new lo5(this) {
            public final yu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(enb enbVar, RectF rectF) {
                byte b = r2;
                enbVar.b = true;
            }

            @Override
            public final void f(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        kw1 kw1Var2 = this.b.n0;
                        if (kw1Var2.A0.e1() && kw1Var2.A0.getOverScrollMode() != 2) {
                            kw1Var2.A0.f(canvas, rectF);
                            return;
                        }
                        kw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = kw1Var2.A0.getChildCount();
                            hs1 hs1Var = kw1Var2.A0;
                            if (i < childCount) {
                                View childAt = hs1Var.getChildAt(i);
                                if (!kw1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof vd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        vd2 vd2Var = (vd2) childAt;
                                        if (vd2Var.K0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, vd2Var.V);
                                            vd2Var.L0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        kw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (vd2Var.k2()) {
                                            canvas.save();
                                            canvas.translate(vd2Var.getX(), vd2Var.getY());
                                            vd2Var.h1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof pm1;
                                        hs1 hs1Var2 = kw1Var2.A0;
                                        if (z) {
                                            hs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((pm1) childAt).H(canvas);
                                            canvas.restore();
                                        } else {
                                            hs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                hs1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        yu1 yu1Var = this.b;
                        kw1 kw1Var3 = yu1Var.n0;
                        RectF rectF2 = yu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, yu1Var.getWidth(), yu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = kw1Var3.Dd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, nwb.l0(nwb.r1(f * 0.85f, kw1Var3.getThemedColor(nwb.d6))));
                            }
                            dm0.b(yu1Var.f0, canvas, rectF, kw1Var3.A0, yu1Var, i2);
                            cv cvVar = kw1Var3.a4;
                            if (cvVar != null) {
                                dm0.b(cvVar, canvas, rectF, cvVar, yu1Var, i3);
                            }
                            ts1 ts1Var = kw1Var3.F1;
                            if (ts1Var != null && ts1Var.getVisibility() == 0) {
                                int childCount2 = kw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = kw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof sw1) && childAt2.getVisibility() == 0) {
                                        yu1 yu1Var2 = ((sw1) childAt2).a.m1;
                                        dm0.a(yu1Var2.g0, canvas, rectF, yu1Var2, yu1Var);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.h0 = new RectF();
        this.I = new xu1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        kw1 kw1Var = this.n0;
        kw1Var.m1.setTranslationY(f);
        aVar = ((e) kw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        qt1 qt1Var = kw1Var.Vb;
        if (qt1Var != null) {
            kt1 kt1Var = kw1Var.D1;
            if (kt1Var != null) {
                i = kt1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            qt1Var.setTranslationY(i);
        }
        yl5 yl5Var = kw1Var.L1;
        if (yl5Var != null) {
            yl5Var.setTranslationY(0.0f);
        }
        yl5 yl5Var2 = kw1Var.K1;
        if (yl5Var2 != null) {
            yl5Var2.setTranslationY(0.0f);
        }
        kw1Var.f1.setTranslationY(0.0f);
        kw1Var.R.setTranslationY(0.0f);
        kw1Var.V9 = 0.0f;
        kw1Var.W9 = 0.0f;
        kw1Var.m1.setBackgroundTranslation(0);
        r rVar = kw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        k91 k91Var = kw1Var.N2;
        if (k91Var != null) {
            fm0 fm0Var = (fm0) k91Var.b;
            fm0Var.u = 0.0f;
            fm0Var.d.invalidate();
        }
        kw1Var.setFragmentPanTranslationOffset(0);
        kw1Var.N7();
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final int J() {
        o51 o51Var = this.n0.Y1;
        if (o51Var != null && o51Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.J();
    }

    @Override
    public final void N(Drawable drawable) {
        boolean z;
        boolean z2;
        kw1 kw1Var = this.n0;
        f4d f4dVar = kw1Var.Y;
        q45 c = f4dVar.c(drawable);
        float B = bm.B(f4dVar.b(c));
        float B2 = bm.B(f4dVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        kw1Var.Bc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        kw1Var.Cc = z2;
        kw1Var.N.a = c;
        v45 v45Var = kw1Var.J;
        if (v45Var != null) {
            Iterator it = v45Var.w.iterator();
            while (it.hasNext()) {
                om0 om0Var = ((qm0) it.next()).j0;
                if (om0Var != null) {
                    om0Var.h = true;
                }
            }
        }
        v45 v45Var2 = kw1Var.K;
        if (v45Var2 != null) {
            Iterator it2 = v45Var2.w.iterator();
            while (it2.hasNext()) {
                om0 om0Var2 = ((qm0) it2.next()).j0;
                if (om0Var2 != null) {
                    om0Var2.h = true;
                }
            }
        }
        t02 t02Var = kw1Var.Z;
        if (t02Var != null) {
            if (kw1Var.T7()) {
                i = kw1Var.getThemedColor(nwb.va);
            }
            t02Var.setOverlayColor(i);
            kw1Var.Z.invalidate();
        }
        yb2 yb2Var = kw1Var.U;
        if (yb2Var != null) {
            yb2Var.invalidate();
        }
        kw1Var.m1.invalidate();
        Iterator it3 = kw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        kw1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, vd2 vd2Var, int i) {
        float f2;
        int save = canvas.save();
        kw1 kw1Var = this.n0;
        float x = vd2Var.getX() + kw1Var.A0.getLeft();
        float y = vd2Var.getY() + kw1Var.A0.getY() + vd2Var.getPaddingTop();
        if (vd2Var.a()) {
            f2 = vd2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(kw1Var.A0.getLeft(), f, kw1Var.A0.getRight(), ((((kw1Var.A0.getY() + kw1Var.A0.getMeasuredHeight()) - kw1Var.ab) - kw1Var.w.e()) - kw1Var.xd) - bm.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        vd2Var.setInvalidatesParent(true);
        if (i == 0) {
            vd2Var.z1(f2, canvas, true);
        } else if (i == 1) {
            vd2Var.g1(canvas, f2);
        } else if (i == 2) {
            if (vd2Var.getCurrentPosition() == null || (vd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            vd2Var.P0(f2, canvas, z);
        } else if (i == 3) {
            if (vd2Var.getCurrentPosition() == null || (vd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            vd2Var.U0(canvas, f2);
            if (!z) {
                vd2Var.p1(canvas, f2, null);
            }
        } else if (i == 4 && ((vd2Var.getCurrentPosition() == null || (vd2Var.getCurrentPosition().l & 1) != 0) && kw1Var.e9 != null)) {
            float f3 = (kw1Var.Z8 * kw1Var.c9) / 0.2f;
            canvas.save();
            vd2Var.t1(canvas, kw1Var.e9, f3, kw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            vd2Var.u1(this, canvas, kw1Var.f9, kw1Var.e9, f3);
            canvas.restore();
        }
        vd2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.M) {
            kw1 kw1Var = this.n0;
            if (view != kw1Var.N2 && view != kw1Var.F1 && view != kw1Var.L9 && view != kw1Var.Z && view != kw1Var.Z3 && view != kw1Var.n0 && !(view instanceof gua)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        int i2;
        kw1 kw1Var = this.n0;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null && view == ys1Var.n0) {
            t02 t02Var = kw1Var.Z;
            if (t02Var != null) {
                i2 = indexOfChild(t02Var);
            } else {
                i2 = -1;
            }
            if (i2 >= 0) {
                i = i2;
            }
            super.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
        ys1 ys1Var2 = kw1Var.a0;
        if (ys1Var2 != null && view == ys1Var2.n0) {
            iq0 iq0Var = (iq0) view;
            iq0Var.setBackgroundDrawable(kw1Var.L.c(iq0Var.c, kw1Var.E, false));
        }
        ys1 ys1Var3 = kw1Var.a0;
        if (ys1Var3 != null && view == (lVar = ys1Var3.D2)) {
            lVar.setBlurredBackgroundFactory(kw1Var.L);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        kw1 kw1Var = this.n0;
        if (kw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            kw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ut1 ut1Var;
        kw1 kw1Var = this.n0;
        c12 c12Var = kw1Var.c4;
        if (c12Var != null) {
            c12Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (ut1Var = kw1Var.eb) != null && ut1Var.s) {
            ut1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        kw1 kw1Var = this.n0;
        z8c z8cVar = kw1Var.n0;
        if (view != z8cVar && ((view == null || (view != this.M && view != this.N)) && view != kw1Var.Z && !(view instanceof gua) && z8cVar != null)) {
            f = z8cVar.getProgress() * kw1Var.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        if (f <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-f, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public kw1 getChatActivity() {
        return this.n0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.n0.getThemedColor(nwb.ua);
        ColorDrawable colorDrawable = this.m0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.m0 = new ColorDrawable(themedColor);
        }
        return this.m0;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.n0.ob) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public Drawable getNewDrawable() {
        kw1 kw1Var = this.n0;
        if (kw1Var.T7()) {
            return getCompactBackground();
        }
        Drawable m = kw1Var.Da.m();
        if (m != null) {
            return m;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.n0.Da.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        if (wallPaperSettings != null && wallPaperSettings.motion) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        jq5 jq5Var;
        jq5 jq5Var2;
        jq5 jq5Var3;
        hs1 hs1Var;
        super.onAttachedToWindow();
        kw1 kw1Var = this.n0;
        if (!kw1Var.ob) {
            jq5Var = ((e) kw1Var).parentLayout;
            if (jq5Var != null) {
                jq5Var2 = ((e) kw1Var).parentLayout;
                if (((ActionBarLayout) jq5Var2).b) {
                    kb kbVar = this.I;
                    jq5Var3 = ((e) kw1Var).parentLayout;
                    kbVar.b = (FrameLayout) jq5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = kw1Var.m1;
        }
        this.I.c();
        kw1Var.a0.setAdjustPanLayoutHelper(this.I);
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null && ((pa7Var.h4() || pa7.L4(pa7Var.k)) && pa7Var.T == 0 && pa7.B0(pa7Var.k) == kw1Var.l6)) {
            MediaController.z().s0(kw1Var.e6(false), kw1Var.M8, kw1Var.K8, true);
        }
        ze2 ze2Var = kw1Var.oa;
        if (ze2Var != null) {
            ze2Var.G.I();
            qm qmVar = ze2Var.l0;
            if (qmVar != null && (hs1Var = ze2Var.b0) != null) {
                qmVar.b(hs1Var);
            }
            dv7.f(ze2Var.f0).b(ze2Var, 2);
        }
        kw1Var.Wa.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        hs1 hs1Var;
        super.onDetachedFromWindow();
        this.I.d();
        kw1 kw1Var = this.n0;
        ze2 ze2Var = kw1Var.oa;
        if (ze2Var != null) {
            dv7.f(ze2Var.f0).n(ze2Var, 2);
            ze2Var.G.K();
            qm qmVar = ze2Var.l0;
            if (qmVar != null && (hs1Var = ze2Var.b0) != null) {
                qmVar.o(hs1Var);
            }
            ze2Var.R = 0.0f;
            ze2Var.Q = 0L;
            kw1Var.oa = null;
        }
        kw1Var.Wa.j();
        bm.f3(new vc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kw1 kw1Var;
        k91 k91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (k91Var = (kw1Var = this.n0).N2) != null && k91Var.a() && kw1Var.N2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        kw1 kw1Var = this.n0;
        dm0.d(kw1Var.R8, kw1Var.fragmentView);
        kw1Var.S8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.n0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        kw1 kw1Var = this.n0;
        kw1Var.U9 = i2;
        kw1Var.N7();
        kw1Var.P7();
    }
}
