package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xj6 extends vsa {
    public final sl6 E;
    public final dj6 a;
    public final TextView b;
    public final TextView c;
    public final lva d;
    public final o79 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final vj6 y;

    public xj6(defpackage.sl6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj6.<init>(sl6, android.content.Context):void");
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
    public final void e() {
        this.n = false;
    }

    @Override
    public String getHeaderName() {
        return pf6.M0(2131748469, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        dj6 dj6Var = this.a;
        dj6Var.e = true;
        for (em2 em2Var : dj6Var.f) {
            em2Var.C(0.0f);
        }
        String code = dj6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        sl6 sl6Var = this.E;
        sl6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) sl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new py3(this, code, (byte) 20), 10);
    }

    @Override
    public final void j() {
        ol.e3(new vj6(this, (byte) 0), sl6.A0);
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
        dj6 dj6Var = this.a;
        dj6Var.setText("");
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
            valueOf.setSpan(new qsb(obj, 0), indexOf, i, 0);
        }
        this.d.setText(ol.n0(pf6.M0(2131745795, null), valueOf));
        this.E.M1(dj6Var);
        dj6Var.requestFocus();
    }

    public final void n(boolean z) {
        dj6 dj6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            dj6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (em2 em2Var : dj6Var.f) {
                em2Var.setText("");
            }
        }
        for (em2 em2Var2 : dj6Var.f) {
            em2Var2.B(1.0f);
        }
        dj6Var.f[0].requestFocus();
        ol.B3(10.0f, dj6Var, new vj6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(xtb.w0(null, xtb.G6, false));
        this.c.setTextColor(xtb.w0(null, xtb.D6, false));
        this.d.setTextColor(xtb.w0(null, xtb.q6, false));
        this.a.invalidate();
    }
}
