package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class yt9 implements VideoSink {
    public volatile vg8 a;
    public volatile jpc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final j89 f = new j89(this, (byte) 24);
    public final bu9 h;

    public yt9(bu9 bu9Var) {
        this.h = bu9Var;
    }

    public final boolean a(long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.e < j) {
            if (elapsedRealtime - j >= 700) {
                return false;
            }
            return true;
        } else if (elapsedRealtime - this.e >= 5000) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.e > 5000) {
            z = true;
        } else {
            z = false;
        }
        this.e = elapsedRealtime;
        int rotatedWidth = videoFrame.getRotatedWidth();
        int rotatedHeight = videoFrame.getRotatedHeight();
        if (rotatedWidth != this.c || rotatedHeight != this.d || z) {
            this.c = rotatedWidth;
            this.d = rotatedHeight;
            hm.c3(this.f);
        }
        vg8 vg8Var = this.a;
        jpc jpcVar = this.b;
        if (vg8Var != null) {
            vg8Var.onFrame(videoFrame);
        }
        if (jpcVar != null) {
            jpcVar.onFrame(videoFrame);
        }
    }
}
