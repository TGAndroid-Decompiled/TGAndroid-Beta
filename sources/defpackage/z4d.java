package defpackage;

import org.webrtc.RendererCommon;
public final class z4d implements RendererCommon.RendererEvents {
    public final i5d a;

    public z4d(i5d i5dVar) {
        this.a = i5dVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        cm.f3(new noc(this, (byte) 23));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
