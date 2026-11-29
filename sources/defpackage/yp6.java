package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class yp6 extends PhoneStateListener {
    public final MediaController a;

    public yp6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        hm.c3(new om3(this, i, (byte) 22));
    }
}
