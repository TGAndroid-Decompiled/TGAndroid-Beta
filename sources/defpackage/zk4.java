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
public final class zk4 implements al4 {
    public static final Object l = new Object();
    public final rk4 a;
    public final xk4 b;
    public final nw3 c;
    public final ckf d;
    public final w56 e;
    public final Object f;
    public final ExecutorService g;
    public final gca h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public zk4(rk4 rk4Var, x19 x19Var, ExecutorService executorService, gca gcaVar) {
        rk4Var.a();
        xk4 xk4Var = new xk4(rk4Var.a, x19Var);
        nw3 nw3Var = new nw3(rk4Var);
        jri jriVar = jri.I;
        if (jriVar == null) {
            jriVar = new jri((byte) 28);
            jri.I = jriVar;
        }
        ckf ckfVar = ckf.c;
        if (ckfVar == null) {
            ckfVar = new ckf(jriVar);
            ckf.c = ckfVar;
        }
        w56 w56Var = new w56(new zq2(rk4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = rk4Var;
        this.b = xk4Var;
        this.c = nw3Var;
        this.d = ckfVar;
        this.e = w56Var;
        this.g = executorService;
        this.h = gcaVar;
    }

    public final void a(m3b m3bVar) {
        synchronized (this.f) {
            this.k.add(m3bVar);
        }
    }

    public final synchronized void b(fc0 fc0Var, fc0 fc0Var2) {
        boolean z;
        boolean z2 = false;
        if (fc0Var2.b == 4) {
            z = true;
        } else {
            z = false;
        }
        String str = fc0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(fc0Var.a, str)) {
                z2 = true;
            } else {
                if (fc0Var.b == 4) {
                    z2 = true;
                }
                z2 = !z2;
            }
        }
        if (z2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((dl4) it.next()).a;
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
        fc0 a0;
        synchronized (l) {
            rk4 rk4Var = this.a;
            rk4Var.a();
            e17 b = e17.b(rk4Var.a);
            a0 = this.c.a0();
            int i = a0.b;
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            if (z) {
                String i2 = i(a0);
                nw3 nw3Var = this.c;
                ec0 a = a0.a();
                a.a = i2;
                a.b = 3;
                a0 = a.a();
                nw3Var.S(a0);
            }
            if (b != null) {
                b.A();
            }
        }
        l(a0);
        this.h.execute(new yk4(this, (byte) 2));
    }

    public final fc0 d(fc0 fc0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        boolean z;
        String str;
        pc0 pc0Var;
        rk4 rk4Var = this.a;
        rk4Var.a();
        String str2 = rk4Var.c.a;
        String str3 = fc0Var.a;
        rk4Var.a();
        String str4 = rk4Var.c.h;
        String str5 = fc0Var.d;
        xk4 xk4Var = this.b;
        te1 te1Var = xk4Var.c;
        if (te1Var.c()) {
            URL a = xk4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c = xk4Var.c(a, str2);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    xk4.h(c);
                    responseCode = c.getResponseCode();
                    te1Var.e(responseCode);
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
                    pc0Var = xk4.f(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    str = null;
                } else {
                    xk4.b(c, null, str2, str4);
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
                                    pc0 pc0Var2 = new pc0(null, 0L, 2);
                                    httpURLConnection.disconnect();
                                    TrafficStats.clearThreadStatsTag();
                                    pc0Var = pc0Var2;
                                    str = null;
                                } else {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                            } else {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                            }
                        } else {
                            throw new t50("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    } else if (((byte) (0 | 1)) == 1) {
                        str = null;
                        pc0 pc0Var3 = new pc0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        pc0Var = pc0Var3;
                    } else {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                }
                int F = qp8.F(pc0Var.c);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            m(str);
                            ec0 a2 = fc0Var.a();
                            a2.b = 2;
                            return a2.a();
                        }
                        throw new t50("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    ec0 a3 = fc0Var.a();
                    a3.g = "BAD CONFIG";
                    a3.b = 5;
                    return a3.a();
                }
                String str6 = pc0Var.a;
                long j = pc0Var.b;
                this.d.a.getClass();
                ec0 a4 = fc0Var.a();
                a4.c = str6;
                a4.e = j;
                a4.f = System.currentTimeMillis() / 1000;
                a4.h = (byte) (((byte) (a4.h | 1)) | 2);
                return a4.a();
            }
            throw new t50("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new t50("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new gy4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new yk4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new xx4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new yk4(this, (byte) 1));
        return task;
    }

    public final void g(fc0 fc0Var) {
        synchronized (l) {
            rk4 rk4Var = this.a;
            rk4Var.a();
            e17 b = e17.b(rk4Var.a);
            this.c.S(fc0Var);
            if (b != null) {
                b.A();
            }
        }
    }

    public final void h() {
        rk4 rk4Var = this.a;
        rk4Var.a();
        z6i.g(rk4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        rk4Var.a();
        z6i.g(rk4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        rk4Var.a();
        z6i.g(rk4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        rk4Var.a();
        String str = rk4Var.c.b;
        Pattern pattern = ckf.b;
        z6i.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        rk4Var.a();
        z6i.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", ckf.b.matcher(rk4Var.c.a).matches());
    }

    public final java.lang.String i(defpackage.fc0 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk4.i(fc0):java.lang.String");
    }

    public final fc0 j(fc0 fc0Var) {
        int responseCode;
        boolean z;
        vb0 e;
        String str = fc0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            lp5 lp5Var = (lp5) this.e.get();
            lp5Var.getClass();
            String[] strArr = lp5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) lp5Var.a.b(new hp8(zo6.p("|T|", lp5Var.b, "|", strArr[i])), null);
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
        rk4 rk4Var = this.a;
        rk4Var.a();
        String str4 = rk4Var.c.a;
        rk4Var.a();
        String str5 = rk4Var.c.h;
        rk4Var.a();
        String str6 = rk4Var.c.b;
        xk4 xk4Var = this.b;
        te1 te1Var = xk4Var.c;
        if (te1Var.c()) {
            URL a = xk4.a("projects/" + str5 + "/installations");
            for (int i2 = 0; i2 <= 1; i2++) {
                TrafficStats.setThreadStatsTag(32769);
                HttpURLConnection c = xk4Var.c(a, str4);
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    xk4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    te1Var.e(responseCode);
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
                    e = xk4.e(c);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    xk4.b(c, str6, str4, str5);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            vb0 vb0Var = new vb0(null, null, null, null, 2);
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            e = vb0Var;
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    } else {
                        throw new t50("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                }
                int F = qp8.F(e.e);
                if (F != 0) {
                    if (F == 1) {
                        ec0 a2 = fc0Var.a();
                        a2.g = "BAD CONFIG";
                        a2.b = 5;
                        return a2.a();
                    }
                    throw new t50("Firebase Installations Service is unavailable. Please try again later.");
                }
                String str7 = e.b;
                String str8 = e.c;
                this.d.a.getClass();
                pc0 pc0Var = e.d;
                String str9 = pc0Var.a;
                long j = pc0Var.b;
                ec0 a3 = fc0Var.a();
                a3.a = str7;
                a3.b = 4;
                a3.c = str9;
                a3.d = str8;
                a3.e = j;
                a3.f = System.currentTimeMillis() / 1000;
                a3.h = (byte) (((byte) (a3.h | 1)) | 2);
                return a3.a();
            }
            throw new t50("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new t50("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((m3b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(fc0 fc0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((m3b) it.next()).b(fc0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
