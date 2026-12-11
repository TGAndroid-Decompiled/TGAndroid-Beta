package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class y00 extends BroadcastReceiver {
    public final v84 a;
    public final gpb b;
    public final hl4 c;

    public y00(hl4 hl4Var, gpb gpbVar, v84 v84Var) {
        this.c = hl4Var;
        this.b = gpbVar;
        this.a = v84Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new tz(this, (byte) 3));
        }
    }
}
