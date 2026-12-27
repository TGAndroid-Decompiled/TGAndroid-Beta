package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class x60 {
    public final AudioTrack a;
    public final xv6 b;
    public final Handler c;
    public v60 d;

    public x60(AudioTrack audioTrack, xv6 xv6Var) {
        this.a = audioTrack;
        this.b = xv6Var;
        Handler r = ghe.r(null);
        this.c = r;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final x60 x60Var = x60.this;
                if (x60Var.d == null) {
                    return;
                }
                ig0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        x60.this.a(audioRouting);
                    }
                });
            }
        };
        this.d = r0;
        audioTrack.addOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) r0, r);
    }

    public final void a(AudioRouting audioRouting) {
        AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            this.c.post(new y20(this, routedDevice, (byte) 5));
        }
    }

    public final void b() {
        v60 v60Var = this.d;
        v60Var.getClass();
        this.a.removeOnRoutingChangedListener(v60Var);
        this.d = null;
    }
}
