package defpackage;

import android.os.Bundle;
public final class xr4 implements Runnable {
    public final byte a;
    public final z7c b;

    public xr4(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                if (z7cVar.getParentLayout() != null) {
                    z7cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", z7cVar.a);
                    hw1 hw1Var = new hw1(bundle);
                    hw1Var.Ma = true;
                    z7cVar.presentFragment(hw1Var);
                    return;
                }
                return;
            case 1:
                z7cVar.z0();
                z7cVar.D0();
                return;
            case 2:
                z7cVar.z0();
                return;
            case 3:
                z7cVar.T0(true);
                return;
            case 4:
                z7cVar.B0 = null;
                z7cVar.a1(true, false);
                return;
            case 5:
                z7cVar.finishPreviewFragment();
                return;
            default:
                z7cVar.O.postOnAnimation(new xr4(z7cVar, (byte) 2));
                return;
        }
    }
}
