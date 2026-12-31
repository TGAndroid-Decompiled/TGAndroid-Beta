package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x4f extends q5a {
    public boolean i2;
    public final y4f j2;

    public x4f(y4f y4fVar, y4f y4fVar2, Activity activity) {
        super(y4fVar2, activity, false, null, 3, null);
        this.j2 = y4fVar;
        this.i2 = true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        int i;
        int i2;
        long j;
        y4f y4fVar = this.j2;
        i = ((e) y4fVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(zhf.h(i).i0)) {
            cw6 mediaDataController = y4fVar.getMediaDataController();
            i2 = ((e) y4fVar).currentAccount;
            dpd p0 = mediaDataController.p0(zhf.h(i2).i0);
            if (p0 == null) {
                j = 0;
            } else {
                j = p0.set.id;
            }
            if (j == cw6.s0(document)) {
                z = true;
            }
        }
        y4fVar.n0(l, z);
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
