package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class yx9 implements VideoSink {
    public volatile xk8 a;
    public volatile ytc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ax9 f = new ax9(this, (byte) 1);
    public final by9 h;

    public yx9(by9 by9Var) {
        this.h = by9Var;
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
            pl.e3(this.f);
        }
        xk8 xk8Var = this.a;
        ytc ytcVar = this.b;
        if (xk8Var != null) {
            xk8Var.onFrame(videoFrame);
        }
        if (ytcVar != null) {
            ytcVar.onFrame(videoFrame);
        }
    }
}
