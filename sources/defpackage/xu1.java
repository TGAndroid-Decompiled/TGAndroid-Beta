package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public final class xu1 extends kb {
    public final yu1 x;

    public xu1(yu1 yu1Var, yu1 yu1Var2) {
        super(yu1Var2);
        this.x = yu1Var;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        kw1 kw1Var = this.x.n0;
        jq5 parentLayout = kw1Var.getParentLayout();
        if (!kw1Var.ob) {
            z = ((e) kw1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) kw1Var).inBubbleMode;
                if (!z2 && !bm.E && parentLayout != null && kw1Var.Oa <= 0 && System.currentTimeMillis() - kw1Var.da >= 250) {
                    if ((kw1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).z()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) kw1Var).isPaused;
                        if (!z3 && kw1Var.f6) {
                            o51 o51Var = kw1Var.Y1;
                            if (o51Var == null || !o51Var.isShowing()) {
                                ys1 ys1Var = kw1Var.a0;
                                if (ys1Var == null || ys1Var.getTrendingStickersAlert() == null || !kw1Var.a0.getTrendingStickersAlert().isShowing()) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        a aVar;
        int i;
        yl5 yl5Var;
        yu1 yu1Var = this.x;
        kw1 kw1Var = yu1Var.n0;
        if (kw1Var.getParentLayout() == null || !((ActionBarLayout) kw1Var.getParentLayout()).n) {
            kw1Var.V9 = f;
            kw1Var.W9 = f2;
            o51 o51Var = kw1Var.Y1;
            if (o51Var == null || !o51Var.isShowing()) {
                aVar = ((e) kw1Var).actionBar;
                aVar.setTranslationY(f);
                qt1 qt1Var = kw1Var.Vb;
                if (qt1Var != null) {
                    float f3 = kw1Var.V9;
                    kt1 kt1Var = kw1Var.D1;
                    if (kt1Var != null) {
                        i = kt1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    qt1Var.setTranslationY(f3 + i);
                }
                yl5 yl5Var2 = kw1Var.L1;
                if (yl5Var2 != null) {
                    yl5Var2.setTranslationY(f);
                }
                yl5 yl5Var3 = kw1Var.K1;
                if (yl5Var3 != null) {
                    yl5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = kw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                kw1Var.R.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                kw1Var.m1.setBackgroundTranslation(i2);
                r rVar = kw1Var.q3;
                if (rVar != null) {
                    float f4 = 0.5f * f;
                    rVar.y0 = f4;
                    rVar.w.setTranslationY(rVar.z0 + f4);
                }
                k91 k91Var = kw1Var.N2;
                if (k91Var != null) {
                    fm0 fm0Var = (fm0) k91Var.b;
                    fm0Var.u = f;
                    fm0Var.d.invalidate();
                }
                kw1Var.setFragmentPanTranslationOffset(i2);
                kw1Var.N7();
                kw1Var.P7();
            } else {
                yu1Var.setNonNoveTranslation(f);
            }
            kw1Var.A0.invalidate();
            e41 e41Var = e41.x;
            if (e41Var != null && kw1Var.bd != null) {
                e41Var.l();
            }
            if (bm.R1() && (kw1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) kw1Var.getParentActivity()).N().getLastFragment();
                if (lastFragment instanceof bm3) {
                    bm3 bm3Var = (bm3) lastFragment;
                    bm3Var.x1 = f;
                    bm3Var.u5();
                }
            }
            yl5 yl5Var4 = kw1Var.H2;
            if (yl5Var4 != null && yl5Var4.W) {
                yl5Var4.y(kw1Var.a0.getAudioVideoButtonContainer(), false);
            }
            ss1 ss1Var = kw1Var.m2;
            if (ss1Var != null && (yl5Var = ss1Var.B0) != null) {
                yl5Var.z();
            }
        }
    }

    @Override
    public final void f() {
        xw1 xw1Var;
        kw1 kw1Var = this.x.n0;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null && (xw1Var = ys1Var.v0) != null) {
            xw1Var.run();
            ys1Var.v0 = null;
        }
        yl5 yl5Var = kw1Var.H2;
        if (yl5Var != null && yl5Var.W) {
            yl5Var.y(kw1Var.a0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(boolean z) {
        qx1 qx1Var;
        kw1 kw1Var = this.x.n0;
        kw1Var.R4 = true;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            if (z && (qx1Var = ys1Var.W) != null) {
                bm.r(qx1Var);
                ys1Var.W.run();
            }
            hk1 hk1Var = ys1Var.a0;
            if (hk1Var != null) {
                bm.r(hk1Var);
                ys1Var.a0.run();
            }
        }
        yl5 yl5Var = kw1Var.u2;
        if (yl5Var != null) {
            yl5Var.f(false);
        }
        yl5 yl5Var2 = kw1Var.P1;
        if (yl5Var2 != null) {
            yl5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        yu1 yu1Var = this.x;
        kw1 kw1Var = yu1Var.n0;
        if (yu1Var.getKeyboardHeight() <= bm.M(20.0f) && kw1Var.a0.T0()) {
            return kw1Var.a0.getEmojiPadding();
        }
        return 0;
    }
}
