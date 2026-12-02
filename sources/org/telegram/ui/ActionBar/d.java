package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class d extends ky0 {
    public final yg0 h1;
    public final ro5[] i1;
    public final e j1;
    public final ky0[] k1;

    public d(Activity activity, stb stbVar, yg0 yg0Var, ro5[] ro5VarArr, e eVar, ky0[] ky0VarArr) {
        super(1, stbVar, (Context) activity, true);
        boolean z;
        this.h1 = yg0Var;
        this.i1 = ro5VarArr;
        this.j1 = eVar;
        this.k1 = ky0VarArr;
        if (yg0Var != null && yg0Var.e) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.h = !z;
        ro5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) ro5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) ro5VarArr[0]).e0();
        ViewGroup view = ro5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = ro5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new of(eVar, yg0Var, (byte) 3));
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        ro5[] ro5VarArr;
        ro5 ro5Var;
        yg0 yg0Var = this.h1;
        if (yg0Var != null && yg0Var.a && (ro5Var = (ro5VarArr = this.i1)[0]) != null && ro5Var.getFragmentStack().size() <= 1) {
            if (ro5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) ro5VarArr[0].getFragmentStack().get(0);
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
        yg0 yg0Var;
        Runnable runnable;
        if (!this.I && (yg0Var = this.h1) != null && (runnable = yg0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.H1.Q;
        ro5[] ro5VarArr = this.i1;
        arrayList.remove(ro5VarArr[0]);
        ro5VarArr[0] = null;
    }

    @Override
    public final void h0() {
        ro5 ro5Var = this.i1[0];
        if (ro5Var != null) {
            for (e eVar : ro5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override
    public final void i0() {
        Runnable runnable;
        this.j1.onTransitionAnimationEnd(true, false);
        yg0 yg0Var = this.h1;
        if (yg0Var != null && (runnable = yg0Var.c) != null) {
            runnable.run();
        }
    }

    @Override
    public final void onBackPressed() {
        ro5[] ro5VarArr = this.i1;
        ro5 ro5Var = ro5VarArr[0];
        if (ro5Var != null && ro5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) ro5VarArr[0]).G();
            return;
        }
        ro5 ro5Var2 = ro5VarArr[0];
        if (ro5Var2 != null && !ro5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) ro5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                bra braVar = eVar.simpleActionBar;
                if (braVar != null && braVar.S()) {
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
        super.onCreate(bundle);
        ro5 ro5Var = this.i1[0];
        ky0[] ky0VarArr = this.k1;
        ro5Var.setWindow(ky0VarArr[0].getWindow());
        yg0 yg0Var = this.h1;
        if (yg0Var != null && yg0Var.e) {
            ol.j3(ky0VarArr[0], true);
        } else {
            I(xtb.i5);
        }
        e eVar = this.j1;
        ol.m3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override
    public final boolean z() {
        return false;
    }
}
