package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class yy9 extends VoIPService.ProxyVideoSink {
    public final bz9 a;

    public yy9(bz9 bz9Var) {
        this.a = bz9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            bm.f3(new iv9(this, (byte) 4));
        }
    }
}
