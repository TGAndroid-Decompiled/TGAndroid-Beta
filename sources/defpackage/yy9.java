package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class yy9 implements o11, NativeInstance.BroadcastStateCallback {
    public final ez9 a;
    public final NativeInstance b;

    public yy9(ez9 ez9Var, NativeInstance nativeInstance) {
        this.a = ez9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.f3(new pb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new wy9(this.a, this.b, (byte) 0));
    }
}
