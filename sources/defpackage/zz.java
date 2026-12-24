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
public final class zz extends tbb {
    public final f00 n0;

    public zz(f00 f00Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.n0 = f00Var;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        f00 f00Var = this.n0;
        Context context = f00Var.getContext();
        Activity X = bm.X(context);
        e R = LaunchActivity.R();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f00Var.H0, context);
        String M0 = wi6.M0(2131750257, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.a0(null, null, 2131750256, Integer.valueOf(f00Var.c2.d.gifts_per_round));
        b00 b00Var = new b00(context, f00Var.H0, o40.e(context, 2131232790));
        b00Var.setTextSize(1, 18.0f);
        r1c.X(b00Var, p0c.d5, f00Var.H0);
        r1c.l(b00Var, 34, p0c.Gi, f00Var.H0);
        b00Var.setHintText(wi6.M0(2131750255, null));
        b00Var.setFocusable(true);
        b00Var.setInputType(2);
        b00Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        r1c.F(b00Var, p0c.e6, p0c.f6, p0c.j7, f00Var.H0);
        b00Var.setImeOptions(268435462);
        b00Var.setBackgroundDrawable(null);
        b00Var.l1 = bm.M(24.0f);
        b00Var.setPadding(bm.M(24.0f), bm.M(6.0f), 0, bm.M(6.0f));
        b00Var.addTextChangedListener(new c00(f00Var, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(b00Var, n6f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        deVar.a = bm.M(300.0f);
        alertDialog$Builder.j(wi6.M0(2131750259, null), new o(f00Var, b00Var, (byte) 15));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new sz((byte) 0));
        de[] deVarArr = {deVar};
        if (R != null) {
            bm.Y2(X, R.getClassGuid());
        }
        deVarArr[0].setOnDismissListener(new xf(b00Var, R, X, (byte) 2));
        deVarArr[0].setOnShowListener(new ch(b00Var, (byte) 1));
        deVarArr[0].show();
        View d = deVarArr[0].d(-1);
        viewArr[0] = d;
        d.setAlpha(0.6f);
        deVarArr[0].k0 = false;
        b00Var.setSelection(b00Var.getText().length());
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
        this.n0.W0(i);
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        this.n0.W0(i);
    }
}
