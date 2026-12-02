package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class xkb extends e implements as7 {
    public final long a;
    public de0 b;
    public qfc c;

    public xkb(long j) {
        super(null);
        this.a = j;
    }

    public final void Z(ArrayList arrayList, lfc lfcVar) {
        gu0 e = iu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = kh1.b;
            cec L = cec.L(kh1.class);
            L.H = obj;
            L.s = false;
            arrayList.add(L);
        }
        if (e.h) {
            arrayList.add(cec.p(29));
            arrayList.add(cec.p(29));
            arrayList.add(cec.p(29));
        }
    }

    public final void a0(cec cecVar) {
        Object obj = cecVar.H;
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
        this.actionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 18));
        vub.h(xtb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = xtb.G6;
        vub.l(aVar2, 1, i, null);
        vub.b(this.actionBar, i, null, true);
        vub.l(this.actionBar, 3, xtb.z8, null);
        vub.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(pf6.M0(2131752438, null));
        psa psaVar = new psa(context, null);
        qfc qfcVar = new qfc(this, new aab(this, (byte) 3), new xoa(this, (byte) 23), null);
        this.c = qfcVar;
        psaVar.addView(qfcVar, tye.e(-1, -1, 119));
        this.fragmentView = psaVar;
        return psaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qfc qfcVar;
        if (i == es7.M3 && ((Long) objArr[0]).longValue() == this.a && (qfcVar = this.c) != null && (qfcVar.getAdapter() instanceof lfc)) {
            ((lfc) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = xtb.w0(null, xtb.d6, false);
            if (this.actionBar.B()) {
                w0 = xtb.w0(null, xtb.w8, false);
            }
            if (lo2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        es7.f(this.currentAccount).n(this, es7.M3);
        super.onFragmentDestroy();
    }
}
