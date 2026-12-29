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
        if (longExtra != 0 && intExtra != 0 && t9f.q(intExtra2)) {
            final j5 a2 = j5.a(intExtra2);
            if (gj3.D(longExtra)) {
                if (mk7.w1(a2.a).b2(Long.valueOf(longExtra)) == null) {
                    Utilities.e.b(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r6) {
                                case 0:
                                    int i = AutoMessageHeardReceiver.a;
                                    j5 j5Var = a2;
                                    cn7 c0 = cn7.c0(j5Var.a);
                                    long j = longExtra;
                                    nm.h3(new e90(j5Var, c0.l0(j), intExtra2, j, intExtra, (byte) 0));
                                    return;
                                default:
                                    int i2 = AutoMessageHeardReceiver.a;
                                    j5 j5Var2 = a2;
                                    cn7 c02 = cn7.c0(j5Var2.a);
                                    long j2 = longExtra;
                                    nm.h3(new e90(j5Var2, c02.S(-j2), intExtra2, j2, intExtra, (byte) 1));
                                    return;
                            }
                        }
                    });
                    return;
                }
            } else if (gj3.y(longExtra) && mk7.w1(a2.a).O0(Long.valueOf(-longExtra)) == null) {
                Utilities.e.b(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r6) {
                            case 0:
                                int i = AutoMessageHeardReceiver.a;
                                j5 j5Var = a2;
                                cn7 c0 = cn7.c0(j5Var.a);
                                long j = longExtra;
                                nm.h3(new e90(j5Var, c0.l0(j), intExtra2, j, intExtra, (byte) 0));
                                return;
                            default:
                                int i2 = AutoMessageHeardReceiver.a;
                                j5 j5Var2 = a2;
                                cn7 c02 = cn7.c0(j5Var2.a);
                                long j2 = longExtra;
                                nm.h3(new e90(j5Var2, c02.S(-j2), intExtra2, j2, intExtra, (byte) 1));
                                return;
                        }
                    }
                });
                return;
            }
            mk7.w1(intExtra2).u3(longExtra, intExtra, intExtra, 0, false, 0L, 0, true, 0);
            mk7.w1(intExtra2).E3(longExtra, 0L);
        }
    }
}
