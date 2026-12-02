package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class xt0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final qfc c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final ss0 n;
    public final yt0 r;

    public xt0(yt0 yt0Var, Context context, int i) {
        super(context);
        int i2;
        stb stbVar;
        e25 e25Var;
        this.r = yt0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new ss0(this, (byte) 1);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) yt0Var).currentAccount;
        int classGuid = yt0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        ah0 ah0Var = new ah0(this, (byte) 13);
        stbVar = ((e) yt0Var).resourceProvider;
        qfc qfcVar = new qfc(context, i2, classGuid, true, cVar, ah0Var, null, stbVar);
        this.c = qfcVar;
        qfcVar.z1(ol.M(12.0f), ol.M(16.0f), false);
        qfcVar.g3.r = false;
        qfcVar.setCaptureSectionsDecoratorAllowed(true);
        qfcVar.setClipToPadding(false);
        qfcVar.setOverScrollMode(0);
        addView(qfcVar, tye.c(-1.0f, -1));
        e25Var = ((e) yt0Var).glassEngine;
        e25Var.b(qfcVar);
        qfcVar.j(new y(this, (byte) 8));
    }

    public final void a() {
        boolean z;
        int i;
        int i2;
        int i3;
        yt0 yt0Var = this.r;
        if (!yt0Var.P && !this.e && !this.f && !this.h) {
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
            i = ((e) yt0Var).currentAccount;
            tL_payments_getStarsTransactions.peer = zg7.s1(i).j1(yt0Var.b);
            String str = this.d;
            tL_payments_getStarsTransactions.offset = str;
            tL_payments_getStarsTransactions.limit = 20;
            this.c.g3.O(false);
            i2 = ((e) yt0Var).currentAccount;
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new xl(this, str, (byte) 6));
            i3 = ((e) yt0Var).currentAccount;
            ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, yt0Var.getClassGuid());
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
