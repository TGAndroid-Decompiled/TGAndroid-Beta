package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class z00 extends BroadcastReceiver {
    public final m94 a;
    public final crb b;
    public final wl4 c;

    public z00(wl4 wl4Var, crb crbVar, m94 m94Var) {
        this.c = wl4Var;
        this.b = crbVar;
        this.a = m94Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new uz(this, (byte) 3));
        }
    }
}
