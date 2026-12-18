package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class yid implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yid(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                fjd fjdVar = (fjd) this.b;
                ix0 ix0Var = (ix0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                ix0Var.saveWebArchive(file.getAbsolutePath(), false, new yid(fjdVar, ix0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                fjd fjdVar2 = (fjd) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((ix0) this.c).evaluateJavascript(cm.y2(null, 2131624129).replace("$OPEN$", "false"), new Object());
                try {
                    zpa zpaVar = new zpa(file2);
                    fjdVar2.b = zpaVar;
                    if (!((ArrayList) zpaVar.c).isEmpty()) {
                        aVar.a(((qu6) ((ArrayList) fjdVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                dkd dkdVar = (dkd) this.b;
                WebView webView = (WebView) this.d;
                x66 x66Var = (x66) this.e;
                String str3 = (String) obj;
                cm.r((i4d) this.c);
                synchronized (dkdVar.a) {
                    if (!dkdVar.u && dkdVar.o == webView && dkdVar.p == x66Var && !dkdVar.r) {
                        if (!"true".equals(str3)) {
                            pj4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            dkdVar.q();
                            return;
                        } else if (!dkdVar.j(webView)) {
                            dkdVar.h();
                            return;
                        } else {
                            dkdVar.s = false;
                            dkdVar.r = true;
                            pj4.b("WEB proxy: Base64 bridge ready");
                            dkdVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
