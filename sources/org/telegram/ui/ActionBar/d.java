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
public final class d extends dz0 {
    public final ai0 k1;
    public final boolean l1;
    public final e m1;
    public final jr5[] n1;
    public final dz0[] o1;

    public d(Activity activity, wie wieVar, ai0 ai0Var, boolean z, e eVar, jr5[] jr5VarArr, dz0[] dz0VarArr) {
        super(1, wieVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        boolean z4;
        this.k1 = ai0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = jr5VarArr;
        this.o1 = dz0VarArr;
        boolean z5 = true;
        if (ai0Var != null && ai0Var.e) {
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
            this.d0 = aje.U6;
        }
        jr5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) jr5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) jr5VarArr[0]).e0();
        ViewGroup view = jr5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = jr5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new yg(eVar, ai0Var, (byte) 3));
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        jr5[] jr5VarArr;
        jr5 jr5Var;
        ai0 ai0Var = this.k1;
        if (ai0Var != null && ai0Var.a && (jr5Var = (jr5VarArr = this.n1)[0]) != null && jr5Var.getFragmentStack().size() <= 1) {
            if (jr5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) jr5VarArr[0].getFragmentStack().get(0);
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
        ai0 ai0Var;
        Runnable runnable;
        if (!this.L && (ai0Var = this.k1) != null && (runnable = ai0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.N1.T;
        jr5[] jr5VarArr = this.n1;
        arrayList.remove(jr5VarArr[0]);
        jr5VarArr[0] = null;
    }

    @Override
    public final void i0() {
        ViewGroup viewGroup;
        wzf szfVar;
        int i;
        boolean z;
        int i2;
        wzf szfVar2;
        WindowInsets windowInsets = this.f;
        jr5[] jr5VarArr = this.n1;
        boolean z2 = this.l1;
        if (z2 && jr5VarArr[0] != null && windowInsets != null) {
            dx5 J0 = nm.J0(g0g.h(null, windowInsets), false);
            if (windowInsets.getSystemWindowInsetBottom() > nm.M(10.0f) + nm.n) {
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
            dx5 b = dx5.b(0, i3, 0, i2);
            ViewGroup view = jr5VarArr[0].getView();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 34) {
                szfVar2 = new vzf();
            } else if (i4 >= 30) {
                szfVar2 = new uzf();
            } else if (i4 >= 29) {
                szfVar2 = new tzf();
            } else {
                szfVar2 = new szf();
            }
            szfVar2.c(519, b);
            szfVar2.d(519, b);
            fef.b(view, szfVar2.b());
        }
        jr5 jr5Var = jr5VarArr[0];
        if (jr5Var != null) {
            for (e eVar : jr5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z2) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            if (i5 >= 34) {
                                szfVar = new vzf();
                            } else if (i5 >= 30) {
                                szfVar = new uzf();
                            } else if (i5 >= 29) {
                                szfVar = new tzf();
                            } else {
                                szfVar = new szf();
                            }
                            int i6 = (int) (this.i0 * 1.0f);
                            if (this.w) {
                                i = J();
                            } else {
                                i = 0;
                            }
                            szfVar.c(519, dx5.b(0, i6, 0, i));
                            eVar.onInsetsInternal(eVar.getFragmentView(), szfVar.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override
    public final void j0() {
        Runnable runnable;
        this.m1.onTransitionAnimationEnd(true, false);
        ai0 ai0Var = this.k1;
        if (ai0Var != null && (runnable = ai0Var.c) != null) {
            runnable.run();
        }
    }

    @Override
    public final void onBackPressed() {
        jr5[] jr5VarArr = this.n1;
        jr5 jr5Var = jr5VarArr[0];
        if (jr5Var != null && jr5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) jr5VarArr[0]).F();
            return;
        }
        jr5 jr5Var2 = jr5VarArr[0];
        if (jr5Var2 != null && !jr5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) jr5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                mta mtaVar = eVar.simpleActionBar;
                if ((mtaVar != null && mtaVar.S()) || !eVar.onBackPressed(true)) {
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
        jr5 jr5Var = this.n1[0];
        dz0[] dz0VarArr = this.o1;
        jr5Var.setWindow(dz0VarArr[0].getWindow());
        boolean z2 = this.l1;
        ai0 ai0Var = this.k1;
        e eVar = this.m1;
        if (z2 && (ai0Var == null || !ai0Var.e)) {
            dz0 dz0Var = dz0VarArr[0];
            if (nm.B(eVar.getNavigationBarColor()) >= 0.721f) {
                z = true;
            }
            nm.n3(dz0Var, z);
        } else if (ai0Var != null && ai0Var.e) {
            nm.n3(dz0VarArr[0], true);
        } else {
            if (eVar.useSimpleActionBar()) {
                i = aje.U6;
            } else {
                i = aje.c5;
            }
            F(i);
        }
        nm.q3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override
    public final boolean z() {
        return false;
    }
}
