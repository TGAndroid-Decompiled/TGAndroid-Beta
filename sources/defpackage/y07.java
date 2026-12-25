package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class y07 extends PhoneStateListener {
    public final MediaController a;

    public y07(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        cn.g3(new l53(this, i, (byte) 23));
    }
}
