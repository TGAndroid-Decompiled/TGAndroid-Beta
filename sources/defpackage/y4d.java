package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class y4d implements TextWatcher {
    public final byte a;
    public final Object b;

    public y4d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z4d z4dVar = (z4d) obj;
                if (z4dVar.K && !TextUtils.equals(editable, z4dVar.L)) {
                    z4dVar.K = false;
                }
                z4dVar.r0();
                return;
            case 1:
                m5d m5dVar = (m5d) obj;
                if (m5dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && m5dVar.b()) {
                    m5dVar.setError(false);
                }
                m5dVar.e();
                m5dVar.d();
                if (m5dVar.a.hasFocus()) {
                    m5dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable = m5dVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                tu tuVar = (tu) obj;
                ImageView imageView = tuVar.K;
                if (editable.length() > 0 && tuVar.U) {
                    z = true;
                } else {
                    z = false;
                }
                bm.S3(imageView, z, true);
                String obj2 = editable.toString();
                o oVar = tuVar.C0;
                String lowerCase = obj2.toLowerCase();
                ml7 ml7Var = oVar.X0;
                if (ml7Var != null) {
                    bm.r(ml7Var);
                    oVar.X0 = null;
                }
                if (TextUtils.isEmpty(lowerCase)) {
                    oVar.F.clear();
                    oVar.G = lowerCase;
                    oVar.v0[0].c.E.clear();
                    oVar.b0(false);
                    boolean e = oVar.v0[0].e();
                    m[] mVarArr = oVar.v0;
                    if (e) {
                        if (mVarArr[0].getWebView() != null) {
                            uw0 webView = oVar.v0[0].getWebView();
                            webView.J = new xt(oVar, (byte) 7);
                            webView.findAllAsync("");
                            oVar.f0();
                        }
                    } else {
                        mVarArr[0].b.m1();
                        oVar.U(0);
                    }
                    oVar.Y0 = -1;
                    return;
                }
                int i = oVar.Y0 + 1;
                oVar.Y0 = i;
                if (oVar.v0[0].e()) {
                    oVar.b0(true);
                    if (oVar.v0[0].getWebView() != null) {
                        uw0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new xt(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                ml7 ml7Var2 = new ml7(oVar, lowerCase, i, (byte) 3);
                oVar.X0 = ml7Var2;
                bm.g3(ml7Var2, 400L);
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
}
