package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class x00 extends AudioDeviceCallback {
    public final z00 a;

    public x00(z00 z00Var) {
        this.a = z00Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        z00 z00Var = this.a;
        if (dkc.l(audioDeviceInfoArr, (AudioDeviceInfo) z00Var.s)) {
            z00Var.s = null;
        }
        z00Var.o();
    }
}
