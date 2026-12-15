package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class wy9 implements o11, NativeInstance.BroadcastStateCallback {
    public final cz9 a;
    public final NativeInstance b;

    public wy9(cz9 cz9Var, NativeInstance nativeInstance) {
        this.a = cz9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.f3(new pb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new uy9(this.a, this.b, (byte) 0));
    }
}
