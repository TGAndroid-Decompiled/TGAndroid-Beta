package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class yj6 extends iqa {
    public final tl6 H;
    public final cj6 a;
    public final TextView b;
    public final TextView c;
    public final ysa d;
    public final d79 e;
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
        this.H.O1(true, true);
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
        return rf6.M0(2131748332, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        cj6 cj6Var = this.a;
        cj6Var.e = true;
        for (vk2 vk2Var : cj6Var.f) {
            vk2Var.C(0.0f);
        }
        String code = cj6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        tl6 tl6Var = this.H;
        tl6Var.R1(0, true);
        ?? tLMethod = new TLMethod();
        tLMethod.code = code;
        i = ((e) tl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sy3(this, code, (byte) 21), 10);
    }

    @Override
    public final void j() {
        pm.i3(new wj6(this, (byte) 0), tl6.G0);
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
        cj6 cj6Var = this.a;
        cj6Var.setText("");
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
            valueOf.setSpan(new rte(obj, 0), indexOf, i, 0);
        }
        this.d.setText(pm.n0(rf6.M0(2131745609, null), valueOf));
        this.H.d2(cj6Var);
        cj6Var.requestFocus();
    }

    public final void n(boolean z) {
        cj6 cj6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            cj6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (vk2 vk2Var : cj6Var.f) {
                vk2Var.setText("");
            }
        }
        for (vk2 vk2Var2 : cj6Var.f) {
            vk2Var2.B(1.0f);
        }
        cj6Var.f[0].requestFocus();
        pm.F3(10.0f, cj6Var, new wj6(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(ave.v0(null, ave.A6, false));
        this.c.setTextColor(ave.v0(null, ave.x6, false));
        this.d.setTextColor(ave.v0(null, ave.k6, false));
        this.a.invalidate();
    }
}
