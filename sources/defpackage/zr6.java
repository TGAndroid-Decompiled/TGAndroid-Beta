package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class zr6 extends PhoneStateListener {
    public final MediaController a;

    public zr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        pl.e3(new fn3(this, i, (byte) 23));
    }
}
