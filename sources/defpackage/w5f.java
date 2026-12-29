package defpackage;

import android.text.Editable;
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
public final class w5f implements TextWatcher {
    public final byte a;
    public final Object b;

    public w5f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int b;
        le8 le8Var;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        byte b2 = this.a;
        String str2 = null;
        boolean z4 = false;
        Object obj = this.b;
        switch (b2) {
            case 0:
                jva jvaVar = ((TwoStepVerificationActivity) obj).c;
                if (editable.length() > 0) {
                    z4 = true;
                }
                jvaVar.a(z4, true);
                return;
            case 1:
                bbf bbfVar = (bbf) obj;
                String obj2 = bbfVar.O.getText().toString();
                cbf cbfVar = bbfVar.P;
                if (cbfVar.m1.getAdapter() == null) {
                    b = 0;
                } else {
                    b = cbfVar.m1.getAdapter().b();
                }
                cbfVar.C0(obj2);
                if (TextUtils.isEmpty(obj2) && (le8Var = cbfVar.m1) != null) {
                    gh9 adapter = le8Var.getAdapter();
                    bh9 bh9Var = cbfVar.o1;
                    if (adapter != bh9Var) {
                        le8 le8Var2 = cbfVar.m1;
                        le8Var2.a2 = false;
                        le8Var2.b2 = false;
                        le8Var2.setAdapter(bh9Var);
                        le8 le8Var3 = cbfVar.m1;
                        le8Var3.a2 = true;
                        le8Var3.b2 = false;
                        if (b == 0) {
                            cbfVar.F0(0);
                        }
                    }
                }
                cbfVar.t1.setVisibility(0);
                return;
            case 2:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (usersSelectActivity.c.length() != 0) {
                    gbf gbfVar = usersSelectActivity.h;
                    boolean z5 = gbfVar.n;
                    if (!z5) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z5) {
                            gbfVar.n = true;
                            gbfVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(fj6.M0(2131747703, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.R = false;
                usersSelectActivity.Q = false;
                gbf gbfVar2 = usersSelectActivity.h;
                if (gbfVar2.n) {
                    gbfVar2.n = false;
                    gbfVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(fj6.M0(2131747759, null));
                return;
            case 3:
                sof sofVar = (sof) obj;
                sofVar.n = editable.toString();
                iof iofVar = sofVar.R;
                if (iofVar != null) {
                    iofVar.invalidate();
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                ((gvf) obj).K0();
                return;
            case 6:
                final pvf pvfVar = (pvf) obj;
                ArrayList arrayList = pvfVar.w;
                arrayList.clear();
                final String trim = editable.toString().trim();
                Runnable runnable = pvfVar.O;
                if (runnable != null) {
                    nm.r(runnable);
                    pvfVar.O = null;
                }
                if (pvfVar.I != 0) {
                    pvfVar.getConnectionsManager().cancelRequest(pvfVar.I, true);
                    pvfVar.I = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim)) {
                    str = trim;
                } else {
                    str = null;
                }
                pvfVar.y = str;
                if (str == null && trim != null && trim.length() <= 126) {
                    String lowerCase = trim.toLowerCase(Locale.ROOT);
                    if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str2 = lowerCase;
                    }
                }
                pvfVar.H = str2;
                final int i = pvfVar.N + 1;
                pvfVar.N = i;
                if (!TextUtils.isEmpty(trim) && pvfVar.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                pvfVar.P = z;
                pvfVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                w61 w61Var = pvfVar.d0;
                if (w61Var != null) {
                    if (pvfVar.y != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    w61Var.setEnabled(z2);
                }
                if (!TextUtils.isEmpty(trim) && pvfVar.y == null && pvfVar.H == null) {
                    pvfVar.r0(trim);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            pvf pvfVar2 = pvfVar;
                            switch (b3) {
                                case 0:
                                    pvfVar2.o0(i, trim);
                                    return;
                                default:
                                    pvfVar2.O = null;
                                    q5a q5aVar = pvfVar2.x;
                                    int i2 = i;
                                    q5aVar.h(trim, true, false, false, false, false, 0L, false, 0, i2, 0L, new o1f(pvfVar2, i2, (byte) 10));
                                    return;
                            }
                        }
                    };
                    pvfVar.O = runnable2;
                    nm.i3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    pvfVar.a.j3.O(true);
                    final String str3 = pvfVar.H;
                    if (str3 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                pvf pvfVar2 = pvfVar;
                                switch (b3) {
                                    case 0:
                                        pvfVar2.o0(i, str3);
                                        return;
                                    default:
                                        pvfVar2.O = null;
                                        q5a q5aVar = pvfVar2.x;
                                        int i2 = i;
                                        q5aVar.h(str3, true, false, false, false, false, 0L, false, 0, i2, 0L, new o1f(pvfVar2, i2, (byte) 10));
                                        return;
                                }
                            }
                        };
                        pvfVar.O = runnable3;
                        nm.i3(runnable3, 300L);
                    }
                }
                pvfVar.x0(true);
                return;
            case 7:
                xvf xvfVar = (xvf) obj;
                if (xvfVar.N && !TextUtils.equals(editable, xvfVar.O)) {
                    xvfVar.N = false;
                }
                xvfVar.z0();
                return;
            case 8:
                jwf jwfVar = (jwf) obj;
                if (jwfVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && jwfVar.b()) {
                    jwfVar.setError(false);
                }
                jwfVar.e();
                jwfVar.d();
                if (jwfVar.a.hasFocus()) {
                    jwfVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = jwfVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    return;
                }
                return;
            default:
                fv fvVar = (fv) obj;
                ImageView imageView = fvVar.N;
                if (editable.length() > 0 && fvVar.a0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                nm.U3(imageView, z3, true);
                String obj3 = editable.toString();
                l lVar = fvVar.F0;
                String lowerCase2 = obj3.toLowerCase();
                qm7 qm7Var = lVar.a1;
                if (qm7Var != null) {
                    nm.r(qm7Var);
                    lVar.a1 = null;
                }
                if (TextUtils.isEmpty(lowerCase2)) {
                    lVar.I.clear();
                    lVar.J = lowerCase2;
                    lVar.y0[0].c.H.clear();
                    lVar.b0(false);
                    boolean e = lVar.y0[0].e();
                    k[] kVarArr = lVar.y0;
                    if (e) {
                        if (kVarArr[0].getWebView() != null) {
                            dx0 webView = lVar.y0[0].getWebView();
                            webView.M = new ju(lVar, (byte) 7);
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
                        dx0 webView2 = lVar.y0[0].getWebView();
                        webView2.M = new ju(lVar, (byte) 7);
                        webView2.findAllAsync(lowerCase2);
                        lVar.f0();
                        return;
                    }
                    return;
                }
                qm7 qm7Var2 = new qm7(lVar, lowerCase2, i2, (byte) 3);
                lVar.a1 = qm7Var2;
                nm.i3(qm7Var2, 400L);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return;
            case 4:
                ((iqf) this.b).a(charSequence.toString());
                return;
            case 5:
            case 6:
            case 7:
            case 8:
            default:
                return;
        }
    }

    private final void a(Editable editable) {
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
}
