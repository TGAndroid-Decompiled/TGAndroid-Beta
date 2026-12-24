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
public final class d extends ry0 {
    public final kh0 h1;
    public final boolean i1;
    public final e j1;
    public final tr5[] k1;
    public final ry0[] l1;

    public d(Activity activity, k0c k0cVar, kh0 kh0Var, boolean z, e eVar, tr5[] tr5VarArr, ry0[] ry0VarArr) {
        super(1, k0cVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        boolean z4;
        this.h1 = kh0Var;
        this.i1 = z;
        this.j1 = eVar;
        this.k1 = tr5VarArr;
        this.l1 = ry0VarArr;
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
            this.a0 = p0c.U6;
        }
        tr5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) tr5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) tr5VarArr[0]).d0();
        ViewGroup view = tr5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = tr5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new bg(eVar, kh0Var, (byte) 3));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean D(MotionEvent motionEvent) {
        tr5[] tr5VarArr;
        tr5 tr5Var;
        kh0 kh0Var = this.h1;
        if (kh0Var != null && kh0Var.a && (tr5Var = (tr5VarArr = this.k1)[0]) != null && tr5Var.getFragmentStack().size() <= 1) {
            if (tr5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) tr5VarArr[0].getFragmentStack().get(0);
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
        ArrayList arrayList = LaunchActivity.L1.Q;
        tr5[] tr5VarArr = this.k1;
        arrayList.remove(tr5VarArr[0]);
        tr5VarArr[0] = null;
    }

    @Override
    public final void h0() {
        ViewGroup viewGroup;
        rgd ngdVar;
        int i;
        boolean z;
        int i2;
        rgd ngdVar2;
        WindowInsets windowInsets = this.f;
        tr5[] tr5VarArr = this.k1;
        boolean z2 = this.i1;
        if (z2 && tr5VarArr[0] != null && windowInsets != null) {
            hx5 J0 = bm.J0(bhd.h(null, windowInsets), false);
            if (windowInsets.getSystemWindowInsetBottom() > bm.M(10.0f) + bm.n) {
                z = true;
            } else {
                z = false;
            }
            int i3 = J0.b;
            if (z) {
                i2 = 0;
            } else {
                i2 = J0.d;
            }
            hx5 b = hx5.b(0, i3, 0, i2);
            ViewGroup view = tr5VarArr[0].getView();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 34) {
                ngdVar2 = new qgd();
            } else if (i4 >= 30) {
                ngdVar2 = new pgd();
            } else if (i4 >= 29) {
                ngdVar2 = new ogd();
            } else {
                ngdVar2 = new ngd();
            }
            ngdVar2.c(519, b);
            ngdVar2.d(519, b);
            cvc.b(view, ngdVar2.b());
        }
        tr5 tr5Var = tr5VarArr[0];
        if (tr5Var != null) {
            for (e eVar : tr5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z2) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            if (i5 >= 34) {
                                ngdVar = new qgd();
                            } else if (i5 >= 30) {
                                ngdVar = new pgd();
                            } else if (i5 >= 29) {
                                ngdVar = new ogd();
                            } else {
                                ngdVar = new ngd();
                            }
                            int i6 = (int) (this.f0 * 1.0f);
                            if (this.w) {
                                i = J();
                            } else {
                                i = 0;
                            }
                            ngdVar.c(519, hx5.b(0, i6, 0, i));
                            eVar.onInsetsInternal(eVar.getFragmentView(), ngdVar.b());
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
        tr5[] tr5VarArr = this.k1;
        tr5 tr5Var = tr5VarArr[0];
        if (tr5Var != null && tr5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) tr5VarArr[0]).F();
            return;
        }
        tr5 tr5Var2 = tr5VarArr[0];
        if (tr5Var2 != null && !tr5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) tr5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                dxa dxaVar = eVar.simpleActionBar;
                if ((dxaVar != null && dxaVar.Q()) || !eVar.onBackPressed(true)) {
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
        tr5 tr5Var = this.k1[0];
        ry0[] ry0VarArr = this.l1;
        tr5Var.setWindow(ry0VarArr[0].getWindow());
        boolean z2 = this.i1;
        kh0 kh0Var = this.h1;
        e eVar = this.j1;
        if (z2 && (kh0Var == null || !kh0Var.e)) {
            ry0 ry0Var = ry0VarArr[0];
            if (bm.B(eVar.getNavigationBarColor()) >= 0.721f) {
                z = true;
            }
            bm.m3(ry0Var, z);
        } else if (kh0Var != null && kh0Var.e) {
            bm.m3(ry0VarArr[0], true);
        } else {
            if (eVar.useSimpleActionBar()) {
                i = p0c.U6;
            } else {
                i = p0c.c5;
            }
            H(i);
        }
        bm.p3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}
