package defpackage;

import android.app.Activity;
import android.content.Context;
public final class wf1 extends ag1 {
    public final byte K = 1;
    public final xe9 L;

    public wf1(xf1 xf1Var, Activity activity, ewb ewbVar) {
        super(activity, ewbVar);
        this.L = xf1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        xe9 xe9Var = this.L;
        switch (b) {
            case 0:
                return ((xf1) xe9Var).c.r;
            default:
                n7 n7Var = ((pb2) xe9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public wf1(pb2 pb2Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.L = pb2Var;
    }
}
