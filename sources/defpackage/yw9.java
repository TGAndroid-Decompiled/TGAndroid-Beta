package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class yw9 implements j11, NativeInstance.BroadcastStateCallback {
    public final fx9 a;
    public final NativeInstance b;

    public yw9(fx9 fx9Var, NativeInstance nativeInstance) {
        this.a = fx9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        ul.e3(new hb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        ul.e3(new si9(this.a, this.b, (byte) 21));
    }
}
