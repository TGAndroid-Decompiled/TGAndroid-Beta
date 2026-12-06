package defpackage;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
public final class wl4 implements xl4 {
    public static final Object l = new Object();
    public final ol4 a;
    public final ul4 b;
    public final xp4 c;
    public final qkc d;
    public final u66 e;
    public final Object f;
    public final ExecutorService g;
    public final sfa h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public wl4(ol4 ol4Var, v39 v39Var, ExecutorService executorService, sfa sfaVar) {
        ol4Var.a();
        ul4 ul4Var = new ul4(ol4Var.a, v39Var);
        xp4 xp4Var = new xp4(ol4Var);
        fje fjeVar = fje.E;
        fje fjeVar2 = fjeVar;
        if (fjeVar == null) {
            ?? obj = new Object();
            fje.E = obj;
            fjeVar2 = obj;
        }
        qkc qkcVar = qkc.c;
        if (qkcVar == null) {
            qkcVar = new qkc(fjeVar2);
            qkc.c = qkcVar;
        }
        u66 u66Var = new u66(new ns2(ol4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = ol4Var;
        this.b = ul4Var;
        this.c = xp4Var;
        this.d = qkcVar;
        this.e = u66Var;
        this.g = executorService;
        this.h = sfaVar;
    }

    public final void a(b8b b8bVar) {
        synchronized (this.f) {
            this.k.add(b8bVar);
        }
    }

    public final synchronized void b(lb0 lb0Var, lb0 lb0Var2) {
        boolean z;
        boolean z2 = false;
        if (lb0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = lb0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(lb0Var.a, str)) {
                z2 = true;
            } else {
                if (lb0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((am4) it.next()).a;
                if (firebaseMessaging.d() != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "FID Change detected! Triggering re-sync");
                    }
                    firebaseMessaging.h();
                }
            }
        }
    }

    public final void c() {
        lb0 A;
        synchronized (l) {
            ol4 ol4Var = this.a;
            ol4Var.a();
            e27 d = e27.d(ol4Var.a);
            A = this.c.A();
            int i = A.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(A);
                xp4 xp4Var = this.c;
                kb0 a = A.a();
                a.a = i2;
                a.b = 3;
                A = a.a();
                xp4Var.t(A);
            }
            if (d != null) {
                d.O();
            }
        }
        l(A);
        this.h.execute(new vl4(this, (byte) 2));
    }

    public final lb0 d(lb0 lb0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        vb0 vb0Var;
        ol4 ol4Var = this.a;
        ol4Var.a();
        String str2 = ol4Var.c.a;
        String str3 = lb0Var.a;
        ol4Var.a();
        String str4 = ol4Var.c.h;
        String str5 = lb0Var.d;
        ul4 ul4Var = this.b;
        xe1 xe1Var = ul4Var.c;
        if (xe1Var.c()) {
            URL a = ul4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = ul4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    ul4.h(c);
                    responseCode = c.getResponseCode();
                    xe1Var.e(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (IOException | AssertionError unused) {
                    httpURLConnection = c;
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
                if (z) {
                    vb0Var = ul4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    ul4.b(c, null, str2, str4);
                    httpURLConnection = c;
                    try {
                    } catch (IOException | AssertionError unused2) {
                        continue;
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        throw th;
                    }
                    if (responseCode != 401 && responseCode != 404) {
                        if (responseCode != 429) {
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                if (((byte) (0 | 1)) == 1) {
                                    vb0 vb0Var2 = new vb0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    vb0Var = vb0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new y40("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        vb0 vb0Var3 = new vb0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        vb0Var = vb0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = er8.F(vb0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            kb0 a2 = lb0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new y40("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    kb0 a3 = lb0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = vb0Var.a;
                long j = vb0Var.b;
                this.d.a.getClass();
                kb0 a4 = lb0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new y40("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new y40("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final Task e() {
        String str;
        h();
        synchronized (this) {
            str = this.i;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new bz4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new vl4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new sy4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new vl4(this, (byte) 1));
        return task;
    }

    public final void g(lb0 lb0Var) {
        synchronized (l) {
            ol4 ol4Var = this.a;
            ol4Var.a();
            e27 d = e27.d(ol4Var.a);
            this.c.t(lb0Var);
            if (d != null) {
                d.O();
            }
        }
    }

    public final void h() {
        ol4 ol4Var = this.a;
        ol4Var.a();
        r4f.g(ol4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ol4Var.a();
        r4f.g(ol4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ol4Var.a();
        r4f.g(ol4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ol4Var.a();
        String str = ol4Var.c.b;
        Pattern pattern = qkc.b;
        r4f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        ol4Var.a();
        r4f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", qkc.b.matcher(ol4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.lb0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl4.i(lb0):java.lang.String");
    }

    public final lb0 j(lb0 lb0Var) {
        int responseCode;
        boolean z;
        bb0 e;
        String str = lb0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            mq5 mq5Var = (mq5) this.e.get();
            mq5Var.getClass();
            String[] strArr = mq5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) mq5Var.a.b(new vq8(xg4.q("|T|", mq5Var.b, "|", strArr[i])), null);
                if (str3 != null && !str3.isEmpty()) {
                    if (str3.startsWith("{")) {
                        try {
                            str2 = new JSONObject(str3).getString("token");
                        } catch (JSONException unused) {
                        }
                    } else {
                        str2 = str3;
                    }
                } else {
                    i++;
                }
            }
        }
        ol4 ol4Var = this.a;
        ol4Var.a();
        String str4 = ol4Var.c.a;
        ol4Var.a();
        String str5 = ol4Var.c.h;
        ol4Var.a();
        String str6 = ol4Var.c.b;
        ul4 ul4Var = this.b;
        xe1 xe1Var = ul4Var.c;
        if (xe1Var.c()) {
            URL a = ul4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = ul4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    ul4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    xe1Var.e(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (IOException | AssertionError unused2) {
                } catch (Throwable th) {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
                if (z) {
                    e = ul4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    ul4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            bb0 bb0Var = new bb0(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = bb0Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new y40("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = er8.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        kb0 a2 = lb0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new y40("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                vb0 vb0Var = e.d;
                String str9 = vb0Var.a;
                long j = vb0Var.b;
                kb0 a3 = lb0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new y40("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new y40("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((b8b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(lb0 lb0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((b8b) it.next()).b(lb0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
