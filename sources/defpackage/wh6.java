package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wh6 extends ypa {
    public final rj6 E;
    public final bh6 a;
    public final TextView b;
    public final TextView c;
    public final osa d;
    public final t49 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final uh6 y;

    public wh6(defpackage.rj6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh6.<init>(rj6, android.content.Context):void");
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        this.E.y1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override
    public final void d() {
        this.n = false;
    }

    @Override
    public String getHeaderName() {
        return nd6.M0(2131748448, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        bh6 bh6Var = this.a;
        bh6Var.e = true;
        for (vl2 vl2Var : bh6Var.f) {
            vl2Var.B(0.0f);
        }
        String code = bh6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        rj6 rj6Var = this.E;
        rj6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) rj6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new sx3(this, code, (byte) 20), 10);
    }

    @Override
    public final void j() {
        hm.d3(new uh6(this, (byte) 0), rj6.A0);
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params");
        this.f = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("recoveryview_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("recoveryview_code", code);
        }
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            bundle.putBundle("recoveryview_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        bh6 bh6Var = this.a;
        bh6Var.setText("");
        this.f = bundle;
        this.h = bundle.getString("password");
        this.r = this.f.getString("requestPhone");
        this.s = this.f.getString("phoneHash");
        this.w = this.f.getString("phoneCode");
        String string = this.f.getString("email_unconfirmed_pattern");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(string);
        int indexOf = string.indexOf(42);
        int lastIndexOf = string.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            ?? obj = new Object();
            obj.a |= 256;
            obj.b = indexOf;
            int i = lastIndexOf + 1;
            obj.c = i;
            valueOf.setSpan(new tpb(obj, 0), indexOf, i, 0);
        }
        this.d.setText(hm.m0(nd6.M0(2131745776, null), valueOf));
        this.E.M1(bh6Var);
        bh6Var.requestFocus();
    }

    public final void n(boolean z) {
        bh6 bh6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            bh6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (vl2 vl2Var : bh6Var.f) {
                vl2Var.setText("");
            }
        }
        for (vl2 vl2Var2 : bh6Var.f) {
            vl2Var2.A(1.0f);
        }
        bh6Var.f[0].requestFocus();
        hm.A3(10.0f, bh6Var, new uh6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(brb.w0(null, brb.G6, false));
        this.c.setTextColor(brb.w0(null, brb.D6, false));
        this.d.setTextColor(brb.w0(null, brb.q6, false));
        this.a.invalidate();
    }
}
