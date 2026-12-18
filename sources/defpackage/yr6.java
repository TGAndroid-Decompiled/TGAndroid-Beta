package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yr6 extends r4b {
    public final ut6 H;
    public final dr6 a;
    public final TextView b;
    public final TextView c;
    public final h7b d;
    public final ei9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final vr6 y;

    public yr6(defpackage.ut6 r20, android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr6.<init>(ut6, android.content.Context):void");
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
        this.H.G1(true, true);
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
        return on6.M0(2131748408, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        dr6 dr6Var = this.a;
        dr6Var.e = true;
        for (co2 co2Var : dr6Var.f) {
            co2Var.C(0.0f);
        }
        String code = dr6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        ut6 ut6Var = this.H;
        ut6Var.J1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) ut6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new i24(this, code, (byte) 20), 10);
    }

    @Override
    public final void j() {
        cm.g3(new vr6(this, (byte) 0), ut6.F0);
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
        dr6 dr6Var = this.a;
        dr6Var.setText("");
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
            valueOf.setSpan(new b5c(obj, 0), indexOf, i, 0);
        }
        this.d.setText(cm.n0(on6.M0(2131745684, null), valueOf));
        this.H.V1(dr6Var);
        dr6Var.requestFocus();
    }

    public final void n(boolean z) {
        dr6 dr6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            dr6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (co2 co2Var : dr6Var.f) {
                co2Var.setText("");
            }
        }
        for (co2 co2Var2 : dr6Var.f) {
            co2Var2.B(1.0f);
        }
        dr6Var.f[0].requestFocus();
        cm.D3(10.0f, dr6Var, new vr6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(j6c.v0(null, j6c.A6, false));
        this.c.setTextColor(j6c.v0(null, j6c.x6, false));
        this.d.setTextColor(j6c.v0(null, j6c.k6, false));
        this.a.invalidate();
    }
}
