package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class wt implements yvc {
    public final byte a;
    public final o b;

    public wt(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                b6 b6Var = oVar.u0;
                float f = -((Integer) obj).intValue();
                oVar.t0 = f;
                b6Var.setTranslationY(((1.0f - oVar.d1) * cm.M(51.0f)) + f);
                return;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    oVar.l0.f0.setText(str);
                    uu0 uu0Var = oVar.l0.f0;
                    uu0Var.setSelection(uu0Var.getText().length());
                    cm.H3(oVar.l0.f0);
                    return;
                }
                return;
            case 2:
                String str2 = (String) obj;
                if (oVar.P != null && str2 != null) {
                    oVar.l0.k(false);
                    if (l21.g(Uri.parse(str2), false, null)) {
                        rx rxVar = oVar.O;
                        if (rxVar != null) {
                            rxVar.a(true);
                        }
                        l21.m(oVar.P, str2, false, false, null);
                        return;
                    } else if (!l21.n(oVar.P, str2, false)) {
                        m mVar = oVar.y0[0];
                        if (mVar != null && mVar.getWebView() != null) {
                            oVar.y0[0].getWebView().loadUrl(str2);
                            return;
                        } else {
                            l21.p(str2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            default:
                n21 n21Var = (n21) obj;
                if (oVar.P != null && n21Var != null) {
                    oVar.l0.k(false);
                    m mVar2 = oVar.y0[0];
                    if (mVar2 != null && mVar2.getWebView() != null) {
                        oVar.y0[0].getWebView().d(n21Var.c, n21Var.d);
                        return;
                    } else {
                        l21.p(n21Var.c);
                        return;
                    }
                }
                return;
        }
    }
}
