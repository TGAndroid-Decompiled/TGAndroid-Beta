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
public final class d extends d01 {
    public final ti0 k1;
    public final boolean l1;
    public final e m1;
    public final yw5[] n1;
    public final d01[] o1;

    public d(Activity activity, krd krdVar, ti0 ti0Var, boolean z, e eVar, yw5[] yw5VarArr, d01[] d01VarArr) {
        super(1, krdVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        boolean z4;
        this.k1 = ti0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = yw5VarArr;
        this.o1 = d01VarArr;
        boolean z5 = true;
        if (ti0Var != null && ti0Var.e) {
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
            this.d0 = ord.U6;
        }
        yw5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) yw5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) yw5VarArr[0]).e0();
        ViewGroup view = yw5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = yw5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new bh(eVar, ti0Var, (byte) 3));
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        yw5[] yw5VarArr;
        yw5 yw5Var;
        ti0 ti0Var = this.k1;
        if (ti0Var != null && ti0Var.a && (yw5Var = (yw5VarArr = this.n1)[0]) != null && yw5Var.getFragmentStack().size() <= 1) {
            if (yw5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) yw5VarArr[0].getFragmentStack().get(0);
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
        ti0 ti0Var;
        Runnable runnable;
        if (!this.L && (ti0Var = this.k1) != null && (runnable = ti0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.N1.T;
        yw5[] yw5VarArr = this.n1;
        arrayList.remove(yw5VarArr[0]);
        yw5VarArr[0] = null;
    }

    @Override
    public final void i0() {
        ViewGroup viewGroup;
        m9f i9fVar;
        int i;
        boolean z;
        int i2;
        m9f i9fVar2;
        WindowInsets windowInsets = this.f;
        yw5[] yw5VarArr = this.n1;
        boolean z2 = this.l1;
        if (z2 && yw5VarArr[0] != null && windowInsets != null) {
            t26 J0 = an.J0(w9f.h(null, windowInsets), false);
            if (windowInsets.getSystemWindowInsetBottom() > an.M(10.0f) + an.n) {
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
            t26 b = t26.b(0, i3, 0, i2);
            ViewGroup view = yw5VarArr[0].getView();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 34) {
                i9fVar2 = new l9f();
            } else if (i4 >= 30) {
                i9fVar2 = new k9f();
            } else if (i4 >= 29) {
                i9fVar2 = new j9f();
            } else {
                i9fVar2 = new i9f();
            }
            i9fVar2.c(519, b);
            i9fVar2.d(519, b);
            sne.b(view, i9fVar2.b());
        }
        yw5 yw5Var = yw5VarArr[0];
        if (yw5Var != null) {
            for (e eVar : yw5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z2) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            if (i5 >= 34) {
                                i9fVar = new l9f();
                            } else if (i5 >= 30) {
                                i9fVar = new k9f();
                            } else if (i5 >= 29) {
                                i9fVar = new j9f();
                            } else {
                                i9fVar = new i9f();
                            }
                            int i6 = (int) (this.i0 * 1.0f);
                            if (this.w) {
                                i = I();
                            } else {
                                i = 0;
                            }
                            i9fVar.c(519, t26.b(0, i6, 0, i));
                            eVar.onInsetsInternal(eVar.getFragmentView(), i9fVar.b());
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
        ti0 ti0Var = this.k1;
        if (ti0Var != null && (runnable = ti0Var.c) != null) {
            runnable.run();
        }
    }

    @Override
    public final void onBackPressed() {
        yw5[] yw5VarArr = this.n1;
        yw5 yw5Var = yw5VarArr[0];
        if (yw5Var != null && yw5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) yw5VarArr[0]).F();
            return;
        }
        yw5 yw5Var2 = yw5VarArr[0];
        if (yw5Var2 != null && !yw5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) yw5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                n4b n4bVar = eVar.simpleActionBar;
                if ((n4bVar != null && n4bVar.S()) || !eVar.onBackPressed(true)) {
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
        yw5 yw5Var = this.n1[0];
        d01[] d01VarArr = this.o1;
        yw5Var.setWindow(d01VarArr[0].getWindow());
        boolean z2 = this.l1;
        ti0 ti0Var = this.k1;
        e eVar = this.m1;
        if (z2 && (ti0Var == null || !ti0Var.e)) {
            d01 d01Var = d01VarArr[0];
            if (an.B(eVar.getNavigationBarColor()) >= 0.721f) {
                z = true;
            }
            an.n3(d01Var, z);
        } else if (ti0Var != null && ti0Var.e) {
            an.n3(d01VarArr[0], true);
        } else {
            if (eVar.useSimpleActionBar()) {
                i = ord.U6;
            } else {
                i = ord.c5;
            }
            G(i);
        }
        an.q3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override
    public final boolean z() {
        return false;
    }
}
