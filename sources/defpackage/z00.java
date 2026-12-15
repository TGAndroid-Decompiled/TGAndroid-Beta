package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class z00 extends BroadcastReceiver {
    public final l94 a;
    public final yqb b;
    public final vl4 c;

    public z00(vl4 vl4Var, yqb yqbVar, l94 l94Var) {
        this.c = vl4Var;
        this.b = yqbVar;
        this.a = l94Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new uz(this, (byte) 3));
        }
    }
}
