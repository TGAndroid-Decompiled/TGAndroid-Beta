package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.LinearLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class zw0 extends WebChromeClient {
    public ze a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final cx0 e;

    public zw0(cx0 cx0Var, Context context, boolean z, long j) {
        this.e = cx0Var;
        this.b = context;
        this.c = z;
        this.d = j;
    }

    @Override
    public final Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
    }

    @Override
    public final void onCloseWindow(WebView webView) {
        kw0 kw0Var;
        cx0 cx0Var = this.e;
        cx0Var.b("onCloseWindow " + webView);
        hx0 hx0Var = cx0Var.U;
        if (hx0Var != null && (kw0Var = hx0Var.c) != null) {
            kw0Var.x0();
        } else {
            Runnable runnable = cx0Var.b0;
            if (runnable != null) {
                runnable.run();
                cx0Var.b0 = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e T;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        cx0 cx0Var = this.e;
        cx0Var.b(str);
        String url = cx0Var.getUrl();
        if (gj7.w1(b6f.w0).W2()) {
            if (cx0Var.U == null || (T = LaunchActivity.T()) == null) {
                return false;
            }
            if (T.getParentLayout() instanceof ActionBarLayout) {
                T = ((ActionBarLayout) T.getParentLayout()).getSheetFragment();
            }
            l createArticleViewer = T.createArticleViewer(true);
            if (createArticleViewer.y0 != null) {
                int i = 0;
                while (true) {
                    k[] kVarArr = createArticleViewer.y0;
                    if (i >= kVarArr.length) {
                        break;
                    }
                    k kVar = kVarArr[i];
                    if (kVar != null) {
                        kVar.f.setOpener(cx0Var);
                    }
                    i++;
                }
            }
            cx0 cx0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            k kVar2 = createArticleViewer.y0[0];
            if (kVar2 != null && kVar2.e()) {
                if (createArticleViewer.y0[0].getWebView() == null) {
                    createArticleViewer.y0[0].f.a();
                }
                cx0Var2 = createArticleViewer.y0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                cx0Var2.H = url;
            }
            cx0Var.b("onCreateWindow: newWebView=" + cx0Var2);
            if (cx0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(cx0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new yw0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        ze zeVar = this.a;
        cx0 cx0Var = this.e;
        if (zeVar != null) {
            cx0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        cx0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String L0;
        int i;
        int i2;
        cx0 cx0Var = this.e;
        hx0 hx0Var = cx0Var.U;
        if (hx0Var != null && hx0Var.d0 != null) {
            cx0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                L0 = n6f.r(cx0Var.U.b0);
            } else {
                L0 = nm.L0(cx0Var.getUrl(), false);
            }
            hx0 hx0Var2 = cx0Var.U;
            Activity activity = hx0Var2.d0;
            wie wieVar = hx0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752846;
            } else {
                i = 2131742252;
            }
            String a0 = ki6.a0(null, null, i, L0);
            if (z) {
                i2 = 2131752845;
            } else {
                i2 = 2131742251;
            }
            ze W = qk.W(activity, wieVar, strArr, 2131624140, a0, ki6.a0(null, null, i2, L0), new tw0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        cx0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        wie wieVar;
        String a0;
        boolean[] zArr = {false};
        hx0 hx0Var = this.e.U;
        if (hx0Var == null) {
            wieVar = null;
        } else {
            wieVar = hx0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, this.b);
        if (this.c) {
            a0 = fj3.k(b6f.w0, this.d);
        } else {
            a0 = ki6.a0(null, null, 2131742248, str);
        }
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a0;
        zeVar.X = str2;
        alertDialog$Builder.j(ki6.M0(2131747396, null), new vw0(zArr, jsResult, (byte) 2));
        zeVar.setOnDismissListener(new ww0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        wie wieVar;
        String a0;
        boolean[] zArr = {false};
        hx0 hx0Var = this.e.U;
        if (hx0Var == null) {
            wieVar = null;
        } else {
            wieVar = hx0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, this.b);
        if (this.c) {
            a0 = fj3.k(b6f.w0, this.d);
        } else {
            a0 = ki6.a0(null, null, 2131742248, str);
        }
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a0;
        zeVar.X = str2;
        alertDialog$Builder.g(ki6.M0(2131752532, null), new vw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(ki6.M0(2131747396, null), new vw0(zArr, jsResult, (byte) 1));
        zeVar.setOnDismissListener(new ww0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        wie wieVar;
        String a0;
        hx0 hx0Var = this.e.U;
        if (hx0Var == null) {
            wieVar = null;
        } else {
            wieVar = hx0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        if (this.c) {
            a0 = fj3.k(b6f.w0, this.d);
        } else {
            a0 = ki6.a0(null, null, 2131742248, str);
        }
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a0;
        zeVar.X = str2;
        nx3 nx3Var = new nx3(context, wieVar);
        nx3Var.v0 = true;
        nx3Var.setTextSize(1, 18.0f);
        cke.X(nx3Var, aje.d5, wieVar);
        cke.l(nx3Var, 34, aje.Gi, wieVar);
        nx3Var.setFocusable(true);
        nx3Var.setInputType(147457);
        cke.F(nx3Var, aje.e6, aje.f6, aje.j7, wieVar);
        nx3Var.setImeOptions(6);
        nx3Var.setBackgroundDrawable(null);
        nx3Var.setPadding(0, nm.M(6.0f), 0, nm.M(6.0f));
        nx3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(nx3Var, nqh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        zeVar.a = nm.M(292.0f);
        alertDialog$Builder.g(ki6.M0(2131752532, null), new n(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(ki6.M0(2131747396, null), new ag(zArr, (Object) jsPromptResult, (Object) nx3Var, (byte) 6));
        alertDialog$Builder.i(new yg(zArr, jsPromptResult, (byte) 8));
        zeVar.S = new uw0(nx3Var, (byte) 0);
        nx3Var.setOnEditorActionListener(new xw0(zArr, jsPromptResult, nx3Var, alertDialog$Builder.o()));
        nm.h3(new nt0(nx3Var, (byte) 4));
        return true;
    }

    @Override
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        String L0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ze zeVar = this.a;
        if (zeVar != null) {
            zeVar.dismiss();
            this.a = null;
        }
        cx0 cx0Var = this.e;
        if (cx0Var.U == null) {
            cx0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        cx0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            L0 = n6f.r(cx0Var.U.b0);
        } else {
            L0 = nm.L0(cx0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            hx0 hx0Var = cx0Var.U;
            if (hx0Var.d0 == null) {
                permissionRequest.deny();
            } else if (hx0Var.T0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        hx0 hx0Var2 = cx0Var.U;
                        Activity activity = hx0Var2.d0;
                        wie wieVar = hx0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752844;
                        } else {
                            i5 = 2131742250;
                        }
                        String a0 = ki6.a0(null, null, i5, L0);
                        if (z) {
                            i6 = 2131752843;
                        } else {
                            i6 = 2131742249;
                        }
                        ze W = qk.W(activity, wieVar, strArr, 2131624141, a0, ki6.a0(null, null, i6, L0), new rw0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                hx0 hx0Var3 = cx0Var.U;
                Activity activity2 = hx0Var3.d0;
                wie wieVar2 = hx0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752849;
                } else {
                    i3 = 2131742254;
                }
                String a02 = ki6.a0(null, null, i3, L0);
                if (z) {
                    i4 = 2131752848;
                } else {
                    i4 = 2131742253;
                }
                ze W2 = qk.W(activity2, wieVar2, strArr2, 2131624137, a02, ki6.a0(null, null, i4, L0), new rw0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    hx0 hx0Var4 = cx0Var.U;
                    Activity activity3 = hx0Var4.d0;
                    wie wieVar3 = hx0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752851;
                    } else {
                        i = 2131742256;
                    }
                    String a03 = ki6.a0(null, null, i, L0);
                    if (z) {
                        i2 = 2131752850;
                    } else {
                        i2 = 2131742255;
                    }
                    ze W3 = qk.W(activity3, wieVar3, strArr3, 2131624137, a03, ki6.a0(null, null, i2, L0), new sw0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        ze zeVar = this.a;
        cx0 cx0Var = this.e;
        if (zeVar != null) {
            cx0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        cx0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        cx0 cx0Var = this.e;
        hx0 hx0Var = cx0Var.U;
        if (hx0Var != null && hx0Var.x != null) {
            cx0Var.b("onProgressChanged " + i + "%");
            cx0Var.U.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        cx0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        cx0 cx0Var = this.e;
        HashMap hashMap = cx0Var.T;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        cx0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(cx0Var.getUrl(), cx0Var.P) || cx0Var.S == null || bitmap.getWidth() > cx0Var.S.getWidth())) {
            cx0Var.S = bitmap;
            cx0Var.P = cx0Var.getUrl();
            cx0Var.Q = true;
            cx0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(cx0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(cx0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        cx0 cx0Var = this.e;
        cx0Var.b("onReceivedTitle title=" + str);
        if (!cx0Var.h) {
            cx0Var.N = true;
            cx0Var.O = str;
        }
        hx0 hx0Var = cx0Var.U;
        if (hx0Var != null) {
            hx0Var.F();
        }
        super.onReceivedTitle(webView, str);
    }

    @Override
    public final void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        this.e.b("onReceivedTouchIconUrl url=" + str + " precomposed=" + z);
        super.onReceivedTouchIconUrl(webView, str, z);
    }

    @Override
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        cx0 cx0Var = this.e;
        Activity X = nm.X(cx0Var.getContext());
        boolean z = false;
        if (X == null) {
            cx0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        hx0 hx0Var = cx0Var.U;
        if (hx0Var == null) {
            cx0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = hx0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        cx0Var.U.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        cx0Var.b("onShowFileChooser: true");
        return true;
    }
}
