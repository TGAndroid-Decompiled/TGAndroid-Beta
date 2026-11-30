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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class x1d extends ldc implements hq7 {
    public i88 e;
    public final us f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public x1d(us usVar) {
        this.f = usVar;
    }

    public static boolean c0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !c0(file2, bool)) {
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

    public static long d0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += d0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = xd6.M0(2131752830, null);
        acc accVar = new acc(9);
        accVar.d = 1;
        accVar.m = M0;
        accVar.L(S2);
        arrayList.add(accVar);
        arrayList.add(acc.C(xd6.M0(2131752829, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            acc i2 = acc.i(17, xd6.M0(2131742484, null));
            i2.L(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(acc.C(xd6.M0(2131742483, null)));
            arrayList.add(acc.u(xd6.M0(2131752838, null)));
            arrayList.size();
            i88 i88Var = this.e;
            String M02 = xd6.M0(2131752822, null);
            acc accVar2 = new acc(3);
            accVar2.d = 16;
            accVar2.H = i88Var;
            accVar2.m = M02;
            accVar2.r = true;
            arrayList.add(accVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().o5;
            if (tL_webBrowserSettings == null) {
                arrayList3 = new ArrayList<>();
            } else {
                arrayList3 = tL_webBrowserSettings.inapp_exceptions;
            }
            int size = arrayList3.size();
            while (i < size) {
                TL_account.WebDomainException webDomainException = arrayList3.get(i);
                i++;
                TL_account.WebDomainException webDomainException2 = webDomainException;
                String str2 = webDomainException2.domain;
                String str3 = webDomainException2.title;
                long j = webDomainException2.favicon;
                int i3 = v1d.b;
                acc K = acc.K(v1d.class);
                K.m = str2;
                K.o = str3;
                K.C = j;
                arrayList.add(K);
            }
            arrayList.add(acc.C(xd6.M0(2131752839, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                acc e = acc.e(5, xd6.M0(2131752821, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(acc.C(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = xd6.M0(2131752835, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = hl.j0(j2, false, false);
        }
        arrayList.add(acc.d(3, 2131231783, M03, str));
        arrayList.size();
        String M04 = xd6.M0(2131752837, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = hl.j0(j3, false, false);
        }
        arrayList.add(acc.d(2, 2131231782, M04, str4));
        arrayList.add(acc.C(xd6.M0(2131752833, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(acc.c(9, 2131231784, xd6.M0(2131752823, null)));
            arrayList.size();
            arrayList.add(acc.d(7, 2131231782, xd6.M0(2131752828, null), xd6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(acc.C(null));
        }
        arrayList.add(acc.u(xd6.M0(2131752819, null)));
        arrayList.size();
        i88 i88Var2 = this.e;
        String M05 = xd6.M0(2131752822, null);
        acc accVar3 = new acc(3);
        accVar3.d = 15;
        accVar3.H = i88Var2;
        accVar3.m = M05;
        accVar3.r = true;
        arrayList.add(accVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().o5;
        if (tL_webBrowserSettings2 == null) {
            arrayList2 = new ArrayList<>();
        } else {
            arrayList2 = tL_webBrowserSettings2.external_exceptions;
        }
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            TL_account.WebDomainException webDomainException3 = arrayList2.get(i4);
            i4++;
            TL_account.WebDomainException webDomainException4 = webDomainException3;
            String str5 = webDomainException4.domain;
            String str6 = webDomainException4.title;
            long j4 = webDomainException4.favicon;
            int i5 = v1d.b;
            acc K2 = acc.K(v1d.class);
            K2.m = str5;
            K2.o = str6;
            K2.C = j4;
            arrayList.add(K2);
        }
        arrayList.add(acc.C(xd6.M0(2131752820, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            acc e2 = acc.e(5, xd6.M0(2131752821, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(acc.C(null));
        }
        arrayList.size();
        arrayList.add(acc.d(6, 2131232362, xd6.M0(2131745519, null), sz9.a().a));
        arrayList.add(acc.C(xd6.M0(2131752815, null)));
        boolean z = g11.a;
    }

    @Override
    public final CharSequence Z() {
        return xd6.M0(2131752814, null);
    }

    @Override
    public final void a0(acc accVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = accVar.d;
        if (i4 == 12) {
            qia.I();
            ((tob) view).setChecked(qia.s0);
        } else if (i4 == 13) {
            qia.t0 = !qia.t0;
            SharedPreferences.Editor edit = ef7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", qia.t0);
            edit.apply();
            ((tob) view).setChecked(qia.t0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().U2();
            ef7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
            if (tL_webBrowserSettings != null) {
                messagesController.I5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((tob) view).setChecked(z2);
            this.a.g3.O(true);
        } else if (i4 == 1) {
            ef7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.o5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.I5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            tob tobVar = (tob) view;
            tobVar.setChecked(S2);
            if (S2) {
                i3 = xrb.f6;
            } else {
                i3 = xrb.e6;
            }
            tobVar.b(xrb.w0(null, i3, false), S2);
            this.a.g3.O(true);
        } else if (i4 == 10) {
            ef7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.o5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.I5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
        } else if (i4 == 11) {
            ef7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.o5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.I5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = xd6.M0(2131752837, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                if (this.h != 0) {
                    str = b00.k(new StringBuilder(" ("), hl.j0(this.h, false, false), ")");
                }
                idVar.U = xd6.a0(null, null, 2131752836, str);
                alertDialog$Builder.j(xd6.M0(2131752058, null), new fd(this) {
                    public final x1d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(id idVar2, int i5) {
                        byte b = r2;
                        x1d x1dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(x1dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        x1d.c0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        x1d.c0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ed4.g(e2, true);
                                }
                                u84 c = u84.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                x1dVar.e0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        x1d.c0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ed4.g(e3, true);
                                }
                                x1dVar.e0();
                                return;
                            case 2:
                                try {
                                    oyd.c.clear();
                                    oyd.d.clear();
                                    File file4 = new File(zc4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ed4.g(e4, true);
                                }
                                x1dVar.r = 0L;
                                x1dVar.a.g3.O(true);
                                return;
                            default:
                                ef7 messagesController5 = x1dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.e5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new ic((byte) 0), new oa7(messagesController5, (byte) 4));
                                x1dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = xd6.M0(2131752835, null);
                id idVar2 = alertDialog$Builder2.a;
                idVar2.S = M02;
                if (this.n != 0) {
                    str = b00.k(new StringBuilder(" ("), hl.j0(this.n, false, false), ")");
                }
                idVar2.U = xd6.a0(null, null, 2131752834, str);
                alertDialog$Builder2.j(xd6.M0(2131752058, null), new fd(this) {
                    public final x1d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(id idVar22, int i5) {
                        byte b = r2;
                        x1d x1dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(x1dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        x1d.c0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        x1d.c0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ed4.g(e2, true);
                                }
                                u84 c = u84.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                x1dVar.e0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        x1d.c0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ed4.g(e3, true);
                                }
                                x1dVar.e0();
                                return;
                            case 2:
                                try {
                                    oyd.c.clear();
                                    oyd.d.clear();
                                    File file4 = new File(zc4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ed4.g(e4, true);
                                }
                                x1dVar.r = 0L;
                                x1dVar.a.g3.O(true);
                                return;
                            default:
                                ef7 messagesController5 = x1dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.e5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new ic((byte) 0), new oa7(messagesController5, (byte) 4));
                                x1dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = oyd.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((o01) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = xd6.M0(2131752828, null);
                id idVar3 = alertDialog$Builder3.a;
                idVar3.S = M03;
                idVar3.U = xd6.a0(null, null, 2131752827, xd6.u(j / 1000, false));
                alertDialog$Builder3.j(xd6.M0(2131752058, null), new fd(this) {
                    public final x1d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(id idVar22, int i52) {
                        byte b = r2;
                        x1d x1dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(x1dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        x1d.c0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        x1d.c0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ed4.g(e2, true);
                                }
                                u84 c = u84.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                x1dVar.e0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        x1d.c0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ed4.g(e3, true);
                                }
                                x1dVar.e0();
                                return;
                            case 2:
                                try {
                                    oyd.c.clear();
                                    oyd.d.clear();
                                    File file4 = new File(zc4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ed4.g(e4, true);
                                }
                                x1dVar.r = 0L;
                                x1dVar.a.g3.O(true);
                                return;
                            default:
                                ef7 messagesController5 = x1dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.e5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new ic((byte) 0), new oa7(messagesController5, (byte) 4));
                                x1dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                ri5[] ri5VarArr = {null};
                e ri5Var = new ri5(null, new wu9(this, ri5VarArr, (byte) 26));
                ri5VarArr[0] = ri5Var;
                presentFragment(ri5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = xd6.M0(2131742487, null);
                id idVar4 = alertDialog$Builder4.a;
                idVar4.S = M04;
                idVar4.U = xd6.M0(2131742488, null);
                alertDialog$Builder4.j(xd6.M0(2131751555, null), new fd(this) {
                    public final x1d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(id idVar22, int i52) {
                        byte b = r2;
                        x1d x1dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(x1dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        x1d.c0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        x1d.c0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ed4.g(e2, true);
                                }
                                u84 c = u84.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                x1dVar.e0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        x1d.c0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ed4.g(e3, true);
                                }
                                x1dVar.e0();
                                return;
                            case 2:
                                try {
                                    oyd.c.clear();
                                    oyd.d.clear();
                                    File file4 = new File(zc4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ed4.g(e4, true);
                                }
                                x1dVar.r = 0L;
                                x1dVar.a.g3.O(true);
                                return;
                            default:
                                ef7 messagesController5 = x1dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.e5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new ic((byte) 0), new oa7(messagesController5, (byte) 4));
                                x1dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (accVar.H(v1d.class)) {
                w1d w1dVar = (w1d) view;
                String str2 = w1dVar.e;
                jw5 I = jw5.I((ViewGroup) this.fragmentView, null, w1dVar);
                I.s = (short) 40;
                I.b(2131231792, xd6.M0(2131746040, null), new uyc(this, str2, (byte) 7), false);
                I.c0();
            } else {
                int i6 = accVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = sz9.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((sz9) b.get(i7)).a;
                            x59 x59Var = new x59(getParentActivity(), null);
                            x59Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
                            x59Var.a(xrb.w0(null, xrb.g7, false), xrb.w0(null, xrb.E5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == qia.m0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            x59Var.b(charSequence, z);
                            int i8 = xrb.i6;
                            hf0 f0 = xrb.f0(xrb.w0(null, i8, false), 2, -1);
                            rsb M = vsb.M(i8);
                            x59Var.setBackground(f0);
                            vsb.j(x59Var, f0, null, M, null);
                            linearLayout.addView(x59Var);
                            x59Var.setOnClickListener(new ae(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = xd6.M0(2131745519, null);
                        id idVar5 = alertDialog$Builder5.a;
                        idVar5.S = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(xd6.M0(2131752562, null), null);
                        atomicReference.set(idVar5);
                        showDialog(idVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean S22 = getMessagesController().S2();
                    if (getMessagesController().R2(S22)) {
                        jj.r0(this, xd6.M0(2131742485, null), xd6.M0(2131742486, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    trb resourceProvider = getResourceProvider();
                    sa saVar = new sa((byte) 11, this, S22);
                    Pattern pattern = jj.a;
                    Activity X = hl.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    id[] idVarArr = new id[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (S22) {
                        i = 2131752841;
                    } else {
                        i = 2131752840;
                    }
                    String M06 = xd6.M0(i, null);
                    id idVar6 = alertDialog$Builder6.a;
                    idVar6.S = M06;
                    if (S22) {
                        i2 = 2131752843;
                    } else {
                        i2 = 2131752842;
                    }
                    idVar6.U = xd6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = xrb.j5;
                    vsb.X(editTextBoldCursor, i9, resourceProvider);
                    vsb.D(editTextBoldCursor, xrb.Oi, resourceProvider);
                    editTextBoldCursor.setHint(xd6.M0(2131752844, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(hl.M(16.0f), hl.M(13.0f), hl.M(16.0f), hl.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.A(xrb.q6, resourceProvider);
                    ShapeDrawable b0 = xrb.b0(hl.M(22.0f), xrb.p1(0.06f, xrb.v0(i9, resourceProvider)));
                    rsb K = vsb.K(0.06f, i9);
                    editTextBoldCursor.setBackground(b0);
                    vsb.j(editTextBoldCursor, b0, K, null, resourceProvider);
                    xb7 xb7Var = new xb7(editTextBoldCursor, saVar, idVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new j(xb7Var, (byte) 2));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, rwe.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    idVar6.a = Math.min(hl.M(320.0f), (hl.q.x * 85) / 100);
                    alertDialog$Builder6.j(xd6.M0(2131751311, null), new m0(xb7Var, (byte) 17));
                    alertDialog$Builder6.g(xd6.M0(2131752562, null), new bg((byte) 17));
                    idVarArr[0] = idVar6;
                    idVar6.k0 = false;
                    idVar6.setOnDismissListener(new o1(editTextBoldCursor, (byte) 4));
                    idVarArr[0].setOnShowListener(new df(editTextBoldCursor, (byte) 1));
                    idVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232578).mutate();
        Drawable e = b00.e(context, 2131232579);
        int themedColor = getThemedColor(xrb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(xrb.k7), mode));
        i88 i88Var = new i88(mutate, e, (byte) 4);
        i88Var.y = hl.M(2.0f);
        this.e = i88Var;
        this.fragmentView = super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == lq7.U5 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    public final void e0() {
        jdc jdcVar;
        ArrayList a = oyd.a(new hl9(this, (byte) 29));
        if (a != null) {
            this.r = a.size();
            wa waVar = this.a;
            if (waVar != null && (jdcVar = waVar.g3) != null && waVar.H) {
                jdcVar.O(true);
            }
        }
        Utilities.e.c(new zoc(this, (byte) 23));
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        e0();
        getNotificationCenter().b(this, lq7.U5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.U5);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            i88 i88Var = this.e;
            if (i88Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(xrb.N6);
                int themedColor2 = getThemedColor(xrb.k7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = i88Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = i88Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    }
                    wa waVar = this.a;
                    if (waVar != null) {
                        waVar.k1();
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
