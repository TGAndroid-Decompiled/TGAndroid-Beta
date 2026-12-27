package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.AutoMessageHeardReceiver;
public class AutoMessageHeardReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        a.v();
        final long longExtra = intent.getLongExtra("dialog_id", 0L);
        final int intExtra = intent.getIntExtra("max_id", 0);
        final int intExtra2 = intent.getIntExtra("currentAccount", 0);
        if (longExtra != 0 && intExtra != 0 && mfe.q(intExtra2)) {
            final k5 a2 = k5.a(intExtra2);
            if (dm3.D(longExtra)) {
                if (kq7.w1(a2.a).b2(Long.valueOf(longExtra)) == null) {
                    Utilities.e.b(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r6) {
                                case 0:
                                    int i = AutoMessageHeardReceiver.a;
                                    k5 k5Var = a2;
                                    at7 b0 = at7.b0(k5Var.a);
                                    long j = longExtra;
                                    an.h3(new u90(k5Var, b0.k0(j), intExtra2, j, intExtra, (byte) 0));
                                    return;
                                default:
                                    int i2 = AutoMessageHeardReceiver.a;
                                    k5 k5Var2 = a2;
                                    at7 b02 = at7.b0(k5Var2.a);
                                    long j2 = longExtra;
                                    an.h3(new u90(k5Var2, b02.R(-j2), intExtra2, j2, intExtra, (byte) 1));
                                    return;
                            }
                        }
                    });
                    return;
                }
            } else if (dm3.y(longExtra) && kq7.w1(a2.a).O0(Long.valueOf(-longExtra)) == null) {
                Utilities.e.b(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r6) {
                            case 0:
                                int i = AutoMessageHeardReceiver.a;
                                k5 k5Var = a2;
                                at7 b0 = at7.b0(k5Var.a);
                                long j = longExtra;
                                an.h3(new u90(k5Var, b0.k0(j), intExtra2, j, intExtra, (byte) 0));
                                return;
                            default:
                                int i2 = AutoMessageHeardReceiver.a;
                                k5 k5Var2 = a2;
                                at7 b02 = at7.b0(k5Var2.a);
                                long j2 = longExtra;
                                an.h3(new u90(k5Var2, b02.R(-j2), intExtra2, j2, intExtra, (byte) 1));
                                return;
                        }
                    }
                });
                return;
            }
            kq7.w1(intExtra2).w3(longExtra, intExtra, intExtra, 0, false, 0L, 0, true, 0);
            kq7.w1(intExtra2).G3(longExtra, 0L);
        }
    }
}
