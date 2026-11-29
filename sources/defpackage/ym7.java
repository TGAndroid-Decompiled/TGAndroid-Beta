package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class ym7 extends my0 {
    public final is1 l1;
    public final ArrayList m1;
    public boolean n1;
    public FrameLayout o1;
    public Integer p1;

    public ym7(Context context, wqb wqbVar, View... viewArr) {
        super(1, wqbVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        wm7 wm7Var = new wm7(this, context);
        this.b = wm7Var;
        is1 is1Var = new is1((byte) 3, context, this);
        this.l1 = is1Var;
        int i = this.u0;
        is1Var.setPadding(i, 0, i, hm.n);
        wm7Var.addView(is1Var, dve.e(-1, -1, 119));
    }

    @Override
    public final boolean D() {
        if (this.l1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    public final void E0(xm7 xm7Var) {
        this.m1.add(xm7Var);
        if (this.n1) {
            is1 is1Var = this.l1;
            is1Var.E(false);
            is1Var.m(false);
        }
    }

    @Override
    public final boolean F(MotionEvent motionEvent) {
        if (this.l1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    public final void F0(int i) {
        this.p1 = Integer.valueOf(i);
        t0(i);
        K(i);
        ((wm7) this.b).invalidate();
    }

    public final void G0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.o1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.o1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.o1.setClipToPadding(false);
            this.b.addView(this.o1, dve.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.o1.addView(linearLayout, dve.e(-1, -2, 80));
        is1 is1Var = this.l1;
        int i = this.u0;
        is1Var.setPadding(i, 0, i, 0);
        ((wm7) this.b).requestLayout();
    }

    @Override
    public final void onBackPressed() {
        View[] viewPages;
        is1 is1Var = this.l1;
        if (is1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : is1Var.getViewPages()) {
            if (view != null) {
                hm.t1(view);
            }
        }
        is1Var.F(is1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.n1) {
            this.n1 = true;
            this.l1.setAdapter(new tn2(this, (byte) 3));
        }
        super.show();
        Integer num = this.p1;
        if (num != null) {
            y0(num.intValue());
        }
    }
}
