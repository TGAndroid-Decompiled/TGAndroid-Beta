package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class z50 {
    public final AudioTrack a;
    public final uu6 b;
    public final Handler c;
    public x50 d;

    public z50(AudioTrack audioTrack, uu6 uu6Var) {
        this.a = audioTrack;
        this.b = uu6Var;
        Handler r = ovc.r(null);
        this.c = r;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final z50 z50Var = z50.this;
                if (z50Var.d == null) {
                    return;
                }
                lf0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        z50.this.a(audioRouting);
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
            this.c.post(new n40(this, routedDevice, (byte) 4));
        }
    }

    public final void b() {
        x50 x50Var = this.d;
        x50Var.getClass();
        this.a.removeOnRoutingChangedListener(x50Var);
        this.d = null;
    }
}
