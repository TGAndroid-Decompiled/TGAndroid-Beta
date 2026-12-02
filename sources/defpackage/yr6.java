package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class yr6 extends PhoneStateListener {
    public final MediaController a;

    public yr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        ol.d3(new en3(this, i, (byte) 23));
    }
}
