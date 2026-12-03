package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yj6 extends vsa {
    public final tl6 E;
    public final ej6 a;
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
    public final wj6 y;

    public yj6(defpackage.tl6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj6.<init>(tl6, android.content.Context):void");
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
        return qf6.M0(2131748469, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        ej6 ej6Var = this.a;
        ej6Var.e = true;
        for (fm2 fm2Var : ej6Var.f) {
            fm2Var.C(0.0f);
        }
        String code = ej6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        tl6 tl6Var = this.E;
        tl6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) tl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new qy3(this, code, (byte) 20), 10);
    }

    @Override
    public final void j() {
        pl.f3(new wj6(this, (byte) 0), tl6.A0);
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
        ej6 ej6Var = this.a;
        ej6Var.setText("");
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
        this.d.setText(pl.n0(qf6.M0(2131745793, null), valueOf));
        this.E.M1(ej6Var);
        ej6Var.requestFocus();
    }

    public final void n(boolean z) {
        ej6 ej6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            ej6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (fm2 fm2Var : ej6Var.f) {
                fm2Var.setText("");
            }
        }
        for (fm2 fm2Var2 : ej6Var.f) {
            fm2Var2.B(1.0f);
        }
        ej6Var.f[0].requestFocus();
        pl.C3(10.0f, ej6Var, new wj6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(wtb.w0(null, wtb.G6, false));
        this.c.setTextColor(wtb.w0(null, wtb.D6, false));
        this.d.setTextColor(wtb.w0(null, wtb.q6, false));
        this.a.invalidate();
    }
}
