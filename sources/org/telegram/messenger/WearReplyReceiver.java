package org.telegram.messenger;

import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
public class WearReplyReceiver extends BroadcastReceiver {
    public static final int a = 0;

    public static void a(l5 l5Var, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        z77 z77Var;
        int i2 = l5Var.a;
        z77 z77Var2 = null;
        if (i != 0) {
            fac facVar = new fac();
            facVar.message = "";
            facVar.id = i;
            facVar.peer_id = gg7.w1(i2).C1(j);
            z77Var = new z77(i2, facVar, false, false);
        } else {
            z77Var = null;
        }
        int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i3 != 0) {
            fac facVar2 = new fac();
            facVar2.message = "";
            facVar2.id = (int) j2;
            facVar2.peer_id = gg7.w1(i2).C1(j);
            gac gacVar = new gac();
            facVar2.action = gacVar;
            gacVar.title = "";
            z77Var2 = new z77(i2, facVar2, false, false);
        }
        hba.B(i2).q0(fba.d(charSequence.toString(), j, z77Var, z77Var2, null, true, null, null, null, true, 0, 0, null, false));
        if (iArr != null && iArr.length > 0) {
            ArrayList arrayList = new ArrayList(iArr.length);
            int length = iArr.length;
            int i4 = 0;
            while (i4 < length) {
                i4 = zo6.h(iArr[i4], i4, 1, arrayList);
            }
            wi7 c0 = wi7.c0(i2);
            if (!arrayList.isEmpty()) {
                c0.a.b(new di7(c0, arrayList, j, (byte) 0));
            }
        }
        if (i3 == 0) {
            gg7.w1(i2).u3(j, i, i, 0, false, j2, 0, true, 0);
        }
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        a.v();
        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
        if (resultsFromIntent != null) {
            final CharSequence charSequence = resultsFromIntent.getCharSequence("extra_voice_reply");
            if (!TextUtils.isEmpty(charSequence)) {
                final long longExtra = intent.getLongExtra("dialog_id", 0L);
                final int intExtra = intent.getIntExtra("max_id", 0);
                final long longExtra2 = intent.getLongExtra("topic_id", 0L);
                int intExtra2 = intent.getIntExtra("currentAccount", 0);
                final int[] intArrayExtra = intent.getIntArrayExtra("voice_msg_ids");
                if (longExtra != 0 && intExtra != 0 && zhf.q(intExtra2)) {
                    final l5 a2 = l5.a(intExtra2);
                    if (nth.D(longExtra)) {
                        if (gg7.w1(a2.a).b2(Long.valueOf(longExtra)) == null) {
                            Utilities.e.b(new Runnable(this) {
                                public final WearReplyReceiver b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    switch (r10) {
                                        case 0:
                                            int i = WearReplyReceiver.a;
                                            l5 l5Var = a2;
                                            wi7 c0 = wi7.c0(l5Var.a);
                                            long j = longExtra;
                                            pm.h3(new pd7(this.b, l5Var, c0.l0(j), charSequence, j, longExtra2, intExtra, intArrayExtra));
                                            return;
                                        default:
                                            int i2 = WearReplyReceiver.a;
                                            l5 l5Var2 = a2;
                                            wi7 c02 = wi7.c0(l5Var2.a);
                                            long j2 = longExtra;
                                            pm.h3(new pd7(this.b, l5Var2, c02.S(-j2), charSequence, j2, longExtra2, intExtra, intArrayExtra));
                                            return;
                                    }
                                }
                            });
                            return;
                        }
                    } else if (nth.y(longExtra) && gg7.w1(a2.a).O0(Long.valueOf(-longExtra)) == null) {
                        Utilities.e.b(new Runnable(this) {
                            public final WearReplyReceiver b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                switch (r10) {
                                    case 0:
                                        int i = WearReplyReceiver.a;
                                        l5 l5Var = a2;
                                        wi7 c0 = wi7.c0(l5Var.a);
                                        long j = longExtra;
                                        pm.h3(new pd7(this.b, l5Var, c0.l0(j), charSequence, j, longExtra2, intExtra, intArrayExtra));
                                        return;
                                    default:
                                        int i2 = WearReplyReceiver.a;
                                        l5 l5Var2 = a2;
                                        wi7 c02 = wi7.c0(l5Var2.a);
                                        long j2 = longExtra;
                                        pm.h3(new pd7(this.b, l5Var2, c02.S(-j2), charSequence, j2, longExtra2, intExtra, intArrayExtra));
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    a(a2, charSequence, longExtra, longExtra2, intExtra, intArrayExtra);
                }
            }
        }
    }
}
