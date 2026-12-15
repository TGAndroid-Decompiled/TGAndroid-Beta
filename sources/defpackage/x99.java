package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class x99 implements TextView.OnEditorActionListener {
    public final s52 a;
    public final int b;
    public final da9 c;
    public final TextView d;
    public final tv0 e;
    public final zmc f;
    public final de[] g;
    public final View h;

    public x99(s52 s52Var, int i, da9 da9Var, TextView textView, tv0 tv0Var, zmc zmcVar, de[] deVarArr, View view) {
        this.a = s52Var;
        this.b = i;
        this.c = da9Var;
        this.d = textView;
        this.e = tv0Var;
        this.f = zmcVar;
        this.g = deVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        s52 s52Var = this.a;
        String obj = s52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            ea9 f = ea9.f(this.b);
            da9 da9Var = this.c;
            if (da9Var == null) {
                i2 = -1;
            } else {
                i2 = da9Var.a;
            }
            da9 d = f.d(obj);
            if (d != null && d.a != i2) {
                bm.C3(s52Var);
                this.d.setText(ii6.M0(2131752637, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            de[] deVarArr = this.g;
            de deVar = deVarArr[0];
            if (deVar != null) {
                deVar.dismiss();
            }
            if (deVarArr[0] == aa9.f) {
                aa9.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        bm.C3(s52Var);
        return true;
    }
}
