package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class z07 implements IBinder.DeathRecipient {
    public final yu6 a = new yu6(this);
    public md3 b;
    public zu6 c;
    public final byte d;
    public final dq e;

    public z07(dq dqVar, byte b) {
        this.d = b;
        this.e = dqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                c17 c17Var = (c17) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                c17Var.m0 = mediaDescriptionCompat;
                c17Var.r();
                c17Var.q(false);
                return;
            default:
                x17 x17Var = (x17) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                x17Var.c0 = mediaDescriptionCompat;
                x17Var.f();
                x17Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                c17 c17Var = (c17) this.e;
                c17Var.l0 = playbackStateCompat;
                c17Var.q(false);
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
                c17 c17Var = (c17) dqVar;
                vt4 vt4Var = c17Var.j0;
                if (vt4Var != null) {
                    vt4Var.l0(c17Var.k0);
                    c17Var.j0 = null;
                    return;
                }
                return;
            default:
                x17 x17Var = (x17) dqVar;
                vt4 vt4Var2 = x17Var.a0;
                if (vt4Var2 != null) {
                    vt4Var2.l0(x17Var.b0);
                    x17Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        md3 md3Var = this.b;
        if (md3Var != null) {
            Message obtainMessage = md3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            md3 md3Var = this.b;
            if (md3Var != null) {
                md3Var.b = false;
                md3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        md3 md3Var2 = new md3(this, handler.getLooper());
        this.b = md3Var2;
        md3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
