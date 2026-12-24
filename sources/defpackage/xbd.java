package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class xbd implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xbd(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void onReceiveValue(Object obj) {
        switch (this.a) {
            case 0:
                dcd dcdVar = (dcd) this.b;
                qw0 qw0Var = (qw0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                qw0Var.saveWebArchive(file.getAbsolutePath(), false, new xbd(dcdVar, qw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                dcd dcdVar2 = (dcd) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((qw0) this.c).evaluateJavascript(bm.z2(null, 2131624114).replace("$OPEN$", "false"), new Object());
                try {
                    yja yjaVar = new yja(file2);
                    dcdVar2.b = yjaVar;
                    if (!((ArrayList) yjaVar.c).isEmpty()) {
                        aVar.a(((yp6) ((ArrayList) dcdVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                bdd bddVar = (bdd) this.b;
                WebView webView = (WebView) this.d;
                d26 d26Var = (d26) this.e;
                String str3 = (String) obj;
                bm.r((ptc) this.c);
                synchronized (bddVar.a) {
                    if (!bddVar.u && bddVar.o == webView && bddVar.p == d26Var && !bddVar.r) {
                        if (!"true".equals(str3)) {
                            zf4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            bddVar.q();
                            return;
                        } else if (!bddVar.j(webView)) {
                            bddVar.h();
                            return;
                        } else {
                            bddVar.s = false;
                            bddVar.r = true;
                            zf4.b("WEB proxy: Base64 bridge ready");
                            bddVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
