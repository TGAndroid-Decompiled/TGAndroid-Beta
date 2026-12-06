package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class w79 implements TextView.OnEditorActionListener {
    public final s52 a;
    public final int b;
    public final c89 c;
    public final TextView d;
    public final ov0 e;
    public final mkc f;
    public final wd[] g;
    public final View h;

    public w79(s52 s52Var, int i, c89 c89Var, TextView textView, ov0 ov0Var, mkc mkcVar, wd[] wdVarArr, View view) {
        this.a = s52Var;
        this.b = i;
        this.c = c89Var;
        this.d = textView;
        this.e = ov0Var;
        this.f = mkcVar;
        this.g = wdVarArr;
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
            d89 f = d89.f(this.b);
            c89 c89Var = this.c;
            if (c89Var == null) {
                i2 = -1;
            } else {
                i2 = c89Var.a;
            }
            c89 d = f.d(obj);
            if (d != null && d.a != i2) {
                ul.B3(s52Var);
                this.d.setText(fg6.M0(2131752636, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            wd[] wdVarArr = this.g;
            wd wdVar = wdVarArr[0];
            if (wdVar != null) {
                wdVar.dismiss();
            }
            if (wdVarArr[0] == z79.f) {
                z79.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        ul.B3(s52Var);
        return true;
    }
}
