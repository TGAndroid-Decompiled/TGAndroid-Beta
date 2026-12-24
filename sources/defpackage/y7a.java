package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class y7a implements e31, NativeInstance.BroadcastStateCallback {
    public final e8a a;
    public final NativeInstance b;

    public y7a(e8a e8aVar, NativeInstance nativeInstance) {
        this.a = e8aVar;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        cn.g3(new fd1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        cn.g3(new hw9(this.a, this.b, (byte) 17));
    }
}
