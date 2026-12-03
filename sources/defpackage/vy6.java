package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class vy6 implements IBinder.DeathRecipient {
    public final us6 a = new us6(this);
    public rc3 b;
    public vs6 c;
    public final byte d;
    public final qp e;

    public vy6(qp qpVar, byte b) {
        this.d = b;
        this.e = qpVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        qp qpVar = this.e;
        switch (b) {
            case 0:
                yy6 yy6Var = (yy6) qpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                yy6Var.m0 = mediaDescriptionCompat;
                yy6Var.r();
                yy6Var.q(false);
                return;
            default:
                tz6 tz6Var = (tz6) qpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                tz6Var.c0 = mediaDescriptionCompat;
                tz6Var.f();
                tz6Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                yy6 yy6Var = (yy6) this.e;
                yy6Var.l0 = playbackStateCompat;
                yy6Var.q(false);
                return;
            default:
                return;
        }
    }

    @Override
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        qp qpVar = this.e;
        switch (b) {
            case 0:
                yy6 yy6Var = (yy6) qpVar;
                up4 up4Var = yy6Var.j0;
                if (up4Var != null) {
                    up4Var.g0(yy6Var.k0);
                    yy6Var.j0 = null;
                    return;
                }
                return;
            default:
                tz6 tz6Var = (tz6) qpVar;
                up4 up4Var2 = tz6Var.a0;
                if (up4Var2 != null) {
                    up4Var2.g0(tz6Var.b0);
                    tz6Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        rc3 rc3Var = this.b;
        if (rc3Var != null) {
            Message obtainMessage = rc3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            rc3 rc3Var = this.b;
            if (rc3Var != null) {
                rc3Var.b = false;
                rc3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        rc3 rc3Var2 = new rc3(this, handler.getLooper());
        this.b = rc3Var2;
        rc3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
