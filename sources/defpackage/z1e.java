package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class z1e extends pja {
    public boolean i2;
    public final a2e j2;

    public z1e(a2e a2eVar, a2e a2eVar2, Activity activity) {
        super(a2eVar2, activity, false, null, 3, null);
        this.j2 = a2eVar;
        this.i2 = true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        a2e a2eVar = this.j2;
        i = ((e) a2eVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(mfe.h(i).i0)) {
            q57 mediaDataController = a2eVar.getMediaDataController();
            i2 = ((e) a2eVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(mfe.h(i2).i0);
            if (p0 == null) {
                j = 0;
            } else {
                j = p0.set.id;
            }
            if (j == q57.s0(document)) {
                z = true;
            }
        }
        a2eVar.o0(l, z);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.f.q(null);
        }
    }
}
