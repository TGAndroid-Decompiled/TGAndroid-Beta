package org.telegram.messenger;

import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public class WearReplyReceiver extends BroadcastReceiver {
    public static final int a = 0;

    public static void a(j5 j5Var, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        dc7 dc7Var;
        int i2 = j5Var.a;
        dc7 dc7Var2 = null;
        if (i != 0) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = i;
            tL_message.peer_id = mk7.w1(i2).C1(j);
            dc7Var = new dc7(i2, tL_message, false, false);
        } else {
            dc7Var = null;
        }
        int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i3 != 0) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            tL_message2.message = "";
            tL_message2.id = (int) j2;
            tL_message2.peer_id = mk7.w1(i2).C1(j);
            aec aecVar = new aec();
            tL_message2.action = aecVar;
            aecVar.title = "";
            dc7Var2 = new dc7(i2, tL_message2, false, false);
        }
        oha.B(i2).q0(mha.c(charSequence.toString(), j, dc7Var, dc7Var2, null, true, null, null, null, true, 0, 0, null, false));
        if (iArr != null && iArr.length > 0) {
            ArrayList arrayList = new ArrayList(iArr.length);
            int length = iArr.length;
            int i4 = 0;
            while (i4 < length) {
                i4 = zt6.g(iArr[i4], i4, 1, arrayList);
            }
            cn7 c0 = cn7.c0(i2);
            if (!arrayList.isEmpty()) {
                c0.a.b(new im7(c0, arrayList, j, (byte) 0));
            }
        }
        if (i3 == 0) {
            mk7.w1(i2).u3(j, i, i, 0, false, j2, 0, true, 0);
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
                if (longExtra != 0 && intExtra != 0 && t9f.q(intExtra2)) {
                    final j5 a2 = j5.a(intExtra2);
                    if (gj3.D(longExtra)) {
                        if (mk7.w1(a2.a).b2(Long.valueOf(longExtra)) == null) {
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
                                            j5 j5Var = a2;
                                            cn7 c0 = cn7.c0(j5Var.a);
                                            long j = longExtra;
                                            nm.h3(new uh7(this.b, j5Var, c0.l0(j), charSequence, j, longExtra2, intExtra, intArrayExtra));
                                            return;
                                        default:
                                            int i2 = WearReplyReceiver.a;
                                            j5 j5Var2 = a2;
                                            cn7 c02 = cn7.c0(j5Var2.a);
                                            long j2 = longExtra;
                                            nm.h3(new uh7(this.b, j5Var2, c02.S(-j2), charSequence, j2, longExtra2, intExtra, intArrayExtra));
                                            return;
                                    }
                                }
                            });
                            return;
                        }
                    } else if (gj3.y(longExtra) && mk7.w1(a2.a).O0(Long.valueOf(-longExtra)) == null) {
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
                                        j5 j5Var = a2;
                                        cn7 c0 = cn7.c0(j5Var.a);
                                        long j = longExtra;
                                        nm.h3(new uh7(this.b, j5Var, c0.l0(j), charSequence, j, longExtra2, intExtra, intArrayExtra));
                                        return;
                                    default:
                                        int i2 = WearReplyReceiver.a;
                                        j5 j5Var2 = a2;
                                        cn7 c02 = cn7.c0(j5Var2.a);
                                        long j2 = longExtra;
                                        nm.h3(new uh7(this.b, j5Var2, c02.S(-j2), charSequence, j2, longExtra2, intExtra, intArrayExtra));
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
