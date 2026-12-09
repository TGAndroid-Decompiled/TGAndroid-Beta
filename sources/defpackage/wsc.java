package defpackage;

import org.webrtc.RendererCommon;
public final class wsc implements RendererCommon.RendererEvents {
    public final etc a;

    public wsc(etc etcVar) {
        this.a = etcVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.f3(new inc(this, (byte) 11));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new mta((byte) 15));
    }
}
