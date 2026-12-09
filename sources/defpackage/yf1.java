package defpackage;

import android.app.Activity;
import android.content.Context;
public final class yf1 extends cg1 {
    public final byte K = 1;
    public final gf9 L;

    public yf1(zf1 zf1Var, Activity activity, iwb iwbVar) {
        super(activity, iwbVar);
        this.L = zf1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        gf9 gf9Var = this.L;
        switch (b) {
            case 0:
                return ((zf1) gf9Var).c.r;
            default:
                n7 n7Var = ((rb2) gf9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public yf1(rb2 rb2Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.L = rb2Var;
    }
}
