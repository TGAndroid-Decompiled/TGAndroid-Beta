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
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class zx0 extends WebChromeClient {
    public df a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final cy0 e;

    public zx0(cy0 cy0Var, Context context, boolean z, long j) {
        this.e = cy0Var;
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
        kx0 kx0Var;
        cy0 cy0Var = this.e;
        cy0Var.b("onCloseWindow " + webView);
        hy0 hy0Var = cy0Var.U;
        if (hy0Var != null && (kx0Var = hy0Var.c) != null) {
            kx0Var.z();
        } else {
            Runnable runnable = cy0Var.b0;
            if (runnable != null) {
                runnable.run();
                cy0Var.b0 = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e T;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        cy0 cy0Var = this.e;
        cy0Var.b(str);
        String url = cy0Var.getUrl();
        if (kq7.w1(mfe.w0).W2()) {
            if (cy0Var.U == null || (T = LaunchActivity.T()) == null) {
                return false;
            }
            if (T.getParentLayout() instanceof ActionBarLayout) {
                T = ((ActionBarLayout) T.getParentLayout()).getSheetFragment();
            }
            o createArticleViewer = T.createArticleViewer(true);
            if (createArticleViewer.y0 != null) {
                int i = 0;
                while (true) {
                    m[] mVarArr = createArticleViewer.y0;
                    if (i >= mVarArr.length) {
                        break;
                    }
                    m mVar = mVarArr[i];
                    if (mVar != null) {
                        mVar.f.setOpener(cy0Var);
                    }
                    i++;
                }
            }
            cy0 cy0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            m mVar2 = createArticleViewer.y0[0];
            if (mVar2 != null && mVar2.e()) {
                if (createArticleViewer.y0[0].getWebView() == null) {
                    createArticleViewer.y0[0].f.a();
                }
                cy0Var2 = createArticleViewer.y0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                cy0Var2.H = url;
            }
            cy0Var.b("onCreateWindow: newWebView=" + cy0Var2);
            if (cy0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(cy0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new yx0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        df dfVar = this.a;
        cy0 cy0Var = this.e;
        if (dfVar != null) {
            cy0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        cy0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String L0;
        int i;
        int i2;
        cy0 cy0Var = this.e;
        hy0 hy0Var = cy0Var.U;
        if (hy0Var != null && hy0Var.d0 != null) {
            cy0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                L0 = zfe.r(cy0Var.U.b0);
            } else {
                L0 = an.L0(cy0Var.getUrl(), false);
            }
            hy0 hy0Var2 = cy0Var.U;
            Activity activity = hy0Var2.d0;
            krd krdVar = hy0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752846;
            } else {
                i = 2131742252;
            }
            String a0 = qo6.a0(null, null, i, L0);
            if (z) {
                i2 = 2131752845;
            } else {
                i2 = 2131742251;
            }
            df W = dl.W(activity, krdVar, strArr, 2131624140, a0, qo6.a0(null, null, i2, L0), new tx0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        cy0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        krd krdVar;
        String a0;
        boolean[] zArr = {false};
        hy0 hy0Var = this.e.U;
        if (hy0Var == null) {
            krdVar = null;
        } else {
            krdVar = hy0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, this.b);
        if (this.c) {
            a0 = dm3.k(mfe.w0, this.d);
        } else {
            a0 = qo6.a0(null, null, 2131742248, str);
        }
        df dfVar = alertDialog$Builder.a;
        dfVar.V = a0;
        dfVar.X = str2;
        alertDialog$Builder.j(qo6.M0(2131747396, null), new vx0(zArr, jsResult, (byte) 2));
        dfVar.setOnDismissListener(new wx0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        krd krdVar;
        String a0;
        boolean[] zArr = {false};
        hy0 hy0Var = this.e.U;
        if (hy0Var == null) {
            krdVar = null;
        } else {
            krdVar = hy0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, this.b);
        if (this.c) {
            a0 = dm3.k(mfe.w0, this.d);
        } else {
            a0 = qo6.a0(null, null, 2131742248, str);
        }
        df dfVar = alertDialog$Builder.a;
        dfVar.V = a0;
        dfVar.X = str2;
        alertDialog$Builder.g(qo6.M0(2131752532, null), new vx0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(qo6.M0(2131747396, null), new vx0(zArr, jsResult, (byte) 1));
        dfVar.setOnDismissListener(new wx0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        krd krdVar;
        String a0;
        hy0 hy0Var = this.e.U;
        if (hy0Var == null) {
            krdVar = null;
        } else {
            krdVar = hy0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        if (this.c) {
            a0 = dm3.k(mfe.w0, this.d);
        } else {
            a0 = qo6.a0(null, null, 2131742248, str);
        }
        df dfVar = alertDialog$Builder.a;
        dfVar.V = a0;
        dfVar.X = str2;
        o04 o04Var = new o04(context, krdVar);
        o04Var.v0 = true;
        o04Var.setTextSize(1, 18.0f);
        qsd.X(o04Var, ord.d5, krdVar);
        qsd.l(o04Var, 34, ord.Gi, krdVar);
        o04Var.setFocusable(true);
        o04Var.setInputType(147457);
        qsd.F(o04Var, ord.e6, ord.f6, ord.j7, krdVar);
        o04Var.setImeOptions(6);
        o04Var.setBackgroundDrawable(null);
        o04Var.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        o04Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(o04Var, tzg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        dfVar.a = an.M(292.0f);
        alertDialog$Builder.g(qo6.M0(2131752532, null), new n(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(qo6.M0(2131747396, null), new dg(zArr, (Object) jsPromptResult, (Object) o04Var, (byte) 6));
        alertDialog$Builder.i(new bh(zArr, jsPromptResult, (byte) 8));
        dfVar.S = new ux0(o04Var, (byte) 0);
        o04Var.setOnEditorActionListener(new xx0(zArr, jsPromptResult, o04Var, alertDialog$Builder.o()));
        an.h3(new lu0(o04Var, (byte) 4));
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
        df dfVar = this.a;
        if (dfVar != null) {
            dfVar.dismiss();
            this.a = null;
        }
        cy0 cy0Var = this.e;
        if (cy0Var.U == null) {
            cy0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        cy0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            L0 = zfe.r(cy0Var.U.b0);
        } else {
            L0 = an.L0(cy0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            hy0 hy0Var = cy0Var.U;
            if (hy0Var.d0 == null) {
                permissionRequest.deny();
            } else if (hy0Var.T0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        hy0 hy0Var2 = cy0Var.U;
                        Activity activity = hy0Var2.d0;
                        krd krdVar = hy0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752844;
                        } else {
                            i5 = 2131742250;
                        }
                        String a0 = qo6.a0(null, null, i5, L0);
                        if (z) {
                            i6 = 2131752843;
                        } else {
                            i6 = 2131742249;
                        }
                        df W = dl.W(activity, krdVar, strArr, 2131624141, a0, qo6.a0(null, null, i6, L0), new rx0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                hy0 hy0Var3 = cy0Var.U;
                Activity activity2 = hy0Var3.d0;
                krd krdVar2 = hy0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752849;
                } else {
                    i3 = 2131742254;
                }
                String a02 = qo6.a0(null, null, i3, L0);
                if (z) {
                    i4 = 2131752848;
                } else {
                    i4 = 2131742253;
                }
                df W2 = dl.W(activity2, krdVar2, strArr2, 2131624137, a02, qo6.a0(null, null, i4, L0), new rx0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    hy0 hy0Var4 = cy0Var.U;
                    Activity activity3 = hy0Var4.d0;
                    krd krdVar3 = hy0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752851;
                    } else {
                        i = 2131742256;
                    }
                    String a03 = qo6.a0(null, null, i, L0);
                    if (z) {
                        i2 = 2131752850;
                    } else {
                        i2 = 2131742255;
                    }
                    df W3 = dl.W(activity3, krdVar3, strArr3, 2131624137, a03, qo6.a0(null, null, i2, L0), new sx0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        df dfVar = this.a;
        cy0 cy0Var = this.e;
        if (dfVar != null) {
            cy0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        cy0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        cy0 cy0Var = this.e;
        hy0 hy0Var = cy0Var.U;
        if (hy0Var != null && hy0Var.x != null) {
            cy0Var.b("onProgressChanged " + i + "%");
            cy0Var.U.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        cy0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        cy0 cy0Var = this.e;
        HashMap hashMap = cy0Var.T;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        cy0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(cy0Var.getUrl(), cy0Var.P) || cy0Var.S == null || bitmap.getWidth() > cy0Var.S.getWidth())) {
            cy0Var.S = bitmap;
            cy0Var.P = cy0Var.getUrl();
            cy0Var.Q = true;
            cy0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(cy0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(cy0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        cy0 cy0Var = this.e;
        cy0Var.b("onReceivedTitle title=" + str);
        if (!cy0Var.h) {
            cy0Var.N = true;
            cy0Var.O = str;
        }
        hy0 hy0Var = cy0Var.U;
        if (hy0Var != null) {
            hy0Var.F();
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
        cy0 cy0Var = this.e;
        Activity X = an.X(cy0Var.getContext());
        boolean z = false;
        if (X == null) {
            cy0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        hy0 hy0Var = cy0Var.U;
        if (hy0Var == null) {
            cy0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = hy0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        cy0Var.U.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        cy0Var.b("onShowFileChooser: true");
        return true;
    }
}
