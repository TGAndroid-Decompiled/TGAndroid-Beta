package defpackage;

import android.os.Bundle;
public final class zr4 implements Runnable {
    public final byte a;
    public final f8c b;

    public zr4(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                if (f8cVar.getParentLayout() != null) {
                    f8cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", f8cVar.a);
                    kw1 kw1Var = new kw1(bundle);
                    kw1Var.Ia = true;
                    f8cVar.presentFragment(kw1Var);
                    return;
                }
                return;
            case 1:
                f8cVar.y0();
                f8cVar.C0();
                return;
            case 2:
                f8cVar.y0();
                return;
            case 3:
                f8cVar.S0(true);
                return;
            case 4:
                f8cVar.B0 = null;
                f8cVar.Z0(true, false);
                return;
            case 5:
                f8cVar.finishPreviewFragment();
                return;
            default:
                f8cVar.O.postOnAnimation(new zr4(f8cVar, (byte) 2));
                return;
        }
    }
}
