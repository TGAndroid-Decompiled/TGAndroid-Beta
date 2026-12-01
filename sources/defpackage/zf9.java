package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class zf9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final atb d;
    public final ko9 e;

    public zf9(e eVar, Context context, atb atbVar, ko9 ko9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = atbVar;
        this.e = ko9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ko9 ko9Var = this.e;
        atb atbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                p31.b0(eVar).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 11), atbVar)).j();
                gl.d3(ko9Var);
                return;
            case 1:
                p31.b0(eVar).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 9), atbVar)).j();
                gl.d3(ko9Var);
                return;
            default:
                p31.b0(eVar).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 14), atbVar)).j();
                gl.d3(ko9Var);
                return;
        }
    }
}
