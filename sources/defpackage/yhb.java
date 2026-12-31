package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class yhb implements TextWatcher {
    public final byte a;
    public final Object b;

    public yhb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int b;
        u98 u98Var;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        byte b2 = this.a;
        String str2 = "";
        String str3 = null;
        boolean z4 = false;
        Object obj = this.b;
        switch (b2) {
            case 0:
                bib bibVar = (bib) obj;
                zhb zhbVar = bibVar.c;
                if (zhbVar != null && zhbVar.getVisibility() == 0) {
                    bibVar.e();
                    return;
                }
                return;
            case 1:
                sqe sqeVar = (sqe) obj;
                if (!sqeVar.x) {
                    String trim = editable.toString().trim();
                    int length = trim.length();
                    xo xoVar = sqeVar.h;
                    if (length > 16) {
                        xoVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        xoVar.setText("");
                    }
                    yjf yjfVar = sqeVar.w;
                    if (yjfVar != null) {
                        yjfVar.a(trim);
                    }
                    z77 z77Var = sqeVar.n;
                    if (z77Var != null) {
                        z77Var.M1 = true;
                        sqeVar.c.O3(z77Var, null, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                uxe uxeVar = (uxe) obj;
                if (!uxeVar.L) {
                    if (uxeVar.a.length() > 0) {
                        String str4 = "https://" + uxeVar.getMessagesController().S2 + "/addtheme/" + ((Object) uxeVar.a.getText());
                        String a0 = rf6.a0("ThemeHelpLink", null, 2131743594, str4);
                        int indexOf = a0.indexOf(str4);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str4, uxeVar), indexOf, str4.length() + indexOf, 33);
                        }
                        uxeVar.d.setText(TextUtils.concat(uxeVar.K, "\n\n", spannableStringBuilder));
                        return;
                    }
                    uxeVar.d.setText(uxeVar.K);
                    return;
                }
                return;
            case 3:
                String trim2 = editable.toString().trim();
                y4f y4fVar = (y4f) obj;
                String str5 = y4fVar.n;
                if (trim2.length() > 0) {
                    str2 = trim2.substring(0, 1).toUpperCase();
                    y4fVar.n = str2;
                } else {
                    y4fVar.n = "";
                }
                if (!str5.equals(str2)) {
                    g66 g66Var = new g66(1, null);
                    g66Var.a(y4fVar.n);
                    mf9 mf9Var = y4fVar.w;
                    if (mf9Var != null) {
                        mf9Var.b(g66Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                b7f b7fVar = (b7f) obj;
                String lowerCase = editable.toString().trim().toLowerCase();
                b7fVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    b7fVar.P = b7fVar.P.substring(1);
                }
                b7fVar.l(true);
                b7fVar.n();
                return;
            case 5:
                soa soaVar = ((TwoStepVerificationActivity) obj).c;
                if (editable.length() > 0) {
                    z4 = true;
                }
                soaVar.a(z4, true);
                return;
            case 6:
                ejf ejfVar = (ejf) obj;
                String obj2 = ejfVar.O.getText().toString();
                fjf fjfVar = ejfVar.P;
                if (fjfVar.m1.getAdapter() == null) {
                    b = 0;
                } else {
                    b = fjfVar.m1.getAdapter().b();
                }
                fjfVar.B0(obj2);
                if (TextUtils.isEmpty(obj2) && (u98Var = fjfVar.m1) != null) {
                    vb9 adapter = u98Var.getAdapter();
                    qb9 qb9Var = fjfVar.o1;
                    if (adapter != qb9Var) {
                        u98 u98Var2 = fjfVar.m1;
                        u98Var2.a2 = false;
                        u98Var2.b2 = false;
                        u98Var2.setAdapter(qb9Var);
                        u98 u98Var3 = fjfVar.m1;
                        u98Var3.a2 = true;
                        u98Var3.b2 = false;
                        if (b == 0) {
                            fjfVar.E0(0);
                        }
                    }
                }
                fjfVar.t1.setVisibility(0);
                return;
            case 7:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (usersSelectActivity.c.length() != 0) {
                    jjf jjfVar = usersSelectActivity.h;
                    boolean z5 = jjfVar.n;
                    if (!z5) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z5) {
                            jjfVar.n = true;
                            jjfVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(rf6.M0(2131747703, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.R = false;
                usersSelectActivity.Q = false;
                jjf jjfVar2 = usersSelectActivity.h;
                if (jjfVar2.n) {
                    jjfVar2.n = false;
                    jjfVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(rf6.M0(2131747759, null));
                return;
            case 8:
                vwf vwfVar = (vwf) obj;
                vwfVar.n = editable.toString();
                lwf lwfVar = vwfVar.R;
                if (lwfVar != null) {
                    lwfVar.invalidate();
                    return;
                }
                return;
            case 9:
                return;
            case 10:
                ((e3g) obj).K0();
                return;
            case 11:
                final m3g m3gVar = (m3g) obj;
                ArrayList arrayList = m3gVar.w;
                arrayList.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = m3gVar.O;
                if (runnable != null) {
                    pm.r(runnable);
                    m3gVar.O = null;
                }
                if (m3gVar.I != 0) {
                    m3gVar.getConnectionsManager().cancelRequest(m3gVar.I, true);
                    m3gVar.I = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str = trim3;
                } else {
                    str = null;
                }
                m3gVar.y = str;
                if (str == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str3 = lowerCase2;
                    }
                }
                m3gVar.H = str3;
                final int i = m3gVar.N + 1;
                m3gVar.N = i;
                if (!TextUtils.isEmpty(trim3) && m3gVar.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                m3gVar.P = z;
                m3gVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                k61 k61Var = m3gVar.d0;
                if (k61Var != null) {
                    if (m3gVar.y != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    k61Var.setEnabled(z2);
                }
                if (!TextUtils.isEmpty(trim3) && m3gVar.y == null && m3gVar.H == null) {
                    m3gVar.q0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            m3g m3gVar2 = m3gVar;
                            switch (b3) {
                                case 0:
                                    m3gVar2.n0(i, trim3);
                                    return;
                                default:
                                    m3gVar2.O = null;
                                    sz9 sz9Var = m3gVar2.x;
                                    int i2 = i;
                                    sz9Var.h(trim3, true, false, false, false, false, 0L, false, 0, i2, 0L, new y9f(m3gVar2, i2, (byte) 10));
                                    return;
                            }
                        }
                    };
                    m3gVar.O = runnable2;
                    pm.i3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    m3gVar.a.j3.O(true);
                    final String str6 = m3gVar.H;
                    if (str6 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                m3g m3gVar2 = m3gVar;
                                switch (b3) {
                                    case 0:
                                        m3gVar2.n0(i, str6);
                                        return;
                                    default:
                                        m3gVar2.O = null;
                                        sz9 sz9Var = m3gVar2.x;
                                        int i2 = i;
                                        sz9Var.h(str6, true, false, false, false, false, 0L, false, 0, i2, 0L, new y9f(m3gVar2, i2, (byte) 10));
                                        return;
                                }
                            }
                        };
                        m3gVar.O = runnable3;
                        pm.i3(runnable3, 300L);
                    }
                }
                m3gVar.w0(true);
                return;
            case 12:
                t3g t3gVar = (t3g) obj;
                if (t3gVar.N && !TextUtils.equals(editable, t3gVar.O)) {
                    t3gVar.N = false;
                }
                t3gVar.y0();
                return;
            case 13:
                d4g d4gVar = (d4g) obj;
                if (d4gVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && d4gVar.b()) {
                    d4gVar.setError(false);
                }
                d4gVar.e();
                d4gVar.d();
                if (d4gVar.a.hasFocus()) {
                    d4gVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = d4gVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    return;
                }
                return;
            default:
                gv gvVar = (gv) obj;
                ImageView imageView = gvVar.N;
                if (editable.length() > 0 && gvVar.a0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pm.U3(imageView, z3, true);
                String obj3 = editable.toString();
                l lVar = gvVar.F0;
                String lowerCase3 = obj3.toLowerCase();
                rg7 rg7Var = lVar.a1;
                if (rg7Var != null) {
                    pm.r(rg7Var);
                    lVar.a1 = null;
                }
                if (TextUtils.isEmpty(lowerCase3)) {
                    lVar.I.clear();
                    lVar.J = lowerCase3;
                    lVar.y0[0].c.H.clear();
                    lVar.b0(false);
                    boolean e = lVar.y0[0].e();
                    k[] kVarArr = lVar.y0;
                    if (e) {
                        if (kVarArr[0].getWebView() != null) {
                            sw0 webView = lVar.y0[0].getWebView();
                            webView.M = new ku(lVar, (byte) 7);
                            webView.findAllAsync("");
                            lVar.f0();
                        }
                    } else {
                        kVarArr[0].b.n1();
                        lVar.U(0);
                    }
                    lVar.b1 = -1;
                    return;
                }
                int i2 = lVar.b1 + 1;
                lVar.b1 = i2;
                if (lVar.y0[0].e()) {
                    lVar.b0(true);
                    if (lVar.y0[0].getWebView() != null) {
                        sw0 webView2 = lVar.y0[0].getWebView();
                        webView2.M = new ku(lVar, (byte) 7);
                        webView2.findAllAsync(lowerCase3);
                        lVar.f0();
                        return;
                    }
                    return;
                }
                rg7 rg7Var2 = new rg7(lVar, lowerCase3, i2, (byte) 3);
                lVar.a1 = rg7Var2;
                pm.i3(rg7Var2, 400L);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
                return;
            case 2:
                uxe uxeVar = (uxe) obj;
                if (!uxeVar.J) {
                    uxeVar.e0(uxeVar.a.getText().toString(), false);
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return;
            case 9:
                ((lyf) obj).a(charSequence.toString());
                return;
            case 10:
            case 11:
            case 12:
            case 13:
            default:
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
