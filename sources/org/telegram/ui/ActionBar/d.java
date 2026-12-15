package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class d extends vy0 {
    public final kh0 h1;
    public final boolean i1;
    public final e j1;
    public final dr5[] k1;
    public final vy0[] l1;

    public d(Activity activity, rxb rxbVar, kh0 kh0Var, boolean z, e eVar, dr5[] dr5VarArr, vy0[] vy0VarArr) {
        super(1, rxbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        boolean z4;
        this.h1 = kh0Var;
        this.i1 = z;
        this.j1 = eVar;
        this.k1 = dr5VarArr;
        this.l1 = vy0VarArr;
        boolean z5 = true;
        if (kh0Var != null && kh0Var.e) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.w = z2;
        if (z && !z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.x = z3;
        if (z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.F = z4;
        this.h = (z2 || z) ? false : z5;
        if (!z && eVar.useSimpleActionBar()) {
            this.a0 = vxb.U6;
        }
        dr5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) dr5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) dr5VarArr[0]).d0();
        ViewGroup view = dr5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = dr5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new bg(eVar, kh0Var, (byte) 3));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean D(MotionEvent motionEvent) {
        dr5[] dr5VarArr;
        dr5 dr5Var;
        kh0 kh0Var = this.h1;
        if (kh0Var != null && kh0Var.a && (dr5Var = (dr5VarArr = this.k1)[0]) != null && dr5Var.getFragmentStack().size() <= 1) {
            if (dr5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) dr5VarArr[0].getFragmentStack().get(0);
                if (eVar.isSwipeBackEnabled(motionEvent)) {
                    View fragmentView = eVar.getFragmentView();
                    if (motionEvent != null && (fragmentView instanceof ViewGroup) && fragmentView.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        fragmentView.getLocationOnScreen(iArr);
                        if (ActionBarLayout.r((ViewGroup) fragmentView, motionEvent.getRawX() - iArr[0], motionEvent.getRawY() - iArr[1]) == null) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final void dismiss() {
        kh0 kh0Var;
        Runnable runnable;
        if (!this.I && (kh0Var = this.h1) != null && (runnable = kh0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.I1.Q;
        dr5[] dr5VarArr = this.k1;
        arrayList.remove(dr5VarArr[0]);
        dr5VarArr[0] = null;
    }

    @Override
    public final void h0() {
        ViewGroup viewGroup;
        ucd qcdVar;
        int i;
        boolean z;
        int i2;
        ucd qcdVar2;
        WindowInsets windowInsets = this.f;
        dr5[] dr5VarArr = this.k1;
        boolean z2 = this.i1;
        if (z2 && dr5VarArr[0] != null && windowInsets != null) {
            sw5 I0 = bm.I0(edd.h(null, windowInsets), false);
            if (windowInsets.getSystemWindowInsetBottom() > bm.M(10.0f) + bm.n) {
                z = true;
            } else {
                z = false;
            }
            int i3 = I0.b;
            if (z) {
                i2 = 0;
            } else {
                i2 = I0.d;
            }
            sw5 b = sw5.b(0, i3, 0, i2);
            ViewGroup view = dr5VarArr[0].getView();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 34) {
                qcdVar2 = new tcd();
            } else if (i4 >= 30) {
                qcdVar2 = new scd();
            } else if (i4 >= 29) {
                qcdVar2 = new rcd();
            } else {
                qcdVar2 = new qcd();
            }
            qcdVar2.c(519, b);
            qcdVar2.d(519, b);
            jrc.b(view, qcdVar2.b());
        }
        dr5 dr5Var = dr5VarArr[0];
        if (dr5Var != null) {
            for (e eVar : dr5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z2) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            if (i5 >= 34) {
                                qcdVar = new tcd();
                            } else if (i5 >= 30) {
                                qcdVar = new scd();
                            } else if (i5 >= 29) {
                                qcdVar = new rcd();
                            } else {
                                qcdVar = new qcd();
                            }
                            int i6 = (int) (this.f0 * 1.0f);
                            if (this.w) {
                                i = K();
                            } else {
                                i = 0;
                            }
                            qcdVar.c(519, sw5.b(0, i6, 0, i));
                            eVar.onInsetsInternal(eVar.getFragmentView(), qcdVar.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override
    public final void i0() {
        Runnable runnable;
        this.j1.onTransitionAnimationEnd(true, false);
        kh0 kh0Var = this.h1;
        if (kh0Var != null && (runnable = kh0Var.c) != null) {
            runnable.run();
        }
    }

    @Override
    public final void onBackPressed() {
        dr5[] dr5VarArr = this.k1;
        dr5 dr5Var = dr5VarArr[0];
        if (dr5Var != null && dr5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) dr5VarArr[0]).F();
            return;
        }
        dr5 dr5Var2 = dr5VarArr[0];
        if (dr5Var2 != null && !dr5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) dr5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                yua yuaVar = eVar.simpleActionBar;
                if ((yuaVar != null && yuaVar.R()) || !eVar.onBackPressed(true)) {
                    return;
                }
            } else {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        boolean z = false;
        dr5 dr5Var = this.k1[0];
        vy0[] vy0VarArr = this.l1;
        dr5Var.setWindow(vy0VarArr[0].getWindow());
        boolean z2 = this.i1;
        kh0 kh0Var = this.h1;
        e eVar = this.j1;
        if (z2 && (kh0Var == null || !kh0Var.e)) {
            vy0 vy0Var = vy0VarArr[0];
            if (bm.B(eVar.getNavigationBarColor()) >= 0.721f) {
                z = true;
            }
            bm.l3(vy0Var, z);
        } else if (kh0Var != null && kh0Var.e) {
            bm.l3(vy0VarArr[0], true);
        } else {
            if (eVar.useSimpleActionBar()) {
                i = vxb.U6;
            } else {
                i = vxb.c5;
            }
            I(i);
        }
        bm.o3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}
