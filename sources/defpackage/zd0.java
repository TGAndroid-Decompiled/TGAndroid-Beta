package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class zd0 extends pja {
    public boolean i2;
    public final ge0 j2;

    public zd0(ge0 ge0Var, ge0 ge0Var2, Activity activity, int i) {
        super(ge0Var2, activity, false, null, 4, true, null, 16, i);
        this.j2 = ge0Var;
        this.i2 = true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        boolean z;
        long j;
        int i2;
        boolean z2 = this.V;
        ge0 ge0Var = this.j2;
        if (z2) {
            i2 = ((e) ge0Var).currentAccount;
            tL_emojiList = q57.e0(i2).P1;
        } else {
            i = ((e) ge0Var).currentAccount;
            tL_emojiList = q57.e0(i).Q1;
        }
        long j2 = 0;
        if (tL_emojiList != null) {
            if (document != null) {
                j = document.id;
            } else if (l != null) {
                j = l.longValue();
            } else {
                j = 0;
            }
            z = tL_emojiList.document_id.contains(Long.valueOf(j));
        } else {
            z = false;
        }
        if (l != null) {
            j2 = l.longValue();
        }
        ge0Var.w0(z, j2, document);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.b.q(null);
        }
    }
}
