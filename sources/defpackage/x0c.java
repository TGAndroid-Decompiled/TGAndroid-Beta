package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class x0c extends g4a {
    public boolean f2;
    public final y0c g2;

    public x0c(y0c y0cVar, y0c y0cVar2, Activity activity) {
        super(y0cVar2, activity, false, null, 3, null);
        this.g2 = y0cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        y0c y0cVar = this.g2;
        i = ((e) y0cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(aec.h(i).f0)) {
            iu6 mediaDataController = y0cVar.getMediaDataController();
            i2 = ((e) y0cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(aec.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == iu6.r0(document)) {
                z = true;
            }
        }
        y0cVar.g0(l, z);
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
