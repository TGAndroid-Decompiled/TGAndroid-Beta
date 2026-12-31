package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class zv0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zv0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2;
        String str2;
        Context context;
        long j;
        byte b = this.a;
        flb flbVar = flb.boolTrue;
        ?? r2 = 7;
        MediaMetadataRetriever mediaMetadataRetriever3 = null;
        r4 = null;
        String url = null;
        String str3 = null;
        MediaMetadataRetriever mediaMetadataRetriever4 = null;
        boolean z2 = true;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                try {
                    ww0 ww0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (ww0Var != null) {
                        boolean z3 = ww0.U0;
                        ww0Var.C(botWebViewContainer$BotWebViewProxy, ww0Var.d(), str4, str5);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                String str6 = (String) obj2;
                String str7 = (String) obj;
                ww0 ww0Var2 = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (ww0Var2 != null) {
                    boolean z4 = ww0.U0;
                    if (!ww0Var2.s0 && ww0Var2.c != null) {
                        if (ww0Var2.K0 != null && !TextUtils.equals(ww0Var2.getOriginHost(), ww0Var2.K0)) {
                            ww0Var2.e("onWebEventReceived ignore " + str6);
                            return;
                        }
                        ww0Var2.e("onWebEventReceived " + str6 + " " + str7);
                        str6.getClass();
                        char c = 65535;
                        switch (str6.hashCode()) {
                            case -1695046810:
                                if (str6.equals("actionBarColor")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -462720700:
                                if (str6.equals("navigationBarColor")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 479731943:
                                if (str6.equals("oauth_request")) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 675009138:
                                if (str6.equals("siteName")) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case 997530486:
                                if (str6.equals("allowScroll")) {
                                    c = 4;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                try {
                                    JSONArray b2 = l8i.b(str7);
                                    boolean equals = TextUtils.equals(str6, "actionBarColor");
                                    int argb = Color.argb((int) Math.round(b2.optDouble(3, 1.0d) * 255.0d), (int) Math.round(b2.optDouble(0)), (int) Math.round(b2.optDouble(1)), (int) Math.round(b2.optDouble(2)));
                                    sw0 sw0Var = ww0Var2.a;
                                    if (sw0Var != null) {
                                        if (equals) {
                                            sw0Var.s = true;
                                            sw0Var.x = argb;
                                        } else {
                                            sw0Var.w = true;
                                            sw0Var.y = argb;
                                        }
                                        int i2 = sw0.c0;
                                        sw0Var.e();
                                    }
                                    ww0Var2.c.J(argb, equals);
                                    return;
                                } catch (Exception unused) {
                                    return;
                                }
                            case 2:
                                ww0Var2.e("oauth_request " + str7);
                                if (ww0Var2.a != null) {
                                    String originHost = ww0Var2.getOriginHost();
                                    if (!TextUtils.isEmpty(originHost)) {
                                        try {
                                            String optString = l8i.c(str7).optString("url");
                                            ww0Var2.v("oauth_supported", ww0.x(1, "version"));
                                            if (!TextUtils.isEmpty(optString)) {
                                                ?? tLMethod = new TLMethod();
                                                tLMethod.url = optString;
                                                int i3 = tLMethod.flags;
                                                tLMethod.in_app_origin = originHost;
                                                tLMethod.flags = i3 | 12;
                                                ConnectionsManager.getInstance(ww0Var2.Q).sendRequest(tLMethod, new gv0((Object) ww0Var2, (Object) tLMethod, (Object) optString, (Object) originHost, (byte) 1), 2);
                                                return;
                                            }
                                            return;
                                        } catch (Exception e2) {
                                            qe4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 3:
                                ww0Var2.e("siteName " + str7);
                                sw0 sw0Var2 = ww0Var2.a;
                                if (sw0Var2 != null) {
                                    sw0Var2.r = str7;
                                    sw0Var2.e();
                                    return;
                                }
                                return;
                            case 4:
                                try {
                                    JSONArray b3 = l8i.b(str7);
                                    z = b3.optBoolean(0, true);
                                    try {
                                        z2 = b3.optBoolean(1, true);
                                    } catch (Exception unused2) {
                                    }
                                } catch (Exception unused3) {
                                    z = true;
                                }
                                if (ww0Var2.getParent() instanceof l22) {
                                    l22 l22Var = (l22) ww0Var2.getParent();
                                    l22Var.S = z;
                                    l22Var.T = z2;
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                jxb jxbVar = (jxb) obj;
                boolean d = loa.d(flbVar, (TLObject) obj2);
                cy0 cy0Var = ((xx0) obj3).d;
                if (d) {
                    ux0 ux0Var = cy0Var.H;
                    ux0Var.getClass();
                    ux0Var.v("emoji_status_access_requested", ww0.x("cancelled", "status"));
                    return;
                }
                new j41(cy0Var.u0, cy0Var.J).Z(jxbVar).k(true);
                return;
            case 3:
                ((e) obj2).presentFragment((wu1) obj);
                ((dz0) obj3).c = false;
                return;
            case 4:
                dz0 dz0Var = (dz0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                cz0 cz0Var = (cz0) obj;
                while (i < arrayList.size()) {
                    if (((az0) arrayList.get(i)).a == cz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                dz0Var.invalidate();
                return;
            case 5:
                e11 e11Var = (e11) obj3;
                u01 u01Var = (u01) obj2;
                c11 c11Var = (c11) obj;
                if (e11Var.d.get(Long.valueOf(u01Var.a)) == u01Var && u01Var.k.get(c11Var.a) == c11Var && c11Var.i == null && e11Var.c == 2) {
                    e11Var.r(u01Var, c11Var);
                    return;
                }
                return;
            case 6:
                m51 m51Var = (m51) obj3;
                jxb jxbVar2 = (jxb) obj2;
                TLObject tLObject = (TLObject) obj;
                if (jxbVar2 != null) {
                    m51Var.f.b(false);
                    j41.c0(jxbVar2);
                    return;
                } else if (loa.d(flb.boolFalse, tLObject)) {
                    m51Var.f.b(false);
                    loa.v(null, 2131743292, j41.b0(m51Var), null);
                    return;
                } else {
                    if (m51Var.I != null) {
                        m51Var.getMessagesController().i3(m51Var.getUserConfig().f(), 0, true, null);
                    }
                    m51Var.finishFragment();
                    return;
                }
            case 7:
                x51 x51Var = (x51) obj3;
                lnb lnbVar = (lnb) obj;
                ArrayList arrayList2 = x51Var.b;
                if (loa.d(flbVar, (TLObject) obj2)) {
                    if (arrayList2.contains(lnbVar)) {
                        arrayList2.remove(lnbVar);
                        ws7.f(x51Var.a).k(128, new Object[0]);
                    }
                    x51Var.f();
                    return;
                }
                qe4.g(new RuntimeException("Unexpected response from server!"), true);
                return;
            case 8:
                x51 x51Var2 = (x51) obj3;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.slug = (String) obj2;
                ConnectionsManager.getInstance(x51Var2.a).sendRequest(tLMethod2, new ym(x51Var2, (lnb) obj, (byte) 8));
                return;
            case 9:
                h81 h81Var = (h81) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                bf bfVar = (bf) obj;
                while (i < arrayList3.size()) {
                    ((k81) arrayList3.get(i)).a.delete();
                    i++;
                }
                pm.h3(new p11(h81Var, bfVar, (byte) 7));
                return;
            case 10:
                j81 j81Var = (j81) obj3;
                Pair pair = (Pair) obj2;
                yjf yjfVar = (yjf) obj;
                HashMap hashMap = j81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    j81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = j81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(yjfVar);
                return;
            case 11:
                e91 e91Var = (e91) obj3;
                k81 k81Var = (k81) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj;
                String str8 = "";
                try {
                    try {
                        try {
                            mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            try {
                                try {
                                    Uri fromFile = Uri.fromFile(k81Var.a);
                                    context = e91Var.getContext();
                                    mediaMetadataRetriever2.setDataSource(context, fromFile);
                                    str2 = mediaMetadataRetriever2.extractMetadata(7);
                                } catch (Throwable th2) {
                                    th = th2;
                                    mediaMetadataRetriever = mediaMetadataRetriever2;
                                    if (mediaMetadataRetriever != null) {
                                        try {
                                            mediaMetadataRetriever.release();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                str2 = "";
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            mediaMetadataRetriever = mediaMetadataRetriever3;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str = "";
                    }
                } catch (Throwable unused5) {
                }
                try {
                    str8 = mediaMetadataRetriever2.extractMetadata(2);
                    mediaMetadataRetriever2.release();
                    r2 = str2;
                    mediaMetadataRetriever3 = context;
                } catch (Exception e5) {
                    e = e5;
                    mediaMetadataRetriever4 = mediaMetadataRetriever2;
                    str = str2;
                    qe4.g(e, true);
                    r2 = str;
                    mediaMetadataRetriever3 = mediaMetadataRetriever4;
                    if (mediaMetadataRetriever4 != null) {
                        mediaMetadataRetriever4.release();
                        r2 = str;
                        mediaMetadataRetriever3 = mediaMetadataRetriever4;
                    }
                    pm.h3(new vd7(e91Var, k81Var, tL_documentAttributeAudio, (Object) r2, str8, (byte) 11));
                    return;
                }
                pm.h3(new vd7(e91Var, k81Var, tL_documentAttributeAudio, (Object) r2, str8, (byte) 11));
                return;
            case 12:
                ((n91) ((r31) obj3).c).y.finishFragment();
                ((wu1) obj2).w8(((o91) obj).h);
                return;
            case 13:
                ((la1) obj3).n0((jxb) obj2, (TLObject) obj);
                return;
            case 14:
                pm.g(((String[]) obj3)[0]);
                new j41(((sy0) obj2).H, (wue) obj).i(rf6.M0(2131748557, null)).j();
                return;
            case 15:
                ((yf1) obj3).p0((bf) obj2, (s8d) obj);
                return;
            case 16:
                ((vg1) obj3).c1((jxb) obj2, (TLObject) obj);
                return;
            case 17:
                iub iubVar = (iub) obj2;
                pm.g(iubVar.url);
                j41.b0((mh1) obj3).I(2131623994, rf6.M0(2131754318, null), pm.X2(rf6.a0(null, null, 2131754319, fc.R0(iubVar.commission_permille), iif.r((s8d) obj)))).j();
                return;
            case 18:
                ((mh1) obj3).N0((TLObject) obj2, (bf) obj);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj2;
                zue zueVar = (zue) obj;
                HashMap hashMap3 = ((ri1) obj3).x;
                if (tLObject2 instanceof mbd) {
                    ibd ibdVar = (ibd) tLObject2;
                    String t = le4.t(null, ibdVar.document);
                    if (!hashMap3.containsKey(t)) {
                        hashMap3.put(t, zueVar);
                        le4.I(zueVar.I).a0(ibdVar.document, ibdVar, 1, 1);
                        return;
                    }
                    return;
                }
                zueVar.f = true;
                return;
            case 20:
                ej1 ej1Var = (ej1) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (((jxb) obj2) == null) {
                    ej1Var.g0 = ((umd) tLObject3).invites.get(0);
                }
                ej1Var.f0 = false;
                w86 w86Var = ej1Var.T;
                kxb kxbVar = ej1Var.g0;
                if (kxbVar != null) {
                    str3 = kxbVar.link;
                }
                w86Var.setLink(str3);
                return;
            case 21:
                ((t4b) obj3).showDialog(gk1.J((wue) obj, (Activity) obj2, false));
                return;
            case 22:
                gk1 gk1Var = (gk1) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj;
                if (tLObject4 instanceof qrd) {
                    j4h.u(activity, ((qrd) tLObject4).url);
                }
                pm.i3(new mj1(gk1Var, (byte) 6), 1000L);
                return;
            case 23:
                ((wu1) obj3).ca((s8d) obj2, (rwb) obj);
                return;
            case 24:
                z77 z77Var = (z77) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj;
                tz1 tz1Var = ((wu1) obj3).g4;
                if (tz1Var != null) {
                    if (characterStyle instanceof hff) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof tq4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    tz1Var.b(z77Var, url);
                    return;
                }
                return;
            case 25:
                pm.h3(new xi1((nv0) obj, ((wu1) obj3).getMessagesStorage().k0(((jub) obj2).user_id), (byte) 9));
                return;
            case 26:
                wu1 wu1Var = (wu1) obj3;
                b1d b1dVar = (b1d) obj2;
                z77 z77Var2 = (z77) obj;
                Activity parentActivity = wu1Var.getParentActivity();
                if (b1dVar != null) {
                    j = b1dVar.schedule_date;
                } else {
                    j = 0;
                }
                sk.Q(parentActivity, j, new cg(wu1Var, b1dVar, z77Var2, (byte) 13), wu1Var.getResourceProvider(), 0).u();
                return;
            case 27:
                ((wu1) obj3).B8((wk) obj2, (Runnable) obj);
                return;
            case 28:
                ((wu1) obj3).x9((TLObject) obj2, (s8d) obj);
                return;
            default:
                ((ny9) obj2).dismiss();
                ((wu1) obj3).presentFragment(ProfileActivity.m3(((s8d) obj).id));
                return;
        }
    }
}
