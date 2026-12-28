package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class yuf extends q4f implements uv7 {
    public rd8 e;
    public final gu f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public yuf(gu guVar) {
        this.f = guVar;
    }

    public static boolean l0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !l0(file2, bool)) {
                        z = false;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                file.delete();
            }
        } else if (bool != null && bool.booleanValue() != file.getName().startsWith("Cookies")) {
            return false;
        } else {
            file.delete();
        }
        return true;
    }

    public static long m0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += m0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232590).mutate();
        Drawable e = h50.e(context, 2131232591);
        int themedColor = getThemedColor(aje.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(aje.e7), mode));
        rd8 rd8Var = new rd8(mutate, e, (byte) 4);
        rd8Var.y = nm.M(2.0f);
        this.e = rd8Var;
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa xaVar;
        if (i == yv7.a6 && (xaVar = this.a) != null) {
            xaVar.j3.O(true);
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        String str;
        ArrayList<i2d> arrayList2;
        ArrayList<i2d> arrayList3;
        boolean W2 = getMessagesController().W2();
        arrayList.size();
        String M0 = ki6.M0(2131752800, null);
        d3f d3fVar = new d3f(9);
        d3fVar.d = 1;
        d3fVar.m = M0;
        d3fVar.N(W2);
        arrayList.add(d3fVar);
        arrayList.add(d3f.E(ki6.M0(2131752799, null)));
        int i = 0;
        if (!W2) {
            getMessagesController().Y2();
            d3f i2 = d3f.i(17, ki6.M0(2131742280, null));
            i2.N(getMessagesController().Y2());
            arrayList.add(i2);
            arrayList.add(d3f.E(ki6.M0(2131742279, null)));
            arrayList.add(d3f.v(ki6.M0(2131752808, null)));
            arrayList.size();
            rd8 rd8Var = this.e;
            String M02 = ki6.M0(2131752792, null);
            d3f d3fVar2 = new d3f(3);
            d3fVar2.d = 16;
            d3fVar2.H = rd8Var;
            d3fVar2.m = M02;
            d3fVar2.r = true;
            arrayList.add(d3fVar2);
            v4d v4dVar = getMessagesController().w5;
            if (v4dVar == null) {
                arrayList3 = new ArrayList<>();
            } else {
                arrayList3 = v4dVar.inapp_exceptions;
            }
            int size = arrayList3.size();
            while (i < size) {
                i2d i2dVar = arrayList3.get(i);
                i++;
                i2d i2dVar2 = i2dVar;
                String str2 = i2dVar2.domain;
                String str3 = i2dVar2.title;
                long j = i2dVar2.favicon;
                int i3 = wuf.b;
                d3f M = d3f.M(wuf.class);
                M.m = str2;
                M.o = str3;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(d3f.E(ki6.M0(2131752809, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                d3f e = d3f.e(5, ki6.M0(2131752791, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(d3f.E(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = ki6.M0(2131752805, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = nm.j0(j2, false, false);
        }
        arrayList.add(d3f.d(3, 2131231789, M03, str));
        arrayList.size();
        String M04 = ki6.M0(2131752807, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = nm.j0(j3, false, false);
        }
        arrayList.add(d3f.d(2, 2131231788, M04, str4));
        arrayList.add(d3f.E(ki6.M0(2131752803, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(d3f.c(9, 2131231790, ki6.M0(2131752793, null)));
            arrayList.size();
            arrayList.add(d3f.d(7, 2131231788, ki6.M0(2131752798, null), ki6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(d3f.E(null));
        }
        arrayList.add(d3f.v(ki6.M0(2131752789, null)));
        arrayList.size();
        rd8 rd8Var2 = this.e;
        String M05 = ki6.M0(2131752792, null);
        d3f d3fVar3 = new d3f(3);
        d3fVar3.d = 15;
        d3fVar3.H = rd8Var2;
        d3fVar3.m = M05;
        d3fVar3.r = true;
        arrayList.add(d3fVar3);
        v4d v4dVar2 = getMessagesController().w5;
        if (v4dVar2 == null) {
            arrayList2 = new ArrayList<>();
        } else {
            arrayList2 = v4dVar2.external_exceptions;
        }
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            i2d i2dVar3 = arrayList2.get(i4);
            i4++;
            i2d i2dVar4 = i2dVar3;
            String str5 = i2dVar4.domain;
            String str6 = i2dVar4.title;
            long j4 = i2dVar4.favicon;
            int i5 = wuf.b;
            d3f M2 = d3f.M(wuf.class);
            M2.m = str5;
            M2.o = str6;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(d3f.E(ki6.M0(2131752790, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            d3f e2 = d3f.e(5, ki6.M0(2131752791, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(d3f.E(null));
        }
        arrayList.size();
        arrayList.add(d3f.d(6, 2131232369, ki6.M0(2131745361, null), f4a.a().a));
        arrayList.add(d3f.E(ki6.M0(2131752785, null)));
        boolean z = y21.a;
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131752784, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = d3fVar.d;
        if (i4 == 12) {
            fna.K();
            ((xfe) view).setChecked(fna.q0);
        } else if (i4 == 13) {
            fna.r0 = !fna.r0;
            SharedPreferences.Editor edit = gj7.g1().edit();
            edit.putBoolean("onlyLocalInstantView", fna.r0);
            edit.apply();
            ((xfe) view).setChecked(fna.r0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().Y2();
            gj7 messagesController = getMessagesController();
            v4d v4dVar = messagesController.w5;
            if (v4dVar != null) {
                messagesController.Q5(v4dVar.open_external_browser, z2);
            }
            ((xfe) view).setChecked(z2);
            this.a.j3.O(true);
        } else if (i4 == 1) {
            gj7 messagesController2 = getMessagesController();
            v4d v4dVar2 = messagesController2.w5;
            if (v4dVar2 != null) {
                messagesController2.Q5(!v4dVar2.open_external_browser, v4dVar2.display_close_button);
            }
            boolean W2 = getMessagesController().W2();
            xfe xfeVar = (xfe) view;
            xfeVar.setChecked(W2);
            if (W2) {
                i3 = aje.Z5;
            } else {
                i3 = aje.Y5;
            }
            xfeVar.b(aje.v0(null, i3, false), W2);
            this.a.j3.O(true);
        } else if (i4 == 10) {
            gj7 messagesController3 = getMessagesController();
            v4d v4dVar3 = messagesController3.w5;
            if (v4dVar3 != null) {
                messagesController3.Q5(v4dVar3.open_external_browser, true);
            }
            this.a.j3.O(true);
        } else if (i4 == 11) {
            gj7 messagesController4 = getMessagesController();
            v4d v4dVar4 = messagesController4.w5;
            if (v4dVar4 != null) {
                messagesController4.Q5(v4dVar4.open_external_browser, false);
            }
            this.a.j3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = ki6.M0(2131752807, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                if (this.h != 0) {
                    str = h50.k(new StringBuilder(" ("), nm.j0(this.h, false, false), ")");
                }
                zeVar.X = ki6.a0(null, null, 2131752806, str);
                alertDialog$Builder.j(ki6.M0(2131752024, null), new re(this) {
                    public final yuf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar2, int i5) {
                        byte b = r2;
                        yuf yufVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(yufVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        yuf.l0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        yuf.l0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    tg4.g(e2, true);
                                }
                                bc4 c = bc4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                yufVar.n0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        yuf.l0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    tg4.g(e3, true);
                                }
                                yufVar.n0();
                                return;
                            case 2:
                                try {
                                    vsg.c.clear();
                                    vsg.d.clear();
                                    File file4 = new File(og4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    tg4.g(e4, true);
                                }
                                yufVar.r = 0L;
                                yufVar.a.j3.O(true);
                                return;
                            default:
                                gj7 messagesController5 = yufVar.getMessagesController();
                                v4d v4dVar5 = messagesController5.w5;
                                if (v4dVar5 != null) {
                                    v4dVar5.open_external_browser = true;
                                    v4dVar5.display_close_button = true;
                                    v4dVar5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.l5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new hkd((byte) 0), new lc((byte) 0), new le7(messagesController5, (byte) 4));
                                yufVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = ki6.M0(2131752805, null);
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                if (this.n != 0) {
                    str = h50.k(new StringBuilder(" ("), nm.j0(this.n, false, false), ")");
                }
                zeVar2.X = ki6.a0(null, null, 2131752804, str);
                alertDialog$Builder2.j(ki6.M0(2131752024, null), new re(this) {
                    public final yuf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar22, int i5) {
                        byte b = r2;
                        yuf yufVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(yufVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        yuf.l0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        yuf.l0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    tg4.g(e2, true);
                                }
                                bc4 c = bc4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                yufVar.n0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        yuf.l0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    tg4.g(e3, true);
                                }
                                yufVar.n0();
                                return;
                            case 2:
                                try {
                                    vsg.c.clear();
                                    vsg.d.clear();
                                    File file4 = new File(og4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    tg4.g(e4, true);
                                }
                                yufVar.r = 0L;
                                yufVar.a.j3.O(true);
                                return;
                            default:
                                gj7 messagesController5 = yufVar.getMessagesController();
                                v4d v4dVar5 = messagesController5.w5;
                                if (v4dVar5 != null) {
                                    v4dVar5.open_external_browser = true;
                                    v4dVar5.display_close_button = true;
                                    v4dVar5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.l5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new hkd((byte) 0), new lc((byte) 0), new le7(messagesController5, (byte) 4));
                                yufVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = vsg.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((f21) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = ki6.M0(2131752798, null);
                ze zeVar3 = alertDialog$Builder3.a;
                zeVar3.V = M03;
                zeVar3.X = ki6.a0(null, null, 2131752797, ki6.u(j / 1000, false));
                alertDialog$Builder3.j(ki6.M0(2131752024, null), new re(this) {
                    public final yuf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar22, int i52) {
                        byte b = r2;
                        yuf yufVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(yufVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        yuf.l0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        yuf.l0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    tg4.g(e2, true);
                                }
                                bc4 c = bc4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                yufVar.n0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        yuf.l0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    tg4.g(e3, true);
                                }
                                yufVar.n0();
                                return;
                            case 2:
                                try {
                                    vsg.c.clear();
                                    vsg.d.clear();
                                    File file4 = new File(og4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    tg4.g(e4, true);
                                }
                                yufVar.r = 0L;
                                yufVar.a.j3.O(true);
                                return;
                            default:
                                gj7 messagesController5 = yufVar.getMessagesController();
                                v4d v4dVar5 = messagesController5.w5;
                                if (v4dVar5 != null) {
                                    v4dVar5.open_external_browser = true;
                                    v4dVar5.display_close_button = true;
                                    v4dVar5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.l5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new hkd((byte) 0), new lc((byte) 0), new le7(messagesController5, (byte) 4));
                                yufVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                bn5[] bn5VarArr = {null};
                e bn5Var = new bn5(null, new kqf(this, bn5VarArr, (byte) 4));
                bn5VarArr[0] = bn5Var;
                presentFragment(bn5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = ki6.M0(2131742283, null);
                ze zeVar4 = alertDialog$Builder4.a;
                zeVar4.V = M04;
                zeVar4.X = ki6.M0(2131742284, null);
                alertDialog$Builder4.j(ki6.M0(2131751521, null), new re(this) {
                    public final yuf b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar22, int i52) {
                        byte b = r2;
                        yuf yufVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(yufVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        yuf.l0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        yuf.l0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    tg4.g(e2, true);
                                }
                                bc4 c = bc4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                yufVar.n0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        yuf.l0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    tg4.g(e3, true);
                                }
                                yufVar.n0();
                                return;
                            case 2:
                                try {
                                    vsg.c.clear();
                                    vsg.d.clear();
                                    File file4 = new File(og4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    tg4.g(e4, true);
                                }
                                yufVar.r = 0L;
                                yufVar.a.j3.O(true);
                                return;
                            default:
                                gj7 messagesController5 = yufVar.getMessagesController();
                                v4d v4dVar5 = messagesController5.w5;
                                if (v4dVar5 != null) {
                                    v4dVar5.open_external_browser = true;
                                    v4dVar5.display_close_button = true;
                                    v4dVar5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.l5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new hkd((byte) 0), new lc((byte) 0), new le7(messagesController5, (byte) 4));
                                yufVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (d3fVar.J(wuf.class)) {
                xuf xufVar = (xuf) view;
                String str2 = xufVar.e;
                g16 I = g16.I((ViewGroup) this.fragmentView, null, xufVar);
                I.s = (short) 40;
                I.b(2131231798, ki6.M0(2131745885, null), new qkf(this, str2, (byte) 29), false);
                I.c0();
            } else {
                int i6 = d3fVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = f4a.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((f4a) b.get(i7)).a;
                            xa9 xa9Var = new xa9(getParentActivity(), null);
                            xa9Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                            xa9Var.a(aje.v0(null, aje.a7, false), aje.v0(null, aje.y5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == fna.k0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            xa9Var.b(charSequence, z);
                            int i8 = aje.c6;
                            wu9 d0 = aje.d0(aje.v0(null, i8, false), 2, -1);
                            yje M = cke.M(i8);
                            xa9Var.setBackground(d0);
                            cke.j(xa9Var, d0, null, M, null);
                            linearLayout.addView(xa9Var);
                            xa9Var.setOnClickListener(new yf(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = ki6.M0(2131745361, null);
                        ze zeVar5 = alertDialog$Builder5.a;
                        zeVar5.V = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(ki6.M0(2131752532, null), null);
                        atomicReference.set(zeVar5);
                        showDialog(zeVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean W22 = getMessagesController().W2();
                    if (getMessagesController().V2(W22)) {
                        qk.r0(this, ki6.M0(2131742281, null), ki6.M0(2131742282, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    wie resourceProvider = getResourceProvider();
                    ta taVar = new ta(this, W22, (byte) 12);
                    Pattern pattern = qk.a;
                    Activity X = nm.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    ze[] zeVarArr = new ze[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (W22) {
                        i = 2131752811;
                    } else {
                        i = 2131752810;
                    }
                    String M06 = ki6.M0(i, null);
                    ze zeVar6 = alertDialog$Builder6.a;
                    zeVar6.V = M06;
                    if (W22) {
                        i2 = 2131752813;
                    } else {
                        i2 = 2131752812;
                    }
                    zeVar6.X = ki6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = aje.d5;
                    cke.X(editTextBoldCursor, i9, resourceProvider);
                    cke.D(editTextBoldCursor, aje.Gi, resourceProvider);
                    editTextBoldCursor.setHint(ki6.M0(2131752814, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(nm.M(16.0f), nm.M(13.0f), nm.M(16.0f), nm.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.B(aje.k6, resourceProvider);
                    ShapeDrawable Z = aje.Z(nm.M(22.0f), aje.q1(0.06f, aje.u0(i9, resourceProvider)));
                    yje K = cke.K(0.06f, i9);
                    editTextBoldCursor.setBackground(Z);
                    cke.j(editTextBoldCursor, Z, K, null, resourceProvider);
                    cf7 cf7Var = new cf7(editTextBoldCursor, taVar, zeVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new s6(cf7Var, (byte) 2));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, nqh.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    zeVar6.a = Math.min(nm.M(320.0f), (nm.q.x * 85) / 100);
                    alertDialog$Builder6.j(ki6.M0(2131751277, null), new l0(cf7Var, (byte) 19));
                    alertDialog$Builder6.g(ki6.M0(2131752532, null), new sh((byte) 18));
                    zeVarArr[0] = zeVar6;
                    zeVar6.n0 = false;
                    zeVar6.setOnDismissListener(new n1(editTextBoldCursor, (byte) 4));
                    zeVarArr[0].setOnShowListener(new vg(editTextBoldCursor, (byte) 1));
                    zeVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final void n0() {
        o4f o4fVar;
        ArrayList a = vsg.a(new tkf(this, (byte) 3));
        if (a != null) {
            this.r = a.size();
            xa xaVar = this.a;
            if (xaVar != null && (o4fVar = xaVar.j3) != null && xaVar.K) {
                o4fVar.O(true);
            }
        }
        Utilities.e.b(new ehf(this, (byte) 28));
    }

    @Override
    public final boolean onFragmentCreate() {
        n0();
        getNotificationCenter().b(this, yv7.a6);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.a6);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            rd8 rd8Var = this.e;
            if (rd8Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(aje.H6);
                int themedColor2 = getThemedColor(aje.e7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = rd8Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = rd8Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    }
                    xa xaVar = this.a;
                    if (xaVar != null) {
                        xaVar.n1();
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
