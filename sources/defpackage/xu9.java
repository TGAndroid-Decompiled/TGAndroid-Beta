package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class xu9 implements VideoSink {
    public volatile uh8 a;
    public volatile jqc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final j99 f = new j99(this, (byte) 23);
    public final av9 h;

    public xu9(av9 av9Var) {
        this.h = av9Var;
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
            hl.d3(this.f);
        }
        uh8 uh8Var = this.a;
        jqc jqcVar = this.b;
        if (uh8Var != null) {
            uh8Var.onFrame(videoFrame);
        }
        if (jqcVar != null) {
            jqcVar.onFrame(videoFrame);
        }
    }
}
