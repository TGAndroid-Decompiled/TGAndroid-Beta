package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class w1d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, v1d v1dVar) {
        if (z1d.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new py0(new gh9(v1dVar, (byte) 20)));
            return;
        }
        n1d.c("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static b2d c(WebView webView) {
        if (z1d.e.b() && a) {
            WeakHashMap weakHashMap = b;
            b2d b2dVar = (b2d) weakHashMap.get(webView);
            if (b2dVar == null) {
                b2d b2dVar2 = new b2d(a2d.a.createWebView(webView));
                weakHashMap.put(webView, b2dVar2);
                return b2dVar2;
            }
            return b2dVar;
        }
        return new b2d(a2d.a.createWebView(webView));
    }
}
