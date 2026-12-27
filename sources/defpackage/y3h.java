package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class y3h {
    public static final lr6 j = new lr6("ApplicationAnalytics", null);
    public final big a;
    public final rif b;
    public final xbh c;
    public final SharedPreferences f;
    public h8h g;
    public lg1 h;
    public boolean i;
    public final lq9 e = new lq9(Looper.getMainLooper(), (byte) 3);
    public final mof d = new mof(this, (byte) 3);

    public y3h(SharedPreferences sharedPreferences, big bigVar, rif rifVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = bigVar;
        this.b = rifVar;
        this.c = new xbh(str, bundle);
    }

    public static void a(y3h y3hVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        y3hVar.c();
        y3hVar.a.a(y3hVar.c.a(y3hVar.g, i), 228);
        y3hVar.e.removeCallbacks(y3hVar.d);
        if (!y3hVar.i) {
            y3hVar.g = null;
        }
    }

    public static void b(y3h y3hVar) {
        h8h h8hVar = y3hVar.g;
        SharedPreferences sharedPreferences = y3hVar.f;
        h8hVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        h8h.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", h8hVar.b);
        edit.putString("receiver_metrics_id", h8hVar.c);
        edit.putLong("analytics_session_id", h8hVar.d);
        edit.putInt("event_sequence_number", h8hVar.e);
        edit.putString("receiver_session_id", h8hVar.f);
        edit.putInt("device_capabilities", h8hVar.g);
        edit.putString("device_model_name", h8hVar.h);
        edit.putInt("analytics_session_start_type", h8hVar.j);
        edit.putBoolean("is_output_switcher_enabled", h8hVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        h8h h8hVar;
        if (f()) {
            lg1 lg1Var = this.h;
            if (lg1Var != null) {
                g4h.e("Must be called from the main thread.");
                castDevice = lg1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (h8hVar = this.g) != null) {
                    h8hVar.c = str;
                    h8hVar.g = castDevice.r;
                    h8hVar.h = castDevice.e;
                }
            }
            g4h.h(this.g);
            return;
        }
        lr6 lr6Var = j;
        Log.w(lr6Var.a, lr6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        h8h h8hVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        h8h h8hVar2 = new h8h(this.b);
        h8h.l++;
        this.g = h8hVar2;
        lg1 lg1Var = this.h;
        if (lg1Var != null && lg1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        h8hVar2.i = z;
        lr6 lr6Var = hg1.l;
        g4h.e("Must be called from the main thread.");
        hg1 hg1Var = hg1.n;
        g4h.h(hg1Var);
        g4h.e("Must be called from the main thread.");
        h8hVar2.b = hg1Var.e.a;
        lg1 lg1Var2 = this.h;
        if (lg1Var2 == null) {
            castDevice = null;
        } else {
            g4h.e("Must be called from the main thread.");
            castDevice = lg1Var2.k;
        }
        if (castDevice != null && (h8hVar = this.g) != null) {
            h8hVar.c = castDevice.x;
            h8hVar.g = castDevice.r;
            h8hVar.h = castDevice.e;
        }
        h8h h8hVar3 = this.g;
        g4h.h(h8hVar3);
        lg1 lg1Var3 = this.h;
        if (lg1Var3 != null) {
            i = lg1Var3.e();
        }
        h8hVar3.j = i;
        g4h.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        lr6 lr6Var = j;
        if (this.g == null) {
            lr6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        lr6 lr6Var2 = hg1.l;
        g4h.e("Must be called from the main thread.");
        hg1 hg1Var = hg1.n;
        g4h.h(hg1Var);
        g4h.e("Must be called from the main thread.");
        String str2 = hg1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            g4h.h(this.g);
            return true;
        }
        lr6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        g4h.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
