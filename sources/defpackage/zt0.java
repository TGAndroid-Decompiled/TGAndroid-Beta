package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class zt0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final scc c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final vs0 n;
    public final au0 r;

    public zt0(au0 au0Var, Context context, int i) {
        super(context);
        int i2;
        wqb wqbVar;
        o05 o05Var;
        this.r = au0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new vs0(this, (byte) 1);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) au0Var).currentAccount;
        int classGuid = au0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        zg0 zg0Var = new zg0(this, (byte) 14);
        wqbVar = ((e) au0Var).resourceProvider;
        scc sccVar = new scc(context, i2, classGuid, true, cVar, zg0Var, null, wqbVar);
        this.c = sccVar;
        sccVar.u1(hm.L(12.0f), hm.L(16.0f), false);
        sccVar.g3.r = false;
        sccVar.setCaptureSectionsDecoratorAllowed(true);
        sccVar.setClipToPadding(false);
        sccVar.setOverScrollMode(0);
        addView(sccVar, dve.c(-1.0f, -1));
        o05Var = ((e) au0Var).glassEngine;
        o05Var.b(sccVar);
        sccVar.j(new y(this, (byte) 9));
    }

    public final void a() {
        boolean z;
        int i;
        int i2;
        int i3;
        au0 au0Var = this.r;
        if (!au0Var.P && !this.e && !this.f && !this.h) {
            boolean z2 = true;
            this.e = true;
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            int i4 = this.a;
            if (i4 == 1) {
                z = true;
            } else {
                z = false;
            }
            tL_payments_getStarsTransactions.inbound = z;
            if (i4 != 2) {
                z2 = false;
            }
            tL_payments_getStarsTransactions.outbound = z2;
            i = ((e) au0Var).currentAccount;
            tL_payments_getStarsTransactions.peer = ye7.t1(i).k1(au0Var.b);
            String str = this.d;
            tL_payments_getStarsTransactions.offset = str;
            tL_payments_getStarsTransactions.limit = 20;
            this.c.g3.O(false);
            i2 = ((e) au0Var).currentAccount;
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new qm(this, str, (byte) 6));
            i3 = ((e) au0Var).currentAccount;
            ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, au0Var.getClassGuid());
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(this.n);
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.n);
        super.onDetachedFromWindow();
    }
}
