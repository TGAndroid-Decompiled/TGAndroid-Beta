package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zgb implements Runnable {
    public final byte a;
    public final d01[] b;
    public final TL_stars.StarsTransaction c;
    public final long d;

    public zgb(d01[] d01VarArr, long j, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 3;
        this.b = d01VarArr;
        this.d = j;
        this.c = starsTransaction;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TL_stars.StarsTransaction starsTransaction = this.c;
        d01[] d01VarArr = this.b;
        switch (b) {
            case 0:
                d01VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T.presentFragment(rx1.qa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T.presentFragment(rx1.ra(j));
                        return;
                    }
                }
                return;
            case 1:
                d01VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T2.presentFragment(rx1.qa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T2.presentFragment(rx1.ra(j));
                        return;
                    }
                }
                return;
            case 2:
                d01VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T3.presentFragment(rx1.qa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T3.presentFragment(rx1.ra(j));
                        return;
                    }
                }
                return;
            case 3:
                d01VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -j);
                    bundle.putInt("message_id", starsTransaction.msg_id);
                    T4.presentFragment(new rx1(bundle));
                    return;
                }
                return;
            default:
                d01VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T5.presentFragment(rx1.qa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T5.presentFragment(rx1.ra(j));
                        return;
                    }
                }
                return;
        }
    }

    public zgb(d01[] d01VarArr, TL_stars.StarsTransaction starsTransaction, long j, byte b) {
        this.a = b;
        this.b = d01VarArr;
        this.c = starsTransaction;
        this.d = j;
    }
}
