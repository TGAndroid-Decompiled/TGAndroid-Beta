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
public final class zu6 implements uj {
    public n64 F;
    public kp G;
    public kp H;
    public kp I;
    public ip4 J;
    public ip4 K;
    public ip4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final wc3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = rd0.a();
    public final pub f = new pub();
    public final nub h = new nub();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public zu6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        wc3 wc3Var = new wc3();
        this.c = wc3Var;
        wc3Var.d = this;
    }

    public static zu6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new zu6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(kp kpVar) {
        String str;
        if (kpVar != null) {
            String str2 = (String) kpVar.d;
            wc3 wc3Var = this.c;
            synchronized (wc3Var) {
                str = wc3Var.f;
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
                    zu6.this.e(build);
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

    public final void h(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void i(nu6 nu6Var) {
        this.N = nu6Var.a;
    }

    @Override
    public final void j(y93 y93Var) {
        this.P += y93Var.g;
        this.Q += y93Var.e;
    }

    @Override
    public final void k(defpackage.b74 r24, defpackage.uy6 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu6.k(b74, uy6):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(qub qubVar, z07 z07Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (z07Var == null || (b = qubVar.b(z07Var.a)) == -1) {
            return;
        }
        nub nubVar = this.h;
        int i = 0;
        qubVar.f(b, nubVar, false);
        int i2 = nubVar.c;
        pub pubVar = this.f;
        qubVar.n(i2, pubVar);
        eu6 eu6Var = pubVar.b.b;
        int i3 = 2;
        if (eu6Var != null) {
            int M = xec.M(eu6Var.a, eu6Var.b);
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
        if (pubVar.l != -9223372036854775807L && !pubVar.j && !pubVar.h && !pubVar.a()) {
            builder.setMediaDurationMillis(xec.i0(pubVar.l));
        }
        if (!pubVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(tj tjVar, int i, long j) {
        long longValue;
        z07 z07Var = tjVar.d;
        if (z07Var != null) {
            String d = this.c.d(tjVar.b, z07Var);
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
        z07 z07Var = tjVar.d;
        if (z07Var != null && z07Var.c()) {
            return;
        }
        c();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(tjVar.b, z07Var);
    }

    public final void p(tj tjVar, String str) {
        z07 z07Var = tjVar.d;
        if ((z07Var == null || !z07Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, ip4 ip4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (ip4Var != null) {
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
            String str2 = ip4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = ip4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = ip4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = ip4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = ip4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = ip4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = ip4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = ip4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = ip4Var.d;
            if (str5 != null) {
                String str6 = xec.a;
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
            float f = ip4Var.F;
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
                zu6.this.l(build);
            }
        });
    }

    @Override
    public final void s(xic xicVar) {
        kp kpVar = this.G;
        if (kpVar != null) {
            ip4 ip4Var = (ip4) kpVar.c;
            if (ip4Var.B == -1) {
                hp4 a = ip4Var.a();
                a.z = xicVar.a;
                a.A = xicVar.b;
                this.G = new kp(new ip4(a), kpVar.b, (String) kpVar.d);
            }
        }
    }

    @Override
    public final void u(n64 n64Var) {
        this.F = n64Var;
    }

    @Override
    public final void w(tj tjVar, nu6 nu6Var) {
        z07 z07Var = tjVar.d;
        if (z07Var != null) {
            ip4 ip4Var = nu6Var.c;
            ip4Var.getClass();
            int i = nu6Var.d;
            qub qubVar = tjVar.b;
            z07Var.getClass();
            kp kpVar = new kp(ip4Var, i, this.c.d(qubVar, z07Var));
            int i2 = nu6Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.I = kpVar;
                        return;
                    }
                } else {
                    this.H = kpVar;
                    return;
                }
            }
            this.G = kpVar;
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
