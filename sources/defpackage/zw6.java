package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class zw6 implements uj {
    public k74 F;
    public jp G;
    public jp H;
    public jp I;
    public jq4 J;
    public jq4 K;
    public jq4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final td3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = be0.a();
    public final dxb f = new dxb();
    public final bxb h = new bxb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public zw6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        td3 td3Var = new td3();
        this.c = td3Var;
        td3Var.d = this;
    }

    public static zw6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new zw6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(jp jpVar) {
        String str;
        if (jpVar != null) {
            String str2 = (String) jpVar.d;
            td3 td3Var = this.c;
            synchronized (td3Var) {
                str = td3Var.f;
            }
            if (str2.equals(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        long longValue;
        long longValue2;
        int i;
        PlaybackMetrics.Builder builder = this.w;
        if (builder != null && this.S) {
            builder.setAudioUnderrunCount(this.R);
            this.w.setVideoFramesDropped(this.P);
            this.w.setVideoFramesPlayed(this.Q);
            Long l = (Long) this.n.get(this.s);
            PlaybackMetrics.Builder builder2 = this.w;
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            builder2.setNetworkTransferDurationMillis(longValue);
            Long l2 = (Long) this.r.get(this.s);
            PlaybackMetrics.Builder builder3 = this.w;
            if (l2 == null) {
                longValue2 = 0;
            } else {
                longValue2 = l2.longValue();
            }
            builder3.setNetworkBytesRead(longValue2);
            PlaybackMetrics.Builder builder4 = this.w;
            if (l2 != null && l2.longValue() > 0) {
                i = 1;
            } else {
                i = 0;
            }
            builder4.setStreamSource(i);
            final PlaybackMetrics build = this.w.build();
            this.b.execute(new Runnable() {
                @Override
                public final void run() {
                    zw6.this.e(build);
                }
            });
        }
        this.w = null;
        this.s = null;
        this.R = 0;
        this.P = 0;
        this.Q = 0;
        this.J = null;
        this.K = null;
        this.L = null;
        this.S = false;
    }

    public final LogSessionId d() {
        return this.d.getSessionId();
    }

    public final void e(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final void f(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final void g(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    @Override
    public final void h(mw6 mw6Var) {
        this.N = mw6Var.a;
    }

    public final void i(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void j(va3 va3Var) {
        this.P += va3Var.g;
        this.Q += va3Var.e;
    }

    @Override
    public final void k(defpackage.y74 r24, defpackage.t07 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw6.k(y74, t07):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(exb exbVar, y27 y27Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (y27Var == null || (b = exbVar.b(y27Var.a)) == -1) {
            return;
        }
        bxb bxbVar = this.h;
        int i = 0;
        exbVar.f(b, bxbVar, false);
        int i2 = bxbVar.c;
        dxb dxbVar = this.f;
        exbVar.n(i2, dxbVar);
        dw6 dw6Var = dxbVar.b.b;
        int i3 = 2;
        if (dw6Var != null) {
            int M = mhc.M(dw6Var.a, dw6Var.b);
            if (M != 0) {
                if (M != 1) {
                    if (M != 2) {
                        i = 1;
                    } else {
                        i = 4;
                    }
                } else {
                    i = 5;
                }
            } else {
                i = 3;
            }
        }
        builder.setStreamType(i);
        if (dxbVar.l != -9223372036854775807L && !dxbVar.j && !dxbVar.h && !dxbVar.a()) {
            builder.setMediaDurationMillis(mhc.i0(dxbVar.l));
        }
        if (!dxbVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(tj tjVar, int i, long j) {
        long longValue;
        y27 y27Var = tjVar.d;
        if (y27Var != null) {
            String d = this.c.d(tjVar.b, y27Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            long j2 = 0;
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            hashMap.put(d, Long.valueOf(longValue + j));
            if (l2 != null) {
                j2 = l2.longValue();
            }
            hashMap2.put(d, Long.valueOf(j2 + i));
        }
    }

    public final void o(tj tjVar, String str) {
        y27 y27Var = tjVar.d;
        if (y27Var != null && y27Var.c()) {
            return;
        }
        c();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(tjVar.b, y27Var);
    }

    public final void p(tj tjVar, String str) {
        y27 y27Var = tjVar.d;
        if ((y27Var == null || !y27Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, jq4 jq4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (jq4Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        i3 = 1;
                    } else {
                        i3 = 4;
                    }
                }
            } else {
                i3 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i3);
            String str2 = jq4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = jq4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = jq4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = jq4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = jq4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = jq4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = jq4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = jq4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = jq4Var.d;
            if (str5 != null) {
                String str6 = mhc.a;
                String[] split = str5.split("-", -1);
                String str7 = split[0];
                if (split.length >= 2) {
                    str = split[1];
                } else {
                    str = null;
                }
                Pair create = Pair.create(str7, str);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = jq4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() {
            @Override
            public final void run() {
                zw6.this.l(build);
            }
        });
    }

    @Override
    public final void s(nlc nlcVar) {
        jp jpVar = this.G;
        if (jpVar != null) {
            jq4 jq4Var = (jq4) jpVar.c;
            if (jq4Var.B == -1) {
                iq4 a = jq4Var.a();
                a.z = nlcVar.a;
                a.A = nlcVar.b;
                this.G = new jp(new jq4(a), jpVar.b, (String) jpVar.d);
            }
        }
    }

    @Override
    public final void u(k74 k74Var) {
        this.F = k74Var;
    }

    @Override
    public final void w(tj tjVar, mw6 mw6Var) {
        y27 y27Var = tjVar.d;
        if (y27Var != null) {
            jq4 jq4Var = mw6Var.c;
            jq4Var.getClass();
            int i = mw6Var.d;
            exb exbVar = tjVar.b;
            y27Var.getClass();
            jp jpVar = new jp(jq4Var, i, this.c.d(exbVar, y27Var));
            int i2 = mw6Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.I = jpVar;
                        return;
                    }
                } else {
                    this.H = jpVar;
                    return;
                }
            }
            this.G = jpVar;
        }
    }

    @Override
    public final void y(tj tjVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
    }
}
