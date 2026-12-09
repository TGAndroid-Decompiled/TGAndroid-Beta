package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class z00 extends BroadcastReceiver {
    public final w84 a;
    public final kpb b;
    public final hl4 c;

    public z00(hl4 hl4Var, kpb kpbVar, w84 w84Var) {
        this.c = hl4Var;
        this.b = kpbVar;
        this.a = w84Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new bz(this, (byte) 4));
        }
    }
}
