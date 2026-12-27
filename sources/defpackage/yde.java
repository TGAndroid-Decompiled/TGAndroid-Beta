package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class yde extends e {
    public za a;
    public gf4 b;
    public int c;
    public int d;

    public yde() {
        super(null);
        this.c = -1;
    }

    @Override
    public View createView(Context context) {
        q49 q49Var = new q49(this, (byte) 25);
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.setBackButtonDrawable(new yf0(false));
            this.simpleActionBar.setTitle(i0());
            this.simpleActionBar.setActionBarMenuOnItemClick(q49Var);
        } else {
            this.actionBar.setBackButtonDrawable(new yf0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(i0());
            this.actionBar.setActionBarMenuOnItemClick(q49Var);
        }
        this.b = new gf4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            qsd.h(ord.U6, null, this.b);
        }
        za zaVar = new za(this, this, new sib(this, (byte) 11), new xde(this), new xde(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, tzg.c(-1.0f, -1));
        gf4 gf4Var = this.b;
        this.fragmentView = gf4Var;
        return gf4Var;
    }

    public void h0(java.util.ArrayList r9, defpackage.wde r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yde.h0(java.util.ArrayList, wde):void");
    }

    public CharSequence i0() {
        return qo6.M0(2131752668, null);
    }

    public void j0(lce lceVar, View view) {
        if (lceVar.d == 1) {
            l71 d = l71.d(this.currentAccount);
            ?? tLMethod = new TLMethod();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            tLMethod.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(tLMethod, new j71(d, (byte) 1));
        } else if (lceVar.a == 29) {
            Object obj = lceVar.H;
            if (obj instanceof g71) {
                Bundle i = de9.i(6, "chatMode");
                i.putString("business_link", ((g71) obj).a.link);
                presentFragment(new rx1(i));
            }
        }
    }

    public boolean k0(lce lceVar, View view) {
        return false;
    }
}
