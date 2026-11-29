package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class ww6 implements IBinder.DeathRecipient {
    public final tq6 a = new tq6(this);
    public zb3 b;
    public uq6 c;
    public final byte d;
    public final dq e;

    public ww6(dq dqVar, byte b) {
        this.d = b;
        this.e = dqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                zw6 zw6Var = (zw6) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                zw6Var.m0 = mediaDescriptionCompat;
                zw6Var.r();
                zw6Var.q(false);
                return;
            default:
                ux6 ux6Var = (ux6) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                ux6Var.c0 = mediaDescriptionCompat;
                ux6Var.f();
                ux6Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                zw6 zw6Var = (zw6) this.e;
                zw6Var.l0 = playbackStateCompat;
                zw6Var.q(false);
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
        dq dqVar = this.e;
        switch (b) {
            case 0:
                zw6 zw6Var = (zw6) dqVar;
                do4 do4Var = zw6Var.j0;
                if (do4Var != null) {
                    do4Var.g0(zw6Var.k0);
                    zw6Var.j0 = null;
                    return;
                }
                return;
            default:
                ux6 ux6Var = (ux6) dqVar;
                do4 do4Var2 = ux6Var.a0;
                if (do4Var2 != null) {
                    do4Var2.g0(ux6Var.b0);
                    ux6Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        zb3 zb3Var = this.b;
        if (zb3Var != null) {
            Message obtainMessage = zb3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            zb3 zb3Var = this.b;
            if (zb3Var != null) {
                zb3Var.b = false;
                zb3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        zb3 zb3Var2 = new zb3(this, handler.getLooper());
        this.b = zb3Var2;
        zb3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
