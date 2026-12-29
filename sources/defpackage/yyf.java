package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class yyf implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yyf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                fzf fzfVar = (fzf) this.b;
                dx0 dx0Var = (dx0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                dx0Var.saveWebArchive(file.getAbsolutePath(), false, new yyf(fzfVar, dx0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                fzf fzfVar2 = (fzf) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((dx0) this.c).evaluateJavascript(nm.z2(null, 2131624130).replace("$OPEN$", "false"), new Object());
                try {
                    zia ziaVar = new zia(file2);
                    fzfVar2.b = ziaVar;
                    if (!((ArrayList) ziaVar.c).isEmpty()) {
                        aVar.a(((gq6) ((ArrayList) fzfVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                d0g d0gVar = (d0g) this.b;
                WebView webView = (WebView) this.d;
                g26 g26Var = (g26) this.e;
                String str3 = (String) obj;
                nm.r((def) this.c);
                synchronized (d0gVar.a) {
                    if (!d0gVar.u && d0gVar.o == webView && d0gVar.p == g26Var && !d0gVar.r) {
                        if (!"true".equals(str3)) {
                            ug4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            d0gVar.q();
                            return;
                        } else if (!d0gVar.j(webView)) {
                            d0gVar.h();
                            return;
                        } else {
                            d0gVar.s = false;
                            d0gVar.r = true;
                            ug4.b("WEB proxy: Base64 bridge ready");
                            d0gVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
