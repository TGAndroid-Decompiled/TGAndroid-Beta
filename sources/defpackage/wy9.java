package defpackage;

import org.telegram.messenger.voip.Instance;
public final class wy9 implements Instance.OnStateUpdatedListener {
    public final yy9 a;

    public wy9(yy9 yy9Var) {
        this.a = yy9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        zf4.b("[LivePlayer] connectionState = " + i);
        yy9 yy9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (yy9Var.G == z2) {
            return;
        }
        yy9Var.G = z2;
        bm.f3(new lg6(yy9Var, (byte) 3));
    }
}
