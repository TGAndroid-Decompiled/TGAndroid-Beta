package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class z00 extends BroadcastReceiver {
    public final j94 a;
    public final rqb b;
    public final tl4 c;

    public z00(tl4 tl4Var, rqb rqbVar, j94 j94Var) {
        this.c = tl4Var;
        this.b = rqbVar;
        this.a = j94Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new uz(this, (byte) 3));
        }
    }
}
