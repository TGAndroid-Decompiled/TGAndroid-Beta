package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.InputFilter;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yz extends u9b {
    public final e00 n0;

    public yz(e00 e00Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.n0 = e00Var;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        e00 e00Var = this.n0;
        Context context = e00Var.getContext();
        Activity X = bm.X(context);
        e Q = LaunchActivity.Q();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e00Var.H0, context);
        String M0 = fi6.M0(2131750294, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.a0(null, null, 2131750293, Integer.valueOf(e00Var.c2.d.gifts_per_round));
        a00 a00Var = new a00(context, e00Var.H0, o40.e(context, 2131232786));
        a00Var.setTextSize(1, 18.0f);
        xyb.X(a00Var, vxb.d5, e00Var.H0);
        xyb.l(a00Var, 34, vxb.Gi, e00Var.H0);
        a00Var.setHintText(fi6.M0(2131750292, null));
        a00Var.setFocusable(true);
        a00Var.setInputType(2);
        a00Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        xyb.F(a00Var, vxb.e6, vxb.f6, vxb.j7, e00Var.H0);
        a00Var.setImeOptions(268435462);
        a00Var.setBackgroundDrawable(null);
        a00Var.l1 = bm.M(24.0f);
        a00Var.setPadding(bm.M(24.0f), bm.M(6.0f), 0, bm.M(6.0f));
        a00Var.addTextChangedListener(new b00(e00Var, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(a00Var, x2f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        deVar.a = bm.M(300.0f);
        alertDialog$Builder.j(fi6.M0(2131750296, null), new o(e00Var, a00Var, (byte) 15));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new vg((byte) 29));
        de[] deVarArr = {deVar};
        if (Q != null) {
            bm.X2(X, Q.getClassGuid());
        }
        deVarArr[0].setOnDismissListener(new xf(a00Var, Q, X, (byte) 2));
        deVarArr[0].setOnShowListener(new ch(a00Var, (byte) 1));
        deVarArr[0].show();
        View d = deVarArr[0].d(-1);
        viewArr[0] = d;
        d.setAlpha(0.6f);
        deVarArr[0].k0 = false;
        a00Var.setSelection(a00Var.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - bm.M(48.0f)) {
            return false;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void e(int i) {
        this.n0.V0(i);
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        this.n0.V0(i);
    }
}
