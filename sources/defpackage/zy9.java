package defpackage;

import org.telegram.messenger.voip.Instance;
public final class zy9 implements Instance.OnStateUpdatedListener {
    public final bz9 a;

    public zy9(bz9 bz9Var) {
        this.a = bz9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        bg4.b("[LivePlayer] connectionState = " + i);
        bz9 bz9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (bz9Var.G == z2) {
            return;
        }
        bz9Var.G = z2;
        bm.f3(new ng6(bz9Var, (byte) 3));
    }
}
