package org.telegram.messenger.video;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public class VideoPlayerRewinder {
    private boolean fastSeeking;
    private VideoFramesRewinder framesRewinder;
    private long rewindBackSeekLastPlayerPosition;
    public boolean rewindByBackSeek;
    public int rewindCount;
    private boolean rewindForward;
    private long rewindLastTime;
    private long rewindLastUpdatePlayerTime;
    public boolean rewinding;
    private v1a seekSpeedDrawable;
    private long startRewindFrom;
    private Runnable updateRewindRunnable;
    private float value;
    private mic videoPlayer;
    private boolean wasMuted;
    private boolean wasPaused;
    private ag8 webView;
    private float x;
    private long rewindBackSeekPlayerPosition = -1;
    private float playSpeed = 1.0f;
    private final Runnable backSeek = new Runnable() {
        {
            VideoPlayerRewinder.this = this;
        }

        @Override
        public void run() {
            if (VideoPlayerRewinder.this.videoPlayer != null || VideoPlayerRewinder.this.webView != null) {
                long duration = VideoPlayerRewinder.this.getDuration();
                if (duration != 0 && duration != -9223372036854775807L) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - VideoPlayerRewinder.this.rewindLastTime;
                    VideoPlayerRewinder.this.rewindLastTime = currentTimeMillis;
                    float max = Math.max(0.0f, VideoPlayerRewinder.this.playSpeed * (-VideoPlayerRewinder.this.getRewindSpeed()));
                    VideoPlayerRewinder.this.rewindBackSeekPlayerPosition -= ((float) j) * max;
                    VideoPlayerRewinder videoPlayerRewinder = VideoPlayerRewinder.this;
                    videoPlayerRewinder.rewindBackSeekPlayerPosition = Utilities.k(videoPlayerRewinder.rewindBackSeekPlayerPosition, duration, 0L);
                    VideoPlayerRewinder videoPlayerRewinder2 = VideoPlayerRewinder.this;
                    if (videoPlayerRewinder2.rewindByBackSeek && videoPlayerRewinder2.getCurrentPosition() > VideoPlayerRewinder.this.rewindBackSeekPlayerPosition && VideoPlayerRewinder.this.rewindLastTime - VideoPlayerRewinder.this.rewindLastUpdatePlayerTime > 10) {
                        VideoPlayerRewinder videoPlayerRewinder3 = VideoPlayerRewinder.this;
                        videoPlayerRewinder3.rewindLastUpdatePlayerTime = videoPlayerRewinder3.rewindLastTime;
                        VideoFramesRewinder videoFramesRewinder = VideoPlayerRewinder.this.framesRewinder;
                        VideoPlayerRewinder videoPlayerRewinder4 = VideoPlayerRewinder.this;
                        if (videoFramesRewinder == null) {
                            videoPlayerRewinder4.seekTo(videoPlayerRewinder4.rewindBackSeekPlayerPosition, false);
                        } else {
                            videoPlayerRewinder4.framesRewinder.seek(VideoPlayerRewinder.this.rewindBackSeekPlayerPosition, Math.abs(max));
                        }
                    }
                    long j2 = VideoPlayerRewinder.this.rewindBackSeekPlayerPosition - VideoPlayerRewinder.this.startRewindFrom;
                    float duration2 = ((float) VideoPlayerRewinder.this.rewindBackSeekPlayerPosition) / ((float) VideoPlayerRewinder.this.getDuration());
                    VideoPlayerRewinder videoPlayerRewinder5 = VideoPlayerRewinder.this;
                    videoPlayerRewinder5.updateRewindProgressUi(j2, duration2, videoPlayerRewinder5.rewindByBackSeek);
                    if (VideoPlayerRewinder.this.rewindBackSeekPlayerPosition == 0 || VideoPlayerRewinder.this.rewindBackSeekPlayerPosition >= duration) {
                        VideoPlayerRewinder videoPlayerRewinder6 = VideoPlayerRewinder.this;
                        if (videoPlayerRewinder6.rewindByBackSeek) {
                            videoPlayerRewinder6.rewindLastUpdatePlayerTime = videoPlayerRewinder6.rewindLastTime;
                            VideoPlayerRewinder videoPlayerRewinder7 = VideoPlayerRewinder.this;
                            videoPlayerRewinder7.seekTo(videoPlayerRewinder7.rewindBackSeekPlayerPosition, false);
                        }
                        VideoPlayerRewinder.this.cancelRewind();
                    }
                    VideoPlayerRewinder videoPlayerRewinder8 = VideoPlayerRewinder.this;
                    if (videoPlayerRewinder8.rewinding && videoPlayerRewinder8.getRewindSpeed() < 0.0f) {
                        hm.d3(VideoPlayerRewinder.this.backSeek, 16L);
                        return;
                    }
                    return;
                }
                VideoPlayerRewinder.this.rewindLastTime = System.currentTimeMillis();
            }
        }
    };

    public VideoPlayerRewinder(VideoFramesRewinder videoFramesRewinder) {
        this.framesRewinder = videoFramesRewinder;
    }

    public long getCurrentPosition() {
        ag8 ag8Var = this.webView;
        if (ag8Var != null) {
            return ag8Var.getCurrentPosition();
        }
        mic micVar = this.videoPlayer;
        if (micVar == null) {
            return 0L;
        }
        return micVar.S();
    }

    public long getDuration() {
        ag8 ag8Var = this.webView;
        if (ag8Var != null) {
            return ag8Var.getVideoDuration();
        }
        mic micVar = this.videoPlayer;
        if (micVar == null) {
            return 0L;
        }
        return micVar.U();
    }

    private boolean isPlaying() {
        ag8 ag8Var = this.webView;
        if (ag8Var != null) {
            return ag8Var.H;
        }
        mic micVar = this.videoPlayer;
        if (micVar == null) {
            return false;
        }
        return micVar.c0();
    }

    public void lambda$cancelRewind$1() {
        VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
        if (videoFramesRewinder != null) {
            videoFramesRewinder.release();
        }
    }

    public void lambda$updateRewindSpeed$0() {
        VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
        if (videoFramesRewinder != null) {
            videoFramesRewinder.clearCurrent();
        }
    }

    public void seekTo(long j, boolean z) {
        ag8 ag8Var = this.webView;
        if (ag8Var != null) {
            ag8Var.i(j);
        } else {
            mic micVar = this.videoPlayer;
            if (micVar != null) {
                micVar.p0(j, z);
            }
        }
        this.rewindBackSeekLastPlayerPosition = j;
    }

    private void setMuted(boolean z) {
        mic micVar = this.videoPlayer;
        if (micVar != null) {
            micVar.s0(z);
        }
    }

    private void setPaused(boolean z) {
        ag8 ag8Var = this.webView;
        if (ag8Var != null) {
            if (z) {
                ag8Var.e();
                return;
            } else {
                ag8Var.f();
                return;
            }
        }
        mic micVar = this.videoPlayer;
        if (micVar != null) {
            if (z) {
                micVar.f0();
            } else {
                micVar.g0();
            }
        }
    }

    private void setPlaybackSpeed(float f) {
        ag8 ag8Var = this.webView;
        if (ag8Var != null) {
            ag8Var.setPlaybackSpeed(f);
            return;
        }
        mic micVar = this.videoPlayer;
        if (micVar == null) {
            return;
        }
        micVar.u0(f);
    }

    public void cancelRewind() {
        boolean z;
        if (this.rewinding) {
            this.rewinding = false;
            this.fastSeeking = false;
            mic micVar = this.videoPlayer;
            if (micVar == null && this.webView == null) {
                z = false;
            } else {
                if (this.rewindByBackSeek) {
                    if (micVar != null && this.framesRewinder != null) {
                        z = true;
                        micVar.q0(this.rewindBackSeekPlayerPosition, false, new sic(this, (byte) 1));
                        setPlaybackSpeed(this.playSpeed);
                    } else {
                        seekTo(this.rewindBackSeekPlayerPosition, false);
                    }
                } else {
                    seekTo(getCurrentPosition(), false);
                }
                z = false;
                setPlaybackSpeed(this.playSpeed);
            }
            setMuted(this.wasMuted);
            setPaused(this.wasPaused);
            hm.r(this.backSeek);
            VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
            if (videoFramesRewinder != null && !z) {
                videoFramesRewinder.release();
            }
            Runnable runnable = this.updateRewindRunnable;
            if (runnable != null) {
                hm.r(runnable);
                this.updateRewindRunnable = null;
            }
            onRewindCanceled();
            v1a v1aVar = this.seekSpeedDrawable;
            if (v1aVar != null) {
                v1aVar.b(false);
            }
        }
    }

    public float getRewindSpeed() {
        float f = this.value;
        if (f < 0.4f) {
            f -= 1.9f;
        }
        return Utilities.i(f, 10.0f, -6.0f);
    }

    public float getValueBySpeed(float f) {
        if (f < -1.5f) {
            return f + 1.9f;
        }
        return f;
    }

    public float getVideoProgress() {
        return ((float) this.rewindBackSeekPlayerPosition) / ((float) getDuration());
    }

    public void setX(float f) {
        this.value -= (this.x - f) / hm.L(40.0f);
        this.x = f;
        v1a v1aVar = this.seekSpeedDrawable;
        if (v1aVar != null) {
            v1aVar.c(true, getRewindSpeed());
        }
        updateRewindSpeed();
    }

    public void startRewind(defpackage.mic r4, boolean r5, float r6, float r7, defpackage.v1a r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.VideoPlayerRewinder.startRewind(mic, boolean, float, float, v1a):void");
    }

    public void updateRewindSpeed() {
        mic micVar;
        File file;
        float rewindSpeed = getRewindSpeed();
        int i = (rewindSpeed > 0.0f ? 1 : (rewindSpeed == 0.0f ? 0 : -1));
        boolean z = this.rewindByBackSeek;
        boolean z2 = true;
        if (i < 0) {
            if (!z) {
                this.rewindByBackSeek = true;
                this.rewindBackSeekPlayerPosition = getCurrentPosition();
                this.rewindLastTime = System.currentTimeMillis();
                hm.c3(this.backSeek);
                setMuted(true);
                setPaused(true);
                setPlaybackSpeed(this.playSpeed);
                VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
                if (videoFramesRewinder != null && !videoFramesRewinder.isReady() && (micVar = this.videoPlayer) != null) {
                    VideoFramesRewinder videoFramesRewinder2 = this.framesRewinder;
                    ArrayList arrayList = micVar.O;
                    if (arrayList != null) {
                        loop0: for (int size = arrayList.size() - 1; size >= 0; size--) {
                            ArrayList arrayList2 = ((jic) micVar.O.get(size)).d;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                lic licVar = (lic) obj;
                                if (!licVar.b()) {
                                    licVar.e(true);
                                }
                                if (licVar.b()) {
                                    file = new File(licVar.d.getPath());
                                    break loop0;
                                }
                            }
                        }
                    }
                    Uri uri = micVar.R;
                    if (uri != null && "file".equalsIgnoreCase(uri.getScheme())) {
                        file = new File(micVar.R.getPath());
                    } else {
                        file = null;
                    }
                    videoFramesRewinder2.setup(file);
                    return;
                }
                return;
            }
            return;
        }
        if (z) {
            this.rewindByBackSeek = false;
            hm.r(this.backSeek);
            if (!this.wasMuted && !this.wasPaused) {
                z2 = false;
            }
            setMuted(z2);
            setPaused(false);
            mic micVar2 = this.videoPlayer;
            if (micVar2 != null && this.framesRewinder != null) {
                long j = this.rewindBackSeekPlayerPosition;
                if (j >= 0) {
                    micVar2.q0(j, false, new sic(this, (byte) 0));
                }
            }
        }
        setPlaybackSpeed(this.playSpeed * rewindSpeed);
    }

    public void onRewindCanceled() {
    }

    public void onRewindStart(boolean z) {
    }

    public void updateRewindProgressUi(long j, float f, boolean z) {
    }

    public void startRewind(ag8 ag8Var, boolean z, float f, float f2, v1a v1aVar) {
        cancelRewind();
        this.videoPlayer = null;
        this.webView = null;
        VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
        if (videoFramesRewinder != null) {
            videoFramesRewinder.release();
        }
        this.rewindByBackSeek = z;
        this.rewinding = true;
        this.rewindBackSeekPlayerPosition = -1L;
        this.webView = ag8Var;
        this.seekSpeedDrawable = v1aVar;
        this.playSpeed = f2;
        this.wasMuted = false;
        this.wasPaused = (ag8Var == null || ag8Var.H) ? false : true;
        this.fastSeeking = false;
        this.rewindLastUpdatePlayerTime = 0L;
        this.x = f;
        this.value = getValueBySpeed(z ? 2.0f : -2.0f);
        this.rewindBackSeekLastPlayerPosition = -100L;
        if (v1aVar != null) {
            v1aVar.c(false, getRewindSpeed());
            v1aVar.b(true);
        }
    }
}
