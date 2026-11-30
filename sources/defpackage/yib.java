package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class yib extends e implements hq7 {
    public final long a;
    public gd0 b;
    public odc c;

    public yib(long j) {
        super(null);
        this.a = j;
    }

    public final void Y(ArrayList arrayList, jdc jdcVar) {
        it0 e = kt0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = lg1.b;
            acc K = acc.K(lg1.class);
            K.H = obj;
            K.s = false;
            arrayList.add(K);
        }
        if (e.h) {
            arrayList.add(acc.p(29));
            arrayList.add(acc.p(29));
            arrayList.add(acc.p(29));
        }
    }

    public final void Z(acc accVar) {
        Object obj = accVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            pg1.I0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        a aVar = this.actionBar;
        gd0 gd0Var = new gd0(false);
        this.b = gd0Var;
        aVar.setBackButtonDrawable(gd0Var);
        this.b.k = 240.0f;
        this.actionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 19));
        vsb.h(xrb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = xrb.G6;
        vsb.l(aVar2, 1, i, null);
        vsb.b(this.actionBar, i, null, true);
        vsb.l(this.actionBar, 3, xrb.z8, null);
        vsb.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(xd6.M0(2131752438, null));
        rqa rqaVar = new rqa(context, null);
        odc odcVar = new odc(this, new b8b(this, (byte) 3), new bna(this, (byte) 23), null);
        this.c = odcVar;
        rqaVar.addView(odcVar, rwe.e(-1, -1, 119));
        this.fragmentView = rqaVar;
        return rqaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        odc odcVar;
        if (i == lq7.M3 && ((Long) objArr[0]).longValue() == this.a && (odcVar = this.c) != null && (odcVar.getAdapter() instanceof jdc)) {
            ((jdc) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = xrb.w0(null, xrb.d6, false);
            if (this.actionBar.y()) {
                w0 = xrb.w0(null, xrb.w8, false);
            }
            if (fn2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        lq7.f(this.currentAccount).n(this, lq7.M3);
        super.onFragmentDestroy();
    }
}
