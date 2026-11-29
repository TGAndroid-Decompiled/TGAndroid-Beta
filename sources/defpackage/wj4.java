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
public final class wj4 implements xj4 {
    public static final Object l = new Object();
    public final oj4 a;
    public final uj4 b;
    public final pk4 c;
    public final vfc d;
    public final f46 e;
    public final Object f;
    public final ExecutorService g;
    public final gba h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public wj4(oj4 oj4Var, kz8 kz8Var, ExecutorService executorService, gba gbaVar) {
        oj4Var.a();
        uj4 uj4Var = new uj4(oj4Var.a, kz8Var);
        pk4 pk4Var = new pk4(oj4Var);
        dee deeVar = dee.E;
        dee deeVar2 = deeVar;
        if (deeVar == null) {
            ?? obj = new Object();
            dee.E = obj;
            deeVar2 = obj;
        }
        vfc vfcVar = vfc.c;
        if (vfcVar == null) {
            vfcVar = new vfc(deeVar2);
            vfc.c = vfcVar;
        }
        f46 f46Var = new f46(new yr2(oj4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = oj4Var;
        this.b = uj4Var;
        this.c = pk4Var;
        this.d = vfcVar;
        this.e = f46Var;
        this.g = executorService;
        this.h = gbaVar;
    }

    public final void a(g3b g3bVar) {
        synchronized (this.f) {
            this.k.add(g3bVar);
        }
    }

    public final synchronized void b(ib0 ib0Var, ib0 ib0Var2) {
        boolean z;
        boolean z2 = false;
        if (ib0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = ib0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(ib0Var.a, str)) {
                z2 = true;
            } else {
                if (ib0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((ak4) it.next()).a;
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
        ib0 x;
        synchronized (l) {
            oj4 oj4Var = this.a;
            oj4Var.a();
            nz6 e = nz6.e(oj4Var.a);
            x = this.c.x();
            int i = x.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(x);
                pk4 pk4Var = this.c;
                hb0 a = x.a();
                a.a = i2;
                a.b = 3;
                x = a.a();
                pk4Var.q(x);
            }
            if (e != null) {
                e.F();
            }
        }
        l(x);
        this.h.execute(new vj4(this, (byte) 2));
    }

    public final ib0 d(ib0 ib0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        sb0 sb0Var;
        oj4 oj4Var = this.a;
        oj4Var.a();
        String str2 = oj4Var.c.a;
        String str3 = ib0Var.a;
        oj4Var.a();
        String str4 = oj4Var.c.h;
        String str5 = ib0Var.d;
        uj4 uj4Var = this.b;
        se1 se1Var = uj4Var.c;
        if (se1Var.c()) {
            URL a = uj4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = uj4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    uj4.h(c);
                    responseCode = c.getResponseCode();
                    se1Var.e(responseCode);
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
                    sb0Var = uj4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    uj4.b(c, null, str2, str4);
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
                                    sb0 sb0Var2 = new sb0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    sb0Var = sb0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new v40("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        sb0 sb0Var3 = new sb0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        sb0Var = sb0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = um8.F(sb0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            hb0 a2 = ib0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new v40("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    hb0 a3 = ib0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = sb0Var.a;
                long j = sb0Var.b;
                this.d.a.getClass();
                hb0 a4 = ib0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new v40("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new v40("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new vw4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new vj4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new mw4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new vj4(this, (byte) 1));
        return task;
    }

    public final void g(ib0 ib0Var) {
        synchronized (l) {
            oj4 oj4Var = this.a;
            oj4Var.a();
            nz6 e = nz6.e(oj4Var.a);
            this.c.q(ib0Var);
            if (e != null) {
                e.F();
            }
        }
    }

    public final void h() {
        oj4 oj4Var = this.a;
        oj4Var.a();
        hze.g(oj4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        oj4Var.a();
        hze.g(oj4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        oj4Var.a();
        hze.g(oj4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        oj4Var.a();
        String str = oj4Var.c.b;
        Pattern pattern = vfc.b;
        hze.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        oj4Var.a();
        hze.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", vfc.b.matcher(oj4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.ib0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj4.i(ib0):java.lang.String");
    }

    public final ib0 j(ib0 ib0Var) {
        int responseCode;
        boolean z;
        ya0 e;
        String str = ib0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            xn5 xn5Var = (xn5) this.e.get();
            xn5Var.getClass();
            String[] strArr = xn5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) xn5Var.a.b(new lm8(te4.q("|T|", xn5Var.b, "|", strArr[i])), null);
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
        oj4 oj4Var = this.a;
        oj4Var.a();
        String str4 = oj4Var.c.a;
        oj4Var.a();
        String str5 = oj4Var.c.h;
        oj4Var.a();
        String str6 = oj4Var.c.b;
        uj4 uj4Var = this.b;
        se1 se1Var = uj4Var.c;
        if (se1Var.c()) {
            URL a = uj4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = uj4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    uj4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    se1Var.e(responseCode);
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
                    e = uj4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    uj4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            ya0 ya0Var = new ya0(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = ya0Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new v40("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = um8.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        hb0 a2 = ib0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new v40("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                sb0 sb0Var = e.d;
                String str9 = sb0Var.a;
                long j = sb0Var.b;
                hb0 a3 = ib0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new v40("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new v40("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((g3b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(ib0 ib0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((g3b) it.next()).b(ib0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
