package defpackage;

import org.telegram.messenger.voip.Instance;
public final class vu9 implements Instance.OnStateUpdatedListener {
    public final xu9 a;

    public vu9(xu9 xu9Var) {
        this.a = xu9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        zd4.b("[LivePlayer] connectionState = " + i);
        xu9 xu9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (xu9Var.G == z2) {
            return;
        }
        xu9Var.G = z2;
        gl.d3(new ad6(xu9Var, (byte) 3));
    }
}
