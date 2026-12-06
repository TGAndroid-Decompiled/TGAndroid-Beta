package defpackage;

import android.os.Handler;
public final class zc3 implements vt3 {
    public final tt3 a;
    public qt3 b;
    public boolean c;
    public final bd3 d;

    public zc3(bd3 bd3Var, tt3 tt3Var) {
        this.d = bd3Var;
        this.a = tt3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        dkc.X(handler, new ge2(this, (byte) 28));
    }
}
