package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z5b implements Runnable {
    public final byte a;
    public final vy0[] b;
    public final TL_stars.StarsTransaction c;
    public final long d;

    public z5b(vy0[] vy0VarArr, long j, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 3;
        this.b = vy0VarArr;
        this.d = j;
        this.c = starsTransaction;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TL_stars.StarsTransaction starsTransaction = this.c;
        vy0[] vy0VarArr = this.b;
        switch (b) {
            case 0:
                vy0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        S.presentFragment(kw1.fa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        S.presentFragment(kw1.ga(j));
                        return;
                    }
                }
                return;
            case 1:
                vy0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        S2.presentFragment(kw1.fa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        S2.presentFragment(kw1.ga(j));
                        return;
                    }
                }
                return;
            case 2:
                vy0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        S3.presentFragment(kw1.fa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        S3.presentFragment(kw1.ga(j));
                        return;
                    }
                }
                return;
            case 3:
                vy0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -j);
                    bundle.putInt("message_id", starsTransaction.msg_id);
                    S4.presentFragment(new kw1(bundle));
                    return;
                }
                return;
            default:
                vy0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        S5.presentFragment(kw1.fa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        S5.presentFragment(kw1.ga(j));
                        return;
                    }
                }
                return;
        }
    }

    public z5b(vy0[] vy0VarArr, TL_stars.StarsTransaction starsTransaction, long j, byte b) {
        this.a = b;
        this.b = vy0VarArr;
        this.c = starsTransaction;
        this.d = j;
    }
}
