package defpackage;

import org.webrtc.RendererCommon;
public final class y5d implements RendererCommon.RendererEvents {
    public final h6d a;

    public y5d(h6d h6dVar) {
        this.a = h6dVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        cn.g3(new ulc(this, (byte) 29));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cn.g3(new ebb((byte) 13));
    }
}
