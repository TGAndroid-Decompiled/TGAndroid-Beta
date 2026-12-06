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
public final class w5d extends jhc implements ut7 {
    public sb8 e;
    public final nt f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public w5d(nt ntVar) {
        this.f = ntVar;
    }

    public static boolean d0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !d0(file2, bool)) {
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

    public static long e0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += e0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = fg6.M0(2131752831, null);
        yfc yfcVar = new yfc(9);
        yfcVar.d = 1;
        yfcVar.m = M0;
        yfcVar.M(S2);
        arrayList.add(yfcVar);
        arrayList.add(yfc.D(fg6.M0(2131752830, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            yfc i2 = yfc.i(17, fg6.M0(2131742434, null));
            i2.M(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(yfc.D(fg6.M0(2131742433, null)));
            arrayList.add(yfc.v(fg6.M0(2131752839, null)));
            arrayList.size();
            sb8 sb8Var = this.e;
            String M02 = fg6.M0(2131752823, null);
            yfc yfcVar2 = new yfc(3);
            yfcVar2.d = 16;
            yfcVar2.H = sb8Var;
            yfcVar2.m = M02;
            yfcVar2.r = true;
            arrayList.add(yfcVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().s5;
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
                int i3 = u5d.b;
                yfc L = yfc.L(u5d.class);
                L.m = str2;
                L.o = str3;
                L.C = j;
                arrayList.add(L);
            }
            arrayList.add(yfc.D(fg6.M0(2131752840, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                yfc e = yfc.e(5, fg6.M0(2131752822, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(yfc.D(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = fg6.M0(2131752836, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = ul.j0(j2, false, false);
        }
        arrayList.add(yfc.d(3, 2131231783, M03, str));
        arrayList.size();
        String M04 = fg6.M0(2131752838, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = ul.j0(j3, false, false);
        }
        arrayList.add(yfc.d(2, 2131231782, M04, str4));
        arrayList.add(yfc.D(fg6.M0(2131752834, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(yfc.c(9, 2131231784, fg6.M0(2131752824, null)));
            arrayList.size();
            arrayList.add(yfc.d(7, 2131231782, fg6.M0(2131752829, null), fg6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(yfc.D(null));
        }
        arrayList.add(yfc.v(fg6.M0(2131752820, null)));
        arrayList.size();
        sb8 sb8Var2 = this.e;
        String M05 = fg6.M0(2131752823, null);
        yfc yfcVar3 = new yfc(3);
        yfcVar3.d = 15;
        yfcVar3.H = sb8Var2;
        yfcVar3.m = M05;
        yfcVar3.r = true;
        arrayList.add(yfcVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().s5;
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
            int i5 = u5d.b;
            yfc L2 = yfc.L(u5d.class);
            L2.m = str5;
            L2.o = str6;
            L2.C = j4;
            arrayList.add(L2);
        }
        arrayList.add(yfc.D(fg6.M0(2131752821, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            yfc e2 = yfc.e(5, fg6.M0(2131752822, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(yfc.D(null));
        }
        arrayList.size();
        arrayList.add(yfc.d(6, 2131232362, fg6.M0(2131745472, null), d3a.a().a));
        arrayList.add(yfc.D(fg6.M0(2131752816, null)));
        boolean z = j21.a;
    }

    @Override
    public final CharSequence a0() {
        return fg6.M0(2131752815, null);
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = yfcVar.d;
        if (i4 == 12) {
            fma.I();
            ((osb) view).setChecked(fma.r0);
        } else if (i4 == 13) {
            fma.s0 = !fma.s0;
            SharedPreferences.Editor edit = qh7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", fma.s0);
            edit.apply();
            ((osb) view).setChecked(fma.s0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().U2();
            qh7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
            if (tL_webBrowserSettings != null) {
                messagesController.K5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((osb) view).setChecked(z2);
            this.a.h3.O(true);
        } else if (i4 == 1) {
            qh7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.s5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.K5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            osb osbVar = (osb) view;
            osbVar.setChecked(S2);
            if (S2) {
                i3 = svb.f6;
            } else {
                i3 = svb.e6;
            }
            osbVar.b(svb.x0(null, i3, false), S2);
            this.a.h3.O(true);
        } else if (i4 == 10) {
            qh7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.s5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.K5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.h3.O(true);
        } else if (i4 == 11) {
            qh7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.s5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.K5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.h3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = fg6.M0(2131752838, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                if (this.h != 0) {
                    str = f10.k(new StringBuilder(" ("), ul.j0(this.h, false, false), ")");
                }
                wdVar.U = fg6.a0(null, null, 2131752837, str);
                alertDialog$Builder.j(fg6.M0(2131752059, null), new td(this) {
                    public final w5d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(wd wdVar2, int i5) {
                        byte b = r2;
                        w5d w5dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(w5dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        w5d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        w5d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    if4.g(e2, true);
                                }
                                na4 c = na4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                w5dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        w5d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    if4.g(e3, true);
                                }
                                w5dVar.f0();
                                return;
                            case 2:
                                try {
                                    s2e.c.clear();
                                    s2e.d.clear();
                                    File file4 = new File(df4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    if4.g(e4, true);
                                }
                                w5dVar.r = 0L;
                                w5dVar.a.h3.O(true);
                                return;
                            default:
                                qh7 messagesController5 = w5dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new yc7(messagesController5, (byte) 4));
                                w5dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = fg6.M0(2131752836, null);
                wd wdVar2 = alertDialog$Builder2.a;
                wdVar2.S = M02;
                if (this.n != 0) {
                    str = f10.k(new StringBuilder(" ("), ul.j0(this.n, false, false), ")");
                }
                wdVar2.U = fg6.a0(null, null, 2131752835, str);
                alertDialog$Builder2.j(fg6.M0(2131752059, null), new td(this) {
                    public final w5d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(wd wdVar22, int i5) {
                        byte b = r2;
                        w5d w5dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(w5dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        w5d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        w5d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    if4.g(e2, true);
                                }
                                na4 c = na4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                w5dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        w5d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    if4.g(e3, true);
                                }
                                w5dVar.f0();
                                return;
                            case 2:
                                try {
                                    s2e.c.clear();
                                    s2e.d.clear();
                                    File file4 = new File(df4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    if4.g(e4, true);
                                }
                                w5dVar.r = 0L;
                                w5dVar.a.h3.O(true);
                                return;
                            default:
                                qh7 messagesController5 = w5dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new yc7(messagesController5, (byte) 4));
                                w5dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = s2e.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((r11) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = fg6.M0(2131752829, null);
                wd wdVar3 = alertDialog$Builder3.a;
                wdVar3.S = M03;
                wdVar3.U = fg6.a0(null, null, 2131752828, fg6.u(j / 1000, false));
                alertDialog$Builder3.j(fg6.M0(2131752059, null), new td(this) {
                    public final w5d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(wd wdVar22, int i52) {
                        byte b = r2;
                        w5d w5dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(w5dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        w5d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        w5d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    if4.g(e2, true);
                                }
                                na4 c = na4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                w5dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        w5d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    if4.g(e3, true);
                                }
                                w5dVar.f0();
                                return;
                            case 2:
                                try {
                                    s2e.c.clear();
                                    s2e.d.clear();
                                    File file4 = new File(df4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    if4.g(e4, true);
                                }
                                w5dVar.r = 0L;
                                w5dVar.a.h3.O(true);
                                return;
                            default:
                                qh7 messagesController5 = w5dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new yc7(messagesController5, (byte) 4));
                                w5dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                xk5[] xk5VarArr = {null};
                e xk5Var = new xk5(null, new iy9(this, xk5VarArr, (byte) 26));
                xk5VarArr[0] = xk5Var;
                presentFragment(xk5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = fg6.M0(2131742437, null);
                wd wdVar4 = alertDialog$Builder4.a;
                wdVar4.S = M04;
                wdVar4.U = fg6.M0(2131742438, null);
                alertDialog$Builder4.j(fg6.M0(2131751556, null), new td(this) {
                    public final w5d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(wd wdVar22, int i52) {
                        byte b = r2;
                        w5d w5dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(w5dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        w5d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        w5d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    if4.g(e2, true);
                                }
                                na4 c = na4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                w5dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        w5d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    if4.g(e3, true);
                                }
                                w5dVar.f0();
                                return;
                            case 2:
                                try {
                                    s2e.c.clear();
                                    s2e.d.clear();
                                    File file4 = new File(df4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    if4.g(e4, true);
                                }
                                w5dVar.r = 0L;
                                w5dVar.a.h3.O(true);
                                return;
                            default:
                                qh7 messagesController5 = w5dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new yc7(messagesController5, (byte) 4));
                                w5dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (yfcVar.I(u5d.class)) {
                v5d v5dVar = (v5d) view;
                String str2 = v5dVar.e;
                sy5 I = sy5.I((ViewGroup) this.fragmentView, null, v5dVar);
                I.s = (short) 40;
                I.b(2131231792, fg6.M0(2131745996, null), new pxc(this, str2, (byte) 19), false);
                I.c0();
            } else {
                int i6 = yfcVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = d3a.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((d3a) b.get(i7)).a;
                            l99 l99Var = new l99(getParentActivity(), null);
                            l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                            l99Var.a(svb.x0(null, svb.g7, false), svb.x0(null, svb.E5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == fma.l0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            l99Var.b(charSequence, z);
                            int i8 = svb.i6;
                            kg0 f0 = svb.f0(svb.x0(null, i8, false), 2, -1);
                            mwb M = qwb.M(i8);
                            l99Var.setBackground(f0);
                            qwb.j(l99Var, f0, null, M, null);
                            linearLayout.addView(l99Var);
                            l99Var.setOnClickListener(new oe(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = fg6.M0(2131745472, null);
                        wd wdVar5 = alertDialog$Builder5.a;
                        wdVar5.S = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(fg6.M0(2131752563, null), null);
                        atomicReference.set(wdVar5);
                        showDialog(wdVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean S22 = getMessagesController().S2();
                    if (getMessagesController().R2(S22)) {
                        xj.r0(this, fg6.M0(2131742435, null), fg6.M0(2131742436, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    nvb resourceProvider = getResourceProvider();
                    ua uaVar = new ua((byte) 11, this, S22);
                    Pattern pattern = xj.a;
                    Activity X = ul.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    wd[] wdVarArr = new wd[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (S22) {
                        i = 2131752842;
                    } else {
                        i = 2131752841;
                    }
                    String M06 = fg6.M0(i, null);
                    wd wdVar6 = alertDialog$Builder6.a;
                    wdVar6.S = M06;
                    if (S22) {
                        i2 = 2131752844;
                    } else {
                        i2 = 2131752843;
                    }
                    wdVar6.U = fg6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = svb.j5;
                    qwb.X(editTextBoldCursor, i9, resourceProvider);
                    qwb.D(editTextBoldCursor, svb.Mi, resourceProvider);
                    editTextBoldCursor.setHint(fg6.M0(2131752845, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(ul.M(16.0f), ul.M(13.0f), ul.M(16.0f), ul.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.B(svb.q6, resourceProvider);
                    ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.r1(0.06f, svb.w0(i9, resourceProvider)));
                    mwb K = qwb.K(0.06f, i9);
                    editTextBoldCursor.setBackground(b0);
                    qwb.j(editTextBoldCursor, b0, K, null, resourceProvider);
                    ie7 ie7Var = new ie7(editTextBoldCursor, uaVar, wdVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new t6(ie7Var, (byte) 1));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, n0f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    wdVar6.a = Math.min(ul.M(320.0f), (ul.q.x * 85) / 100);
                    alertDialog$Builder6.j(fg6.M0(2131751312, null), new m0(ie7Var, (byte) 16));
                    alertDialog$Builder6.g(fg6.M0(2131752563, null), new pg((byte) 17));
                    wdVarArr[0] = wdVar6;
                    wdVar6.k0 = false;
                    wdVar6.setOnDismissListener(new o1(editTextBoldCursor, (byte) 4));
                    wdVarArr[0].setOnShowListener(new sf(editTextBoldCursor, (byte) 1));
                    wdVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232583).mutate();
        Drawable e = f10.e(context, 2131232584);
        int themedColor = getThemedColor(svb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(svb.k7), mode));
        sb8 sb8Var = new sb8(mutate, e, (byte) 4);
        sb8Var.y = ul.M(2.0f);
        this.e = sb8Var;
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        if (i == yt7.W5 && (yaVar = this.a) != null) {
            yaVar.h3.O(true);
        }
    }

    public final void f0() {
        hhc hhcVar;
        ArrayList a = s2e.a(new ax9(this, (byte) 28));
        if (a != null) {
            this.r = a.size();
            ya yaVar = this.a;
            if (yaVar != null && (hhcVar = yaVar.h3) != null && yaVar.H) {
                hhcVar.O(true);
            }
        }
        Utilities.e.b(new p5d(this, (byte) 1));
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, yt7.W5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.W5);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            sb8 sb8Var = this.e;
            if (sb8Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(svb.N6);
                int themedColor2 = getThemedColor(svb.k7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = sb8Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = sb8Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    }
                    ya yaVar = this.a;
                    if (yaVar != null) {
                        yaVar.m1();
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
