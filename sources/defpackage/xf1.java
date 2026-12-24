package defpackage;

import android.app.Activity;
import android.content.Context;
public final class xf1 extends bg1 {
    public final byte L = 1;
    public final ai9 M;

    public xf1(yf1 yf1Var, Activity activity, k0c k0cVar) {
        super(activity, k0cVar);
        this.M = yf1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.L;
        ai9 ai9Var = this.M;
        switch (b) {
            case 0:
                return ((yf1) ai9Var).c.r;
            default:
                n7 n7Var = ((rb2) ai9Var).c.i3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public xf1(rb2 rb2Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.M = rb2Var;
    }
}
