package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class xy7 extends i01 {
    public final gu1 k1;
    public final ArrayList l1;
    public boolean m1;
    public FrameLayout n1;
    public Integer o1;

    public xy7(Context context, h8c h8cVar, View... viewArr) {
        super(1, h8cVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        vy7 vy7Var = new vy7(this, context);
        this.b = vy7Var;
        gu1 gu1Var = new gu1((byte) 3, context, this);
        this.k1 = gu1Var;
        int i = this.v0;
        gu1Var.setPadding(i, 0, i, cn.n);
        vy7Var.addView(gu1Var, mgf.e(-1, -1, 119));
    }

    @Override
    public final boolean A() {
        if (this.k1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    public final void A0(int i) {
        this.o1 = Integer.valueOf(i);
        o0(i);
        F(i);
        ((vy7) this.b).invalidate();
    }

    public final void B0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.n1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.n1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.n1.setClipToPadding(false);
            this.b.addView(this.n1, mgf.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.n1.addView(linearLayout, mgf.e(-1, -2, 80));
        gu1 gu1Var = this.k1;
        int i = this.v0;
        gu1Var.setPadding(i, 0, i, 0);
        ((vy7) this.b).requestLayout();
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        if (this.k1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onBackPressed() {
        View[] viewPages;
        gu1 gu1Var = this.k1;
        if (gu1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : gu1Var.getViewPages()) {
            if (view != null) {
                cn.x1(view);
            }
        }
        gu1Var.E(gu1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.m1) {
            this.m1 = true;
            this.k1.setAdapter(new fr2(this, (byte) 3));
        }
        super.show();
        Integer num = this.o1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void z0(wy7 wy7Var) {
        this.l1.add(wy7Var);
        if (this.m1) {
            gu1 gu1Var = this.k1;
            gu1Var.D(false);
            gu1Var.n(false);
        }
    }
}
