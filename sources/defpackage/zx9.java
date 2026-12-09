package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class zx9 extends VoIPService.ProxyVideoSink {
    public final cy9 a;

    public zx9(cy9 cy9Var) {
        this.a = cy9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            bm.f3(new ku9(this, (byte) 3));
        }
    }
}
