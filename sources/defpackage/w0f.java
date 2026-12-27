package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class w0f implements TextWatcher {
    public final byte a;
    public final Object b;

    public w0f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.a;
        String str2 = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c1f) obj).K0();
                return;
            case 1:
                final k1f k1fVar = (k1f) obj;
                ArrayList arrayList = k1fVar.w;
                arrayList.clear();
                final String trim = editable.toString().trim();
                Runnable runnable = k1fVar.O;
                if (runnable != null) {
                    an.r(runnable);
                    k1fVar.O = null;
                }
                if (k1fVar.I != 0) {
                    k1fVar.getConnectionsManager().cancelRequest(k1fVar.I, true);
                    k1fVar.I = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim)) {
                    str = trim;
                } else {
                    str = null;
                }
                k1fVar.y = str;
                if (str == null && trim != null && trim.length() <= 126) {
                    String lowerCase = trim.toLowerCase(Locale.ROOT);
                    if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str2 = lowerCase;
                    }
                }
                k1fVar.H = str2;
                final int i = k1fVar.N + 1;
                k1fVar.N = i;
                if (!TextUtils.isEmpty(trim) && k1fVar.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                k1fVar.P = z;
                k1fVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                z71 z71Var = k1fVar.d0;
                if (z71Var != null) {
                    if (k1fVar.y != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z71Var.setEnabled(z2);
                }
                if (!TextUtils.isEmpty(trim) && k1fVar.y == null && k1fVar.H == null) {
                    k1fVar.r0(trim);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r4;
                            k1f k1fVar2 = k1fVar;
                            switch (b2) {
                                case 0:
                                    k1fVar2.o0(i, trim);
                                    return;
                                default:
                                    k1fVar2.O = null;
                                    oda odaVar = k1fVar2.x;
                                    int i2 = i;
                                    odaVar.h(trim, true, false, false, false, false, 0L, false, 0, i2, 0L, new hhe(k1fVar2, i2, (byte) 7));
                                    return;
                            }
                        }
                    };
                    k1fVar.O = runnable2;
                    an.i3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    k1fVar.a.j3.O(true);
                    final String str3 = k1fVar.H;
                    if (str3 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r4;
                                k1f k1fVar2 = k1fVar;
                                switch (b2) {
                                    case 0:
                                        k1fVar2.o0(i, str3);
                                        return;
                                    default:
                                        k1fVar2.O = null;
                                        oda odaVar = k1fVar2.x;
                                        int i2 = i;
                                        odaVar.h(str3, true, false, false, false, false, 0L, false, 0, i2, 0L, new hhe(k1fVar2, i2, (byte) 7));
                                        return;
                                }
                            }
                        };
                        k1fVar.O = runnable3;
                        an.i3(runnable3, 300L);
                    }
                }
                k1fVar.x0(true);
                return;
            case 2:
                r1f r1fVar = (r1f) obj;
                if (r1fVar.N && !TextUtils.equals(editable, r1fVar.O)) {
                    r1fVar.N = false;
                }
                r1fVar.z0();
                return;
            case 3:
                e2f e2fVar = (e2f) obj;
                if (e2fVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && e2fVar.b()) {
                    e2fVar.setError(false);
                }
                e2fVar.e();
                e2fVar.d();
                if (e2fVar.a.hasFocus()) {
                    e2fVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = e2fVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    return;
                }
                return;
            default:
                tv tvVar = (tv) obj;
                ImageView imageView = tvVar.N;
                if (editable.length() > 0 && tvVar.a0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                an.U3(imageView, z3, true);
                String obj2 = editable.toString();
                o oVar = tvVar.F0;
                String lowerCase2 = obj2.toLowerCase();
                ps7 ps7Var = oVar.a1;
                if (ps7Var != null) {
                    an.r(ps7Var);
                    oVar.a1 = null;
                }
                if (TextUtils.isEmpty(lowerCase2)) {
                    oVar.I.clear();
                    oVar.J = lowerCase2;
                    oVar.y0[0].c.H.clear();
                    oVar.b0(false);
                    boolean e = oVar.y0[0].e();
                    m[] mVarArr = oVar.y0;
                    if (e) {
                        if (mVarArr[0].getWebView() != null) {
                            cy0 webView = oVar.y0[0].getWebView();
                            webView.M = new xu(oVar, (byte) 7);
                            webView.findAllAsync("");
                            oVar.f0();
                        }
                    } else {
                        mVarArr[0].b.n1();
                        oVar.U(0);
                    }
                    oVar.b1 = -1;
                    return;
                }
                int i2 = oVar.b1 + 1;
                oVar.b1 = i2;
                if (oVar.y0[0].e()) {
                    oVar.b0(true);
                    if (oVar.y0[0].getWebView() != null) {
                        cy0 webView2 = oVar.y0[0].getWebView();
                        webView2.M = new xu(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase2);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                ps7 ps7Var2 = new ps7(oVar, lowerCase2, i2, (byte) 3);
                oVar.a1 = ps7Var2;
                an.i3(ps7Var2, 400L);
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
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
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
}
