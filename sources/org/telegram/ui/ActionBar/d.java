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
public final class d extends sy0 {
    public final uh0 k1;
    public final boolean l1;
    public final e m1;
    public final fo5[] n1;
    public final sy0[] o1;

    public d(Activity activity, wue wueVar, uh0 uh0Var, boolean z, e eVar, fo5[] fo5VarArr, sy0[] sy0VarArr) {
        super(1, wueVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        boolean z4;
        this.k1 = uh0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = fo5VarArr;
        this.o1 = sy0VarArr;
        boolean z5 = true;
        if (uh0Var != null && uh0Var.e) {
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
        this.I = z4;
        this.h = (z2 || z) ? false : z5;
        if (!z && eVar.useSimpleActionBar()) {
            this.d0 = ave.U6;
        }
        fo5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) fo5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) fo5VarArr[0]).e0();
        ViewGroup view = fo5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = fo5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new ah(eVar, uh0Var, (byte) 3));
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        fo5[] fo5VarArr;
        fo5 fo5Var;
        uh0 uh0Var = this.k1;
        if (uh0Var != null && uh0Var.a && (fo5Var = (fo5VarArr = this.n1)[0]) != null && fo5Var.getFragmentStack().size() <= 1) {
            if (fo5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) fo5VarArr[0].getFragmentStack().get(0);
                if (eVar.isSwipeBackEnabled(motionEvent)) {
                    View fragmentView = eVar.getFragmentView();
                    if (motionEvent != null && (fragmentView instanceof ViewGroup) && fragmentView.isAttachedToWindow()) {
                        int[] iArr = new int[2];
                        fragmentView.getLocationOnScreen(iArr);
                        if (ActionBarLayout.s((ViewGroup) fragmentView, motionEvent.getRawX() - iArr[0], motionEvent.getRawY() - iArr[1]) == null) {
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
        uh0 uh0Var;
        Runnable runnable;
        if (!this.L && (uh0Var = this.k1) != null && (runnable = uh0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.N1.T;
        fo5[] fo5VarArr = this.n1;
        arrayList.remove(fo5VarArr[0]);
        fo5VarArr[0] = null;
    }

    @Override
    public final void h0() {
        ViewGroup viewGroup;
        gbg cbgVar;
        int i;
        boolean z;
        int i2;
        gbg cbgVar2;
        WindowInsets windowInsets = this.f;
        fo5[] fo5VarArr = this.n1;
        boolean z2 = this.l1;
        if (z2 && fo5VarArr[0] != null && windowInsets != null) {
            ut5 J0 = pm.J0(qbg.h(null, windowInsets), false);
            if (windowInsets.getSystemWindowInsetBottom() > pm.M(10.0f) + pm.n) {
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
            ut5 b = ut5.b(0, i3, 0, i2);
            ViewGroup view = fo5VarArr[0].getView();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 34) {
                cbgVar2 = new fbg();
            } else if (i4 >= 30) {
                cbgVar2 = new ebg();
            } else if (i4 >= 29) {
                cbgVar2 = new dbg();
            } else {
                cbgVar2 = new cbg();
            }
            cbgVar2.c(519, b);
            cbgVar2.d(519, b);
            fqf.b(view, cbgVar2.b());
        }
        fo5 fo5Var = fo5VarArr[0];
        if (fo5Var != null) {
            for (e eVar : fo5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z2) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            if (i5 >= 34) {
                                cbgVar = new fbg();
                            } else if (i5 >= 30) {
                                cbgVar = new ebg();
                            } else if (i5 >= 29) {
                                cbgVar = new dbg();
                            } else {
                                cbgVar = new cbg();
                            }
                            int i6 = (int) (this.i0 * 1.0f);
                            if (this.w) {
                                i = I();
                            } else {
                                i = 0;
                            }
                            cbgVar.c(519, ut5.b(0, i6, 0, i));
                            eVar.onInsetsInternal(eVar.getFragmentView(), cbgVar.b());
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
        this.m1.onTransitionAnimationEnd(true, false);
        uh0 uh0Var = this.k1;
        if (uh0Var != null && (runnable = uh0Var.c) != null) {
            runnable.run();
        }
    }

    @Override
    public final void onBackPressed() {
        fo5[] fo5VarArr = this.n1;
        fo5 fo5Var = fo5VarArr[0];
        if (fo5Var != null && fo5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) fo5VarArr[0]).F();
            return;
        }
        fo5 fo5Var2 = fo5VarArr[0];
        if (fo5Var2 != null && !fo5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) fo5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                poa poaVar = eVar.simpleActionBar;
                if ((poaVar != null && poaVar.S()) || !eVar.onBackPressed(true)) {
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
        fo5 fo5Var = this.n1[0];
        sy0[] sy0VarArr = this.o1;
        fo5Var.setWindow(sy0VarArr[0].getWindow());
        boolean z2 = this.l1;
        uh0 uh0Var = this.k1;
        e eVar = this.m1;
        if (z2 && (uh0Var == null || !uh0Var.e)) {
            sy0 sy0Var = sy0VarArr[0];
            if (pm.B(eVar.getNavigationBarColor()) >= 0.721f) {
                z = true;
            }
            pm.n3(sy0Var, z);
        } else if (uh0Var != null && uh0Var.e) {
            pm.n3(sy0VarArr[0], true);
        } else {
            if (eVar.useSimpleActionBar()) {
                i = ave.U6;
            } else {
                i = ave.c5;
            }
            F(i);
        }
        pm.q3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override
    public final boolean z() {
        return false;
    }
}
