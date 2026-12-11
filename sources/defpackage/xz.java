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
public final class xz extends h8b {
    public final d00 n0;

    public xz(d00 d00Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.n0 = d00Var;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        d00 d00Var = this.n0;
        Context context = d00Var.getContext();
        Activity X = am.X(context);
        e Q = LaunchActivity.Q();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d00Var.H0, context);
        String M0 = jh6.M0(2131750298, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.a0(null, null, 2131750297, Integer.valueOf(d00Var.c2.d.gifts_per_round));
        zz zzVar = new zz(context, d00Var.H0, j10.e(context, 2131232786));
        zzVar.setTextSize(1, 18.0f);
        hxb.X(zzVar, jwb.j5, d00Var.H0);
        hxb.l(zzVar, 34, jwb.Mi, d00Var.H0);
        zzVar.setHintText(jh6.M0(2131750296, null));
        zzVar.setFocusable(true);
        zzVar.setInputType(2);
        zzVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        hxb.F(zzVar, jwb.k6, jwb.l6, jwb.p7, d00Var.H0);
        zzVar.setImeOptions(268435462);
        zzVar.setBackgroundDrawable(null);
        zzVar.l1 = am.M(24.0f);
        zzVar.setPadding(am.M(24.0f), am.M(6.0f), 0, am.M(6.0f));
        zzVar.addTextChangedListener(new a00(d00Var, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(zzVar, b1f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        ceVar.a = am.M(300.0f);
        alertDialog$Builder.j(jh6.M0(2131750300, null), new o(d00Var, zzVar, (byte) 15));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new ug((byte) 29));
        ce[] ceVarArr = {ceVar};
        if (Q != null) {
            am.X2(X, Q.getClassGuid());
        }
        ceVarArr[0].setOnDismissListener(new wf(zzVar, Q, X, (byte) 2));
        ceVarArr[0].setOnShowListener(new bh(zzVar, (byte) 1));
        ceVarArr[0].show();
        View d = ceVarArr[0].d(-1);
        viewArr[0] = d;
        d.setAlpha(0.6f);
        ceVarArr[0].k0 = false;
        zzVar.setSelection(zzVar.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - am.M(48.0f)) {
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
