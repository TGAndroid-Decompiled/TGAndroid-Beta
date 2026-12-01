package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class yf9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final ysb d;
    public final iq9 e;

    public yf9(e eVar, Context context, ysb ysbVar, iq9 iq9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = ysbVar;
        this.e = iq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iq9 iq9Var = this.e;
        ysb ysbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                p31.b0(eVar).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 11), ysbVar)).j();
                gl.d3(iq9Var);
                return;
            case 1:
                p31.b0(eVar).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 9), ysbVar)).j();
                gl.d3(iq9Var);
                return;
            default:
                p31.b0(eVar).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 14), ysbVar)).j();
                gl.d3(iq9Var);
                return;
        }
    }
}
