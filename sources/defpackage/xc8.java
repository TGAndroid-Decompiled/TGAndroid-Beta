package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.m;
public final class xc8 extends WebViewClient {
    public final byte a;
    public final Context b;
    public final m c;

    public xc8(m mVar, Context context, byte b) {
        this.a = b;
        this.c = mVar;
        this.b = context;
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        byte b = this.a;
        m mVar = this.c;
        switch (b) {
            case 0:
                super.onPageFinished(webView, str);
                mVar.D0 = false;
                mVar.V0(true, false);
                mVar.Y0();
                return;
            default:
                super.onPageFinished(webView, str);
                mVar.D0 = false;
                mVar.V0(true, false);
                mVar.Y0();
                return;
        }
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        byte b = this.a;
        m mVar = this.c;
        switch (b) {
            case 0:
                try {
                    if (!nm.O1(mVar.getParentActivity())) {
                        return true;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mVar.c1, mVar.getParentActivity());
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = fj6.M0(2131752027, null);
                    zeVar.X = nm.S2(fj6.M0(2131752028, null), -1, 0, new kv7(this, (byte) 22), null);
                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                    alertDialog$Builder.o();
                    return true;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return false;
                }
            default:
                try {
                    if (!nm.O1(mVar.getParentActivity())) {
                        return true;
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, mVar.c1, mVar.getParentActivity());
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = fj6.M0(2131752027, null);
                    zeVar2.X = nm.S2(fj6.M0(2131752028, null), -1, 0, new kv7(this, (byte) 24), null);
                    alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                    alertDialog$Builder2.o();
                    return true;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return false;
                }
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        boolean z;
        Uri parse;
        byte b = this.a;
        Context context = this.b;
        boolean z2 = false;
        m mVar = this.c;
        switch (b) {
            case 0:
                try {
                    Uri parse2 = Uri.parse(str);
                    if ("t.me".equals(parse2.getHost())) {
                        mVar.q0();
                    } else if (!m.l1.contains(parse2.getScheme())) {
                        if (m.k1.contains(parse2.getScheme())) {
                            return false;
                        }
                        try {
                            if (mVar.getParentActivity() != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                mVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", parse2), 210);
                            }
                        } catch (ActivityNotFoundException unused) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = mVar.t0;
                            zeVar.X = fj6.M0(2131746961, null);
                            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                            alertDialog$Builder.o();
                        }
                    }
                    return true;
                } catch (Exception unused2) {
                    return false;
                }
            default:
                mVar.H = !str.equals(mVar.y);
                try {
                    parse = Uri.parse(str);
                } catch (Exception unused3) {
                }
                if ("t.me".equals(parse.getHost())) {
                    mVar.q0();
                    return true;
                } else if (m.l1.contains(parse.getScheme())) {
                    return true;
                } else {
                    if (!m.k1.contains(parse.getScheme())) {
                        try {
                            if (mVar.getParentActivity() != null) {
                                z2 = true;
                            }
                            if (!z2) {
                                return true;
                            }
                            mVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", parse), 210);
                            return true;
                        } catch (ActivityNotFoundException unused4) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = mVar.t0;
                            zeVar2.X = fj6.M0(2131746961, null);
                            alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                            alertDialog$Builder2.o();
                            return true;
                        }
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
        }
    }
}
