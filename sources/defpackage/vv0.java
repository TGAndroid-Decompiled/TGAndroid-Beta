package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;
import org.telegram.ui.ActionBar.e;
public final class vv0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final yuc c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final qu0 n;
    public final wv0 r;

    public vv0(wv0 wv0Var, Context context, int i) {
        super(context);
        int i2;
        h8c h8cVar;
        ka5 ka5Var;
        this.r = wv0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new qu0(this, (byte) 3);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) wv0Var).currentAccount;
        int classGuid = wv0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        wg0 wg0Var = new wg0(this, (byte) 15);
        h8cVar = ((e) wv0Var).resourceProvider;
        yuc yucVar = new yuc(context, i2, classGuid, true, cVar, wg0Var, null, h8cVar);
        this.c = yucVar;
        yucVar.A1(cn.M(12.0f), cn.M(16.0f), false);
        yucVar.j3.r = false;
        yucVar.setCaptureSectionsDecoratorAllowed(true);
        yucVar.setClipToPadding(false);
        yucVar.setOverScrollMode(0);
        addView(yucVar, mgf.c(-1.0f, -1));
        ka5Var = ((e) wv0Var).glassEngine;
        ka5Var.b(yucVar);
        yucVar.l(new x(this, (byte) 9));
    }

    public final void a() {
        boolean z;
        int i;
        int i2;
        int i3;
        wv0 wv0Var = this.r;
        if (!wv0Var.S && !this.e && !this.f && !this.h) {
            boolean z2 = true;
            this.e = true;
            TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
            tLMethod_payments_getStarsTransactions.ton = true;
            int i4 = this.a;
            if (i4 == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod_payments_getStarsTransactions.inbound = z;
            if (i4 != 2) {
                z2 = false;
            }
            tLMethod_payments_getStarsTransactions.outbound = z2;
            i = ((e) wv0Var).currentAccount;
            tLMethod_payments_getStarsTransactions.peer = pq7.v1(i).m1(wv0Var.b);
            String str = this.d;
            tLMethod_payments_getStarsTransactions.offset = str;
            tLMethod_payments_getStarsTransactions.limit = 20;
            this.c.j3.O(false);
            i2 = ((e) wv0Var).currentAccount;
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getStarsTransactions, new ln(this, str, (byte) 6));
            i3 = ((e) wv0Var).currentAccount;
            ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, wv0Var.getClassGuid());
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
