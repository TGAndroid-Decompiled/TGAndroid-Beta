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
public final class vv0 extends WebChromeClient {
    public hd a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final yv0 e;

    public vv0(yv0 yv0Var, Context context, boolean z, long j) {
        this.e = yv0Var;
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
        gv0 gv0Var;
        yv0 yv0Var = this.e;
        yv0Var.b("onCloseWindow " + webView);
        cw0 cw0Var = yv0Var.R;
        if (cw0Var != null && (gv0Var = cw0Var.c) != null) {
            gv0Var.z();
        } else {
            Runnable runnable = yv0Var.V;
            if (runnable != null) {
                runnable.run();
                yv0Var.V = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        yv0 yv0Var = this.e;
        yv0Var.b(str);
        String url = yv0Var.getUrl();
        if (fg7.s1(dgc.t0).S2()) {
            if (yv0Var.R == null || (S = LaunchActivity.S()) == null) {
                return false;
            }
            if (S.getParentLayout() instanceof ActionBarLayout) {
                S = ((ActionBarLayout) S.getParentLayout()).getSheetFragment();
            }
            o createArticleViewer = S.createArticleViewer(true);
            if (createArticleViewer.v0 != null) {
                int i = 0;
                while (true) {
                    m[] mVarArr = createArticleViewer.v0;
                    if (i >= mVarArr.length) {
                        break;
                    }
                    m mVar = mVarArr[i];
                    if (mVar != null) {
                        mVar.f.setOpener(yv0Var);
                    }
                    i++;
                }
            }
            yv0 yv0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            m mVar2 = createArticleViewer.v0[0];
            if (mVar2 != null && mVar2.e()) {
                if (createArticleViewer.v0[0].getWebView() == null) {
                    createArticleViewer.v0[0].f.a();
                }
                yv0Var2 = createArticleViewer.v0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                yv0Var2.E = url;
            }
            yv0Var.b("onCreateWindow: newWebView=" + yv0Var2);
            if (yv0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(yv0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new uv0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        hd hdVar = this.a;
        yv0 yv0Var = this.e;
        if (hdVar != null) {
            yv0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        yv0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String K0;
        int i;
        int i2;
        yv0 yv0Var = this.e;
        cw0 cw0Var = yv0Var.R;
        if (cw0Var != null && cw0Var.a0 != null) {
            yv0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                K0 = rgc.r(yv0Var.R.V);
            } else {
                K0 = gl.K0(yv0Var.getUrl(), false);
            }
            cw0 cw0Var2 = yv0Var.R;
            Activity activity = cw0Var2.a0;
            atb atbVar = cw0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752876;
            } else {
                i = 2131742454;
            }
            String a0 = ue6.a0(null, null, i, K0);
            if (z) {
                i2 = 2131752875;
            } else {
                i2 = 2131742453;
            }
            hd W = ij.W(activity, atbVar, strArr, 2131624122, a0, ue6.a0(null, null, i2, K0), new pv0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        yv0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        atb atbVar;
        String a0;
        boolean[] zArr = {false};
        cw0 cw0Var = this.e.R;
        if (cw0Var == null) {
            atbVar = null;
        } else {
            atbVar = cw0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, this.b);
        if (this.c) {
            a0 = bh3.k(dgc.t0, this.d);
        } else {
            a0 = ue6.a0(null, null, 2131742450, str);
        }
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = a0;
        hdVar.U = str2;
        alertDialog$Builder.j(ue6.M0(2131747548, null), new rv0(zArr, jsResult, (byte) 2));
        hdVar.setOnDismissListener(new sv0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        atb atbVar;
        String a0;
        boolean[] zArr = {false};
        cw0 cw0Var = this.e.R;
        if (cw0Var == null) {
            atbVar = null;
        } else {
            atbVar = cw0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, this.b);
        if (this.c) {
            a0 = bh3.k(dgc.t0, this.d);
        } else {
            a0 = ue6.a0(null, null, 2131742450, str);
        }
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = a0;
        hdVar.U = str2;
        alertDialog$Builder.g(ue6.M0(2131752562, null), new rv0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(ue6.M0(2131747548, null), new rv0(zArr, jsResult, (byte) 1));
        hdVar.setOnDismissListener(new sv0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        atb atbVar;
        String a0;
        cw0 cw0Var = this.e.R;
        if (cw0Var == null) {
            atbVar = null;
        } else {
            atbVar = cw0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        if (this.c) {
            a0 = bh3.k(dgc.t0, this.d);
        } else {
            a0 = ue6.a0(null, null, 2131742450, str);
        }
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = a0;
        hdVar.U = str2;
        fv3 fv3Var = new fv3(context, atbVar);
        fv3Var.s0 = true;
        fv3Var.setTextSize(1, 18.0f);
        cub.X(fv3Var, etb.j5, atbVar);
        cub.l(fv3Var, 34, etb.Oi, atbVar);
        fv3Var.setFocusable(true);
        fv3Var.setInputType(147457);
        cub.F(fv3Var, etb.k6, etb.l6, etb.p7, atbVar);
        fv3Var.setImeOptions(6);
        fv3Var.setBackgroundDrawable(null);
        fv3Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        fv3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(fv3Var, vxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        alertDialog$Builder.g(ue6.M0(2131752562, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(ue6.M0(2131747548, null), new he(zArr, (Object) jsPromptResult, (Object) fv3Var, (byte) 6));
        alertDialog$Builder.i(new ff(zArr, jsPromptResult, (byte) 8));
        hdVar.P = new qv0(fv3Var, (byte) 0);
        fv3Var.setOnEditorActionListener(new tv0(zArr, jsPromptResult, fv3Var, alertDialog$Builder.o(), (byte) 0));
        gl.d3(new gs0(fv3Var, (byte) 2));
        return true;
    }

    @Override
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        String K0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        hd hdVar = this.a;
        if (hdVar != null) {
            hdVar.dismiss();
            this.a = null;
        }
        yv0 yv0Var = this.e;
        if (yv0Var.R == null) {
            yv0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        yv0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            K0 = rgc.r(yv0Var.R.V);
        } else {
            K0 = gl.K0(yv0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            cw0 cw0Var = yv0Var.R;
            if (cw0Var.a0 == null) {
                permissionRequest.deny();
            } else if (cw0Var.Q0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        cw0 cw0Var2 = yv0Var.R;
                        Activity activity = cw0Var2.a0;
                        atb atbVar = cw0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752874;
                        } else {
                            i5 = 2131742452;
                        }
                        String a0 = ue6.a0(null, null, i5, K0);
                        if (z) {
                            i6 = 2131752873;
                        } else {
                            i6 = 2131742451;
                        }
                        hd W = ij.W(activity, atbVar, strArr, 2131624123, a0, ue6.a0(null, null, i6, K0), new nv0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                cw0 cw0Var3 = yv0Var.R;
                Activity activity2 = cw0Var3.a0;
                atb atbVar2 = cw0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752879;
                } else {
                    i3 = 2131742456;
                }
                String a02 = ue6.a0(null, null, i3, K0);
                if (z) {
                    i4 = 2131752878;
                } else {
                    i4 = 2131742455;
                }
                hd W2 = ij.W(activity2, atbVar2, strArr2, 2131624119, a02, ue6.a0(null, null, i4, K0), new nv0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    cw0 cw0Var4 = yv0Var.R;
                    Activity activity3 = cw0Var4.a0;
                    atb atbVar3 = cw0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752881;
                    } else {
                        i = 2131742458;
                    }
                    String a03 = ue6.a0(null, null, i, K0);
                    if (z) {
                        i2 = 2131752880;
                    } else {
                        i2 = 2131742457;
                    }
                    hd W3 = ij.W(activity3, atbVar3, strArr3, 2131624119, a03, ue6.a0(null, null, i2, K0), new ov0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        hd hdVar = this.a;
        yv0 yv0Var = this.e;
        if (hdVar != null) {
            yv0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        yv0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        yv0 yv0Var = this.e;
        cw0 cw0Var = yv0Var.R;
        if (cw0Var != null && cw0Var.x != null) {
            yv0Var.b("onProgressChanged " + i + "%");
            yv0Var.R.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        yv0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        yv0 yv0Var = this.e;
        HashMap hashMap = yv0Var.Q;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        yv0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(yv0Var.getUrl(), yv0Var.M) || yv0Var.P == null || bitmap.getWidth() > yv0Var.P.getWidth())) {
            yv0Var.P = bitmap;
            yv0Var.M = yv0Var.getUrl();
            yv0Var.N = true;
            yv0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(yv0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(yv0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        yv0 yv0Var = this.e;
        yv0Var.b("onReceivedTitle title=" + str);
        if (!yv0Var.h) {
            yv0Var.K = true;
            yv0Var.L = str;
        }
        cw0 cw0Var = yv0Var.R;
        if (cw0Var != null) {
            cw0Var.F();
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
        yv0 yv0Var = this.e;
        Activity X = gl.X(yv0Var.getContext());
        boolean z = false;
        if (X == null) {
            yv0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        cw0 cw0Var = yv0Var.R;
        if (cw0Var == null) {
            yv0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = cw0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        yv0Var.R.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        yv0Var.b("onShowFileChooser: true");
        return true;
    }
}
