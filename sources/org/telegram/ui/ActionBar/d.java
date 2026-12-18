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
public final class d extends jz0 {
    public final vh0 k1;
    public final boolean l1;
    public final e m1;
    public final aw5[] n1;
    public final jz0[] o1;

    public d(Activity activity, f6c f6cVar, vh0 vh0Var, boolean z, e eVar, aw5[] aw5VarArr, jz0[] jz0VarArr) {
        super(1, f6cVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        boolean z4;
        this.k1 = vh0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = aw5VarArr;
        this.o1 = jz0VarArr;
        boolean z5 = true;
        if (vh0Var != null && vh0Var.e) {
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
            this.d0 = j6c.U6;
        }
        aw5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) aw5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) aw5VarArr[0]).d0();
        ViewGroup view = aw5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = aw5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new cg(eVar, vh0Var, (byte) 3));
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        aw5[] aw5VarArr;
        aw5 aw5Var;
        vh0 vh0Var = this.k1;
        if (vh0Var != null && vh0Var.a && (aw5Var = (aw5VarArr = this.n1)[0]) != null && aw5Var.getFragmentStack().size() <= 1) {
            if (aw5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) aw5VarArr[0].getFragmentStack().get(0);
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
        vh0 vh0Var;
        Runnable runnable;
        if (!this.L && (vh0Var = this.k1) != null && (runnable = vh0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.L1.T;
        aw5[] aw5VarArr = this.n1;
        arrayList.remove(aw5VarArr[0]);
        aw5VarArr[0] = null;
    }

    @Override
    public final void g0() {
        ViewGroup viewGroup;
        snd ondVar;
        int i;
        boolean z;
        int i2;
        snd ondVar2;
        WindowInsets windowInsets = this.f;
        aw5[] aw5VarArr = this.n1;
        boolean z2 = this.l1;
        if (z2 && aw5VarArr[0] != null && windowInsets != null) {
            u16 I0 = cm.I0(cod.h(null, windowInsets), false);
            if (windowInsets.getSystemWindowInsetBottom() > cm.M(10.0f) + cm.n) {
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
            u16 b = u16.b(0, i3, 0, i2);
            ViewGroup view = aw5VarArr[0].getView();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 34) {
                ondVar2 = new rnd();
            } else if (i4 >= 30) {
                ondVar2 = new qnd();
            } else if (i4 >= 29) {
                ondVar2 = new pnd();
            } else {
                ondVar2 = new ond();
            }
            ondVar2.c(519, b);
            ondVar2.d(519, b);
            c2d.b(view, ondVar2.b());
        }
        aw5 aw5Var = aw5VarArr[0];
        if (aw5Var != null) {
            for (e eVar : aw5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z2) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            if (i5 >= 34) {
                                ondVar = new rnd();
                            } else if (i5 >= 30) {
                                ondVar = new qnd();
                            } else if (i5 >= 29) {
                                ondVar = new pnd();
                            } else {
                                ondVar = new ond();
                            }
                            int i6 = (int) (this.i0 * 1.0f);
                            if (this.w) {
                                i = I();
                            } else {
                                i = 0;
                            }
                            ondVar.c(519, u16.b(0, i6, 0, i));
                            eVar.onInsetsInternal(eVar.getFragmentView(), ondVar.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override
    public final void h0() {
        Runnable runnable;
        this.m1.onTransitionAnimationEnd(true, false);
        vh0 vh0Var = this.k1;
        if (vh0Var != null && (runnable = vh0Var.c) != null) {
            runnable.run();
        }
    }

    @Override
    public final void onBackPressed() {
        aw5[] aw5VarArr = this.n1;
        aw5 aw5Var = aw5VarArr[0];
        if (aw5Var != null && aw5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) aw5VarArr[0]).E();
            return;
        }
        aw5 aw5Var2 = aw5VarArr[0];
        if (aw5Var2 != null && !aw5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) aw5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                z2b z2bVar = eVar.simpleActionBar;
                if ((z2bVar != null && z2bVar.Q()) || !eVar.onBackPressed(true)) {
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
        aw5 aw5Var = this.n1[0];
        jz0[] jz0VarArr = this.o1;
        aw5Var.setWindow(jz0VarArr[0].getWindow());
        boolean z2 = this.l1;
        vh0 vh0Var = this.k1;
        e eVar = this.m1;
        if (z2 && (vh0Var == null || !vh0Var.e)) {
            jz0 jz0Var = jz0VarArr[0];
            if (cm.B(eVar.getNavigationBarColor()) >= 0.721f) {
                z = true;
            }
            cm.l3(jz0Var, z);
        } else if (vh0Var != null && vh0Var.e) {
            cm.l3(jz0VarArr[0], true);
        } else {
            if (eVar.useSimpleActionBar()) {
                i = j6c.U6;
            } else {
                i = j6c.c5;
            }
            G(i);
        }
        cm.o3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override
    public final boolean z() {
        return false;
    }
}
