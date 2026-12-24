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
public final class d extends i01 {
    public final wi0 k1;
    public final boolean l1;
    public final e m1;
    public final hx5[] n1;
    public final i01[] o1;

    public d(Activity activity, h8c h8cVar, wi0 wi0Var, boolean z, e eVar, hx5[] hx5VarArr, i01[] i01VarArr) {
        super(1, h8cVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        boolean z4;
        this.k1 = wi0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = hx5VarArr;
        this.o1 = i01VarArr;
        boolean z5 = true;
        if (wi0Var != null && wi0Var.e) {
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
            this.d0 = l8c.U6;
        }
        hx5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) hx5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) hx5VarArr[0]).e0();
        ViewGroup view = hx5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = hx5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new ch(eVar, wi0Var, (byte) 3));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        hx5[] hx5VarArr;
        hx5 hx5Var;
        wi0 wi0Var = this.k1;
        if (wi0Var != null && wi0Var.a && (hx5Var = (hx5VarArr = this.n1)[0]) != null && hx5Var.getFragmentStack().size() <= 1) {
            if (hx5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) hx5VarArr[0].getFragmentStack().get(0);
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
        wi0 wi0Var;
        Runnable runnable;
        if (!this.L && (wi0Var = this.k1) != null && (runnable = wi0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.O1.T;
        hx5[] hx5VarArr = this.n1;
        arrayList.remove(hx5VarArr[0]);
        hx5VarArr[0] = null;
    }

    @Override
    public final void h0() {
        ViewGroup viewGroup;
        hqd dqdVar;
        int i;
        boolean z;
        int i2;
        hqd dqdVar2;
        WindowInsets windowInsets = this.f;
        hx5[] hx5VarArr = this.n1;
        boolean z2 = this.l1;
        if (z2 && hx5VarArr[0] != null && windowInsets != null) {
            b36 J0 = cn.J0(rqd.h(null, windowInsets), false);
            if (windowInsets.getSystemWindowInsetBottom() > cn.M(10.0f) + cn.n) {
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
            b36 b = b36.b(0, i3, 0, i2);
            ViewGroup view = hx5VarArr[0].getView();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 34) {
                dqdVar2 = new gqd();
            } else if (i4 >= 30) {
                dqdVar2 = new fqd();
            } else if (i4 >= 29) {
                dqdVar2 = new eqd();
            } else {
                dqdVar2 = new dqd();
            }
            dqdVar2.c(519, b);
            dqdVar2.d(519, b);
            m4d.b(view, dqdVar2.b());
        }
        hx5 hx5Var = hx5VarArr[0];
        if (hx5Var != null) {
            for (e eVar : hx5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z2) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            if (i5 >= 34) {
                                dqdVar = new gqd();
                            } else if (i5 >= 30) {
                                dqdVar = new fqd();
                            } else if (i5 >= 29) {
                                dqdVar = new eqd();
                            } else {
                                dqdVar = new dqd();
                            }
                            int i6 = (int) (this.i0 * 1.0f);
                            if (this.w) {
                                i = J();
                            } else {
                                i = 0;
                            }
                            dqdVar.c(519, b36.b(0, i6, 0, i));
                            eVar.onInsetsInternal(eVar.getFragmentView(), dqdVar.b());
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
        wi0 wi0Var = this.k1;
        if (wi0Var != null && (runnable = wi0Var.c) != null) {
            runnable.run();
        }
    }

    @Override
    public final void onBackPressed() {
        hx5[] hx5VarArr = this.n1;
        hx5 hx5Var = hx5VarArr[0];
        if (hx5Var != null && hx5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) hx5VarArr[0]).F();
            return;
        }
        hx5 hx5Var2 = hx5VarArr[0];
        if (hx5Var2 != null && !hx5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) hx5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                v4b v4bVar = eVar.simpleActionBar;
                if ((v4bVar != null && v4bVar.R()) || !eVar.onBackPressed(true)) {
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
        hx5 hx5Var = this.n1[0];
        i01[] i01VarArr = this.o1;
        hx5Var.setWindow(i01VarArr[0].getWindow());
        boolean z2 = this.l1;
        wi0 wi0Var = this.k1;
        e eVar = this.m1;
        if (z2 && (wi0Var == null || !wi0Var.e)) {
            i01 i01Var = i01VarArr[0];
            if (cn.B(eVar.getNavigationBarColor()) >= 0.721f) {
                z = true;
            }
            cn.m3(i01Var, z);
        } else if (wi0Var != null && wi0Var.e) {
            cn.m3(i01VarArr[0], true);
        } else {
            if (eVar.useSimpleActionBar()) {
                i = l8c.U6;
            } else {
                i = l8c.c5;
            }
            H(i);
        }
        cn.p3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}
