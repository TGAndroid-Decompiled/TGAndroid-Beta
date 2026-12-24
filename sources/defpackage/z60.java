package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class z60 {
    public final AudioTrack a;
    public final ew6 b;
    public final Handler c;
    public x60 d;

    public z60(AudioTrack audioTrack, ew6 ew6Var) {
        this.a = audioTrack;
        this.b = ew6Var;
        Handler r = ayc.r(null);
        this.c = r;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final z60 z60Var = z60.this;
                if (z60Var.d == null) {
                    return;
                }
                lg0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        z60.this.a(audioRouting);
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
            this.c.post(new a30(this, routedDevice, (byte) 5));
        }
    }

    public final void b() {
        x60 x60Var = this.d;
        x60Var.getClass();
        this.a.removeOnRoutingChangedListener(x60Var);
        this.d = null;
    }
}
