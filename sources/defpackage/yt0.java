package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class yt0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final qfc c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final ts0 n;
    public final zt0 r;

    public yt0(zt0 zt0Var, Context context, int i) {
        super(context);
        int i2;
        stb stbVar;
        f25 f25Var;
        this.r = zt0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new ts0(this, (byte) 1);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) zt0Var).currentAccount;
        int classGuid = zt0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        bh0 bh0Var = new bh0(this, (byte) 13);
        stbVar = ((e) zt0Var).resourceProvider;
        qfc qfcVar = new qfc(context, i2, classGuid, true, cVar, bh0Var, null, stbVar);
        this.c = qfcVar;
        qfcVar.z1(pl.M(12.0f), pl.M(16.0f), false);
        qfcVar.g3.r = false;
        qfcVar.setCaptureSectionsDecoratorAllowed(true);
        qfcVar.setClipToPadding(false);
        qfcVar.setOverScrollMode(0);
        addView(qfcVar, sye.c(-1.0f, -1));
        f25Var = ((e) zt0Var).glassEngine;
        f25Var.b(qfcVar);
        qfcVar.j(new y(this, (byte) 8));
    }

    public final void a() {
        boolean z;
        int i;
        int i2;
        int i3;
        zt0 zt0Var = this.r;
        if (!zt0Var.P && !this.e && !this.f && !this.h) {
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
            i = ((e) zt0Var).currentAccount;
            tL_payments_getStarsTransactions.peer = ah7.s1(i).j1(zt0Var.b);
            String str = this.d;
            tL_payments_getStarsTransactions.offset = str;
            tL_payments_getStarsTransactions.limit = 20;
            this.c.g3.O(false);
            i2 = ((e) zt0Var).currentAccount;
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new yl(this, str, (byte) 6));
            i3 = ((e) zt0Var).currentAccount;
            ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, zt0Var.getClassGuid());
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
