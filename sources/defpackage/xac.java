package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class xac extends jca {
    public boolean f2;
    public final yac g2;

    public xac(yac yacVar, yac yacVar2, Activity activity) {
        super(yacVar2, activity, false, null, 3, null);
        this.g2 = yacVar;
        this.f2 = true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        yac yacVar = this.g2;
        i = ((e) yacVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(znc.h(i).f0)) {
            uz6 mediaDataController = yacVar.getMediaDataController();
            i2 = ((e) yacVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(znc.h(i2).f0);
            if (p0 == null) {
                j = 0;
            } else {
                j = p0.set.id;
            }
            if (j == uz6.s0(document)) {
                z = true;
            }
        }
        yacVar.g0(l, z);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.q(null);
        }
    }
}
