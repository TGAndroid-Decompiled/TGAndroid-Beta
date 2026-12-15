package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class y7f {
    public static final el6 j = new el6("ApplicationAnalytics", null);
    public final bme a;
    public final mmd b;
    public final yff c;
    public final SharedPreferences f;
    public hcf g;
    public af1 h;
    public boolean i;
    public final di9 e = new di9(Looper.getMainLooper(), (byte) 3);
    public final x3e d = new x3e(this, (byte) 2);

    public y7f(SharedPreferences sharedPreferences, bme bmeVar, mmd mmdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = bmeVar;
        this.b = mmdVar;
        this.c = new yff(str, bundle);
    }

    public static void a(y7f y7fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        y7fVar.c();
        y7fVar.a.a(y7fVar.c.a(y7fVar.g, i), 228);
        y7fVar.e.removeCallbacks(y7fVar.d);
        if (!y7fVar.i) {
            y7fVar.g = null;
        }
    }

    public static void b(y7f y7fVar) {
        hcf hcfVar = y7fVar.g;
        SharedPreferences sharedPreferences = y7fVar.f;
        hcfVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        hcf.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", hcfVar.b);
        edit.putString("receiver_metrics_id", hcfVar.c);
        edit.putLong("analytics_session_id", hcfVar.d);
        edit.putInt("event_sequence_number", hcfVar.e);
        edit.putString("receiver_session_id", hcfVar.f);
        edit.putInt("device_capabilities", hcfVar.g);
        edit.putString("device_model_name", hcfVar.h);
        edit.putInt("analytics_session_start_type", hcfVar.j);
        edit.putBoolean("is_output_switcher_enabled", hcfVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        hcf hcfVar;
        if (f()) {
            af1 af1Var = this.h;
            if (af1Var != null) {
                n7f.e("Must be called from the main thread.");
                castDevice = af1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (hcfVar = this.g) != null) {
                    hcfVar.c = str;
                    hcfVar.g = castDevice.r;
                    hcfVar.h = castDevice.e;
                }
            }
            n7f.h(this.g);
            return;
        }
        el6 el6Var = j;
        Log.w(el6Var.a, el6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        hcf hcfVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        hcf hcfVar2 = new hcf(this.b);
        hcf.l++;
        this.g = hcfVar2;
        af1 af1Var = this.h;
        if (af1Var != null && af1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        hcfVar2.i = z;
        el6 el6Var = we1.l;
        n7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        n7f.h(we1Var);
        n7f.e("Must be called from the main thread.");
        hcfVar2.b = we1Var.e.a;
        af1 af1Var2 = this.h;
        if (af1Var2 == null) {
            castDevice = null;
        } else {
            n7f.e("Must be called from the main thread.");
            castDevice = af1Var2.k;
        }
        if (castDevice != null && (hcfVar = this.g) != null) {
            hcfVar.c = castDevice.x;
            hcfVar.g = castDevice.r;
            hcfVar.h = castDevice.e;
        }
        hcf hcfVar3 = this.g;
        n7f.h(hcfVar3);
        af1 af1Var3 = this.h;
        if (af1Var3 != null) {
            i = af1Var3.e();
        }
        hcfVar3.j = i;
        n7f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        el6 el6Var = j;
        if (this.g == null) {
            el6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        el6 el6Var2 = we1.l;
        n7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        n7f.h(we1Var);
        n7f.e("Must be called from the main thread.");
        String str2 = we1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            n7f.h(this.g);
            return true;
        }
        el6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        n7f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
