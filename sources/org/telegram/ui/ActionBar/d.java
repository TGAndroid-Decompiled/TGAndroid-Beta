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
public final class d extends h01 {
    public final wi0 k1;
    public final boolean l1;
    public final e m1;
    public final dx5[] n1;
    public final h01[] o1;

    public d(Activity activity, z6c z6cVar, wi0 wi0Var, boolean z, e eVar, dx5[] dx5VarArr, h01[] h01VarArr) {
        super(1, z6cVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        boolean z4;
        this.k1 = wi0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = dx5VarArr;
        this.o1 = h01VarArr;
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
            this.d0 = d7c.U6;
        }
        dx5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) dx5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) dx5VarArr[0]).e0();
        ViewGroup view = dx5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = dx5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new ch(eVar, wi0Var, (byte) 3));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        dx5[] dx5VarArr;
        dx5 dx5Var;
        wi0 wi0Var = this.k1;
        if (wi0Var != null && wi0Var.a && (dx5Var = (dx5VarArr = this.n1)[0]) != null && dx5Var.getFragmentStack().size() <= 1) {
            if (dx5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) dx5VarArr[0].getFragmentStack().get(0);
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
        ArrayList arrayList = LaunchActivity.N1.T;
        dx5[] dx5VarArr = this.n1;
        arrayList.remove(dx5VarArr[0]);
        dx5VarArr[0] = null;
    }

    @Override
    public final void h0() {
        ViewGroup viewGroup;
        yod uodVar;
        int i;
        boolean z;
        int i2;
        yod uodVar2;
        WindowInsets windowInsets = this.f;
        dx5[] dx5VarArr = this.n1;
        boolean z2 = this.l1;
        if (z2 && dx5VarArr[0] != null && windowInsets != null) {
            x26 J0 = cn.J0(ipd.h(null, windowInsets), false);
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
            x26 b = x26.b(0, i3, 0, i2);
            ViewGroup view = dx5VarArr[0].getView();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 34) {
                uodVar2 = new xod();
            } else if (i4 >= 30) {
                uodVar2 = new wod();
            } else if (i4 >= 29) {
                uodVar2 = new vod();
            } else {
                uodVar2 = new uod();
            }
            uodVar2.c(519, b);
            uodVar2.d(519, b);
            b3d.b(view, uodVar2.b());
        }
        dx5 dx5Var = dx5VarArr[0];
        if (dx5Var != null) {
            for (e eVar : dx5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z2) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            if (i5 >= 34) {
                                uodVar = new xod();
                            } else if (i5 >= 30) {
                                uodVar = new wod();
                            } else if (i5 >= 29) {
                                uodVar = new vod();
                            } else {
                                uodVar = new uod();
                            }
                            int i6 = (int) (this.i0 * 1.0f);
                            if (this.w) {
                                i = J();
                            } else {
                                i = 0;
                            }
                            uodVar.c(519, x26.b(0, i6, 0, i));
                            eVar.onInsetsInternal(eVar.getFragmentView(), uodVar.b());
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
        dx5[] dx5VarArr = this.n1;
        dx5 dx5Var = dx5VarArr[0];
        if (dx5Var != null && dx5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) dx5VarArr[0]).F();
            return;
        }
        dx5 dx5Var2 = dx5VarArr[0];
        if (dx5Var2 != null && !dx5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) dx5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                v3b v3bVar = eVar.simpleActionBar;
                if ((v3bVar != null && v3bVar.S()) || !eVar.onBackPressed(true)) {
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
        dx5 dx5Var = this.n1[0];
        h01[] h01VarArr = this.o1;
        dx5Var.setWindow(h01VarArr[0].getWindow());
        boolean z2 = this.l1;
        wi0 wi0Var = this.k1;
        e eVar = this.m1;
        if (z2 && (wi0Var == null || !wi0Var.e)) {
            h01 h01Var = h01VarArr[0];
            if (cn.B(eVar.getNavigationBarColor()) >= 0.721f) {
                z = true;
            }
            cn.m3(h01Var, z);
        } else if (wi0Var != null && wi0Var.e) {
            cn.m3(h01VarArr[0], true);
        } else {
            if (eVar.useSimpleActionBar()) {
                i = d7c.U6;
            } else {
                i = d7c.c5;
            }
            H(i);
        }
        cn.p3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}
