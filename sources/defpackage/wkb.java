package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wkb extends e implements zr7 {
    public final long a;
    public de0 b;
    public pfc c;

    public wkb(long j) {
        super(null);
        this.a = j;
    }

    public final void Z(ArrayList arrayList, kfc kfcVar) {
        gu0 e = iu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = kh1.b;
            bec L = bec.L(kh1.class);
            L.H = obj;
            L.s = false;
            arrayList.add(L);
        }
        if (e.h) {
            arrayList.add(bec.p(29));
            arrayList.add(bec.p(29));
            arrayList.add(bec.p(29));
        }
    }

    public final void a0(bec becVar) {
        Object obj = becVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            oh1.J0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        a aVar = this.actionBar;
        de0 de0Var = new de0(false);
        this.b = de0Var;
        aVar.setBackButtonDrawable(de0Var);
        this.b.k = 240.0f;
        this.actionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 18));
        uub.h(wtb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = wtb.G6;
        uub.l(aVar2, 1, i, null);
        uub.b(this.actionBar, i, null, true);
        uub.l(this.actionBar, 3, wtb.z8, null);
        uub.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(of6.M0(2131752438, null));
        osa osaVar = new osa(context, null);
        pfc pfcVar = new pfc(this, new z9b(this, (byte) 3), new woa(this, (byte) 23), null);
        this.c = pfcVar;
        osaVar.addView(pfcVar, sye.e(-1, -1, 119));
        this.fragmentView = osaVar;
        return osaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pfc pfcVar;
        if (i == ds7.M3 && ((Long) objArr[0]).longValue() == this.a && (pfcVar = this.c) != null && (pfcVar.getAdapter() instanceof kfc)) {
            ((kfc) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = wtb.w0(null, wtb.d6, false);
            if (this.actionBar.B()) {
                w0 = wtb.w0(null, wtb.w8, false);
            }
            if (lo2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ds7.f(this.currentAccount).n(this, ds7.M3);
        super.onFragmentDestroy();
    }
}
