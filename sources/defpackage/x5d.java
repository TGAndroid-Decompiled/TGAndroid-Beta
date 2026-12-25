package defpackage;

import org.webrtc.RendererCommon;
public final class x5d implements RendererCommon.RendererEvents {
    public final h6d a;

    public x5d(h6d h6dVar) {
        this.a = h6dVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        cn.g3(new ulc(this, (byte) 28));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
