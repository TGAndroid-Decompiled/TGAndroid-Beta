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
    public final qo5[] i1;
    public final e j1;
    public final ky0[] k1;

    public d(Activity activity, rtb rtbVar, yg0 yg0Var, qo5[] qo5VarArr, e eVar, ky0[] ky0VarArr) {
        super(1, rtbVar, (Context) activity, true);
        boolean z;
        this.h1 = yg0Var;
        this.i1 = qo5VarArr;
        this.j1 = eVar;
        this.k1 = ky0VarArr;
        if (yg0Var != null && yg0Var.e) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.h = !z;
        qo5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) qo5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) qo5VarArr[0]).e0();
        ViewGroup view = qo5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = qo5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new of(eVar, yg0Var, (byte) 3));
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        qo5[] qo5VarArr;
        qo5 qo5Var;
        yg0 yg0Var = this.h1;
        if (yg0Var != null && yg0Var.a && (qo5Var = (qo5VarArr = this.i1)[0]) != null && qo5Var.getFragmentStack().size() <= 1) {
            if (qo5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) qo5VarArr[0].getFragmentStack().get(0);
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
        qo5[] qo5VarArr = this.i1;
        arrayList.remove(qo5VarArr[0]);
        qo5VarArr[0] = null;
    }

    @Override
    public final void h0() {
        qo5 qo5Var = this.i1[0];
        if (qo5Var != null) {
            for (e eVar : qo5Var.getFragmentStack()) {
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
        qo5[] qo5VarArr = this.i1;
        qo5 qo5Var = qo5VarArr[0];
        if (qo5Var != null && qo5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) qo5VarArr[0]).G();
            return;
        }
        qo5 qo5Var2 = qo5VarArr[0];
        if (qo5Var2 != null && !qo5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) qo5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                ara araVar = eVar.simpleActionBar;
                if (araVar != null && araVar.S()) {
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
        qo5 qo5Var = this.i1[0];
        ky0[] ky0VarArr = this.k1;
        qo5Var.setWindow(ky0VarArr[0].getWindow());
        yg0 yg0Var = this.h1;
        if (yg0Var != null && yg0Var.e) {
            ol.j3(ky0VarArr[0], true);
        } else {
            I(wtb.i5);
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
