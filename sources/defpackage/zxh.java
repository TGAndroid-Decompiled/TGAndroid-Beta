package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class zxh {
    public static final zl6 j = new zl6("ApplicationAnalytics", null);
    public final dch a;
    public final scg b;
    public final y5i c;
    public final SharedPreferences f;
    public h2i g;
    public df1 h;
    public boolean i;
    public final yi9 e = new yi9(Looper.getMainLooper(), (byte) 3);
    public final o9g d = new o9g(this, (byte) 7);

    public zxh(SharedPreferences sharedPreferences, dch dchVar, scg scgVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = dchVar;
        this.b = scgVar;
        this.c = new y5i(str, bundle);
    }

    public static void a(zxh zxhVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        zxhVar.c();
        zxhVar.a.a(zxhVar.c.a(zxhVar.g, i), 228);
        zxhVar.e.removeCallbacks(zxhVar.d);
        if (!zxhVar.i) {
            zxhVar.g = null;
        }
    }

    public static void b(zxh zxhVar) {
        h2i h2iVar = zxhVar.g;
        SharedPreferences sharedPreferences = zxhVar.f;
        h2iVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        h2i.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", h2iVar.b);
        edit.putString("receiver_metrics_id", h2iVar.c);
        edit.putLong("analytics_session_id", h2iVar.d);
        edit.putInt("event_sequence_number", h2iVar.e);
        edit.putString("receiver_session_id", h2iVar.f);
        edit.putInt("device_capabilities", h2iVar.g);
        edit.putString("device_model_name", h2iVar.h);
        edit.putInt("analytics_session_start_type", h2iVar.j);
        edit.putBoolean("is_output_switcher_enabled", h2iVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        h2i h2iVar;
        if (f()) {
            df1 df1Var = this.h;
            if (df1Var != null) {
                ryh.e("Must be called from the main thread.");
                castDevice = df1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (h2iVar = this.g) != null) {
                    h2iVar.c = str;
                    h2iVar.g = castDevice.r;
                    h2iVar.h = castDevice.e;
                }
            }
            ryh.h(this.g);
            return;
        }
        zl6 zl6Var = j;
        Log.w(zl6Var.a, zl6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        h2i h2iVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        h2i h2iVar2 = new h2i(this.b);
        h2i.l++;
        this.g = h2iVar2;
        df1 df1Var = this.h;
        if (df1Var != null && df1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        h2iVar2.i = z;
        zl6 zl6Var = ze1.l;
        ryh.e("Must be called from the main thread.");
        ze1 ze1Var = ze1.n;
        ryh.h(ze1Var);
        ryh.e("Must be called from the main thread.");
        h2iVar2.b = ze1Var.e.a;
        df1 df1Var2 = this.h;
        if (df1Var2 == null) {
            castDevice = null;
        } else {
            ryh.e("Must be called from the main thread.");
            castDevice = df1Var2.k;
        }
        if (castDevice != null && (h2iVar = this.g) != null) {
            h2iVar.c = castDevice.x;
            h2iVar.g = castDevice.r;
            h2iVar.h = castDevice.e;
        }
        h2i h2iVar3 = this.g;
        ryh.h(h2iVar3);
        df1 df1Var3 = this.h;
        if (df1Var3 != null) {
            i = df1Var3.e();
        }
        h2iVar3.j = i;
        ryh.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        zl6 zl6Var = j;
        if (this.g == null) {
            zl6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        zl6 zl6Var2 = ze1.l;
        ryh.e("Must be called from the main thread.");
        ze1 ze1Var = ze1.n;
        ryh.h(ze1Var);
        ryh.e("Must be called from the main thread.");
        String str2 = ze1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            ryh.h(this.g);
            return true;
        }
        zl6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        ryh.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
