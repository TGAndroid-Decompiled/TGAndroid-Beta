package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class vy9 implements VideoSink {
    public volatile bm8 a;
    public volatile ouc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final mw9 f = new mw9(this, (byte) 5);
    public final yy9 h;

    public vy9(yy9 yy9Var) {
        this.h = yy9Var;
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
            am.f3(this.f);
        }
        bm8 bm8Var = this.a;
        ouc oucVar = this.b;
        if (bm8Var != null) {
            bm8Var.onFrame(videoFrame);
        }
        if (oucVar != null) {
            oucVar.onFrame(videoFrame);
        }
    }
}
