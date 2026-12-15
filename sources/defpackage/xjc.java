package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class xjc extends e {
    public za a;
    public za4 b;
    public int c;
    public int d;

    public xjc() {
        super(null);
        this.c = -1;
    }

    public void a0(java.util.ArrayList r9, defpackage.vjc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjc.a0(java.util.ArrayList, vjc):void");
    }

    public CharSequence b0() {
        return ki6.M0(2131752700, null);
    }

    public void c0(kic kicVar, View view) {
        if (kicVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, (byte) 1));
        } else if (kicVar.a == 29) {
            Object obj = kicVar.H;
            if (obj instanceof v51) {
                Bundle j = g37.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new gw1(j));
            }
        }
    }

    @Override
    public View createView(Context context) {
        rw8 rw8Var = new rw8(this, (byte) 24);
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            evaVar.setBackButtonDrawable(new pe0(false));
            this.simpleActionBar.setTitle(b0());
            this.simpleActionBar.setActionBarMenuOnItemClick(rw8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new pe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(b0());
            this.actionBar.setActionBarMenuOnItemClick(rw8Var);
        }
        this.b = new za4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            izb.h(gyb.U6, null, this.b);
        }
        za zaVar = new za(this, this, new i9b(this, (byte) 11), new wjc(this), new wjc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, l3f.c(-1.0f, -1));
        za4 za4Var = this.b;
        this.fragmentView = za4Var;
        return za4Var;
    }

    public boolean d0(kic kicVar, View view) {
        return false;
    }
}
