package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class d extends ly0 {
    public final zg0 h1;
    public final so5[] i1;
    public final e j1;
    public final ly0[] k1;

    public d(Activity activity, stb stbVar, zg0 zg0Var, so5[] so5VarArr, e eVar, ly0[] ly0VarArr) {
        super(1, stbVar, (Context) activity, true);
        boolean z;
        this.h1 = zg0Var;
        this.i1 = so5VarArr;
        this.j1 = eVar;
        this.k1 = ly0VarArr;
        if (zg0Var != null && zg0Var.e) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.h = !z;
        so5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) so5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) so5VarArr[0]).e0();
        ViewGroup view = so5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = so5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new pf(eVar, zg0Var, (byte) 3));
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        so5[] so5VarArr;
        so5 so5Var;
        zg0 zg0Var = this.h1;
        if (zg0Var != null && zg0Var.a && (so5Var = (so5VarArr = this.i1)[0]) != null && so5Var.getFragmentStack().size() <= 1) {
            if (so5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) so5VarArr[0].getFragmentStack().get(0);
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
        zg0 zg0Var;
        Runnable runnable;
        if (!this.I && (zg0Var = this.h1) != null && (runnable = zg0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.H1.Q;
        so5[] so5VarArr = this.i1;
        arrayList.remove(so5VarArr[0]);
        so5VarArr[0] = null;
    }

    @Override
    public final void h0() {
        so5 so5Var = this.i1[0];
        if (so5Var != null) {
            for (e eVar : so5Var.getFragmentStack()) {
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
        zg0 zg0Var = this.h1;
        if (zg0Var != null && (runnable = zg0Var.c) != null) {
            runnable.run();
        }
    }

    @Override
    public final void onBackPressed() {
        so5[] so5VarArr = this.i1;
        so5 so5Var = so5VarArr[0];
        if (so5Var != null && so5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) so5VarArr[0]).G();
            return;
        }
        so5 so5Var2 = so5VarArr[0];
        if (so5Var2 != null && !so5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) so5VarArr[0].getFragmentStack().get(0);
            if (!eVar.closeOpenMenuOverlay(true)) {
                bra braVar = eVar.simpleActionBar;
                if (braVar != null && braVar.R()) {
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
        so5 so5Var = this.i1[0];
        ly0[] ly0VarArr = this.k1;
        so5Var.setWindow(ly0VarArr[0].getWindow());
        zg0 zg0Var = this.h1;
        if (zg0Var != null && zg0Var.e) {
            pl.k3(ly0VarArr[0], true);
        } else {
            I(wtb.i5);
        }
        e eVar = this.j1;
        pl.n3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override
    public final boolean z() {
        return false;
    }
}
