package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class x2c extends e6a {
    public boolean f2;
    public final y2c g2;

    public x2c(y2c y2cVar, y2c y2cVar2, Activity activity) {
        super(y2cVar2, activity, false, null, 3, null);
        this.g2 = y2cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        y2c y2cVar = this.g2;
        i = ((e) y2cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(yfc.h(i).f0)) {
            nv6 mediaDataController = y2cVar.getMediaDataController();
            i2 = ((e) y2cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(yfc.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == nv6.r0(document)) {
                z = true;
            }
        }
        y2cVar.f0(l, z);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
