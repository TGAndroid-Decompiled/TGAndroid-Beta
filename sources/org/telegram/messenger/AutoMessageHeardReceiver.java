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
        if (longExtra != 0 && intExtra != 0 && zhf.q(intExtra2)) {
            final l5 a2 = l5.a(intExtra2);
            if (nth.D(longExtra)) {
                if (gg7.w1(a2.a).b2(Long.valueOf(longExtra)) == null) {
                    Utilities.e.b(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r6) {
                                case 0:
                                    int i = AutoMessageHeardReceiver.a;
                                    l5 l5Var = a2;
                                    wi7 c0 = wi7.c0(l5Var.a);
                                    long j = longExtra;
                                    pm.h3(new z80(l5Var, c0.l0(j), intExtra2, j, intExtra, (byte) 0));
                                    return;
                                default:
                                    int i2 = AutoMessageHeardReceiver.a;
                                    l5 l5Var2 = a2;
                                    wi7 c02 = wi7.c0(l5Var2.a);
                                    long j2 = longExtra;
                                    pm.h3(new z80(l5Var2, c02.S(-j2), intExtra2, j2, intExtra, (byte) 1));
                                    return;
                            }
                        }
                    });
                    return;
                }
            } else if (nth.y(longExtra) && gg7.w1(a2.a).O0(Long.valueOf(-longExtra)) == null) {
                Utilities.e.b(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r6) {
                            case 0:
                                int i = AutoMessageHeardReceiver.a;
                                l5 l5Var = a2;
                                wi7 c0 = wi7.c0(l5Var.a);
                                long j = longExtra;
                                pm.h3(new z80(l5Var, c0.l0(j), intExtra2, j, intExtra, (byte) 0));
                                return;
                            default:
                                int i2 = AutoMessageHeardReceiver.a;
                                l5 l5Var2 = a2;
                                wi7 c02 = wi7.c0(l5Var2.a);
                                long j2 = longExtra;
                                pm.h3(new z80(l5Var2, c02.S(-j2), intExtra2, j2, intExtra, (byte) 1));
                                return;
                        }
                    }
                });
                return;
            }
            gg7.w1(intExtra2).u3(longExtra, intExtra, intExtra, 0, false, 0L, 0, true, 0);
            gg7.w1(intExtra2).E3(longExtra, 0L);
        }
    }
}
