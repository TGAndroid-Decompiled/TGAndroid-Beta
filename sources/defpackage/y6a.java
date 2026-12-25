package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class y6a implements c31, NativeInstance.BroadcastStateCallback {
    public final e7a a;
    public final NativeInstance b;

    public y6a(e7a e7aVar, NativeInstance nativeInstance) {
        this.a = e7aVar;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        cn.g3(new dd1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        cn.g3(new qy9(this.a, this.b, (byte) 13));
    }
}
