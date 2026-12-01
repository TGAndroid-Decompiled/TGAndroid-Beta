package defpackage;

import android.app.DownloadManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.messenger.a;
public final class xp0 {
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public final DownloadManager d;
    public final ArrayList e = new ArrayList();
    public wp0 f;

    public xp0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = (DownloadManager) context.getSystemService("download");
        Set<String> stringSet = context.getSharedPreferences("botdownloads_" + i, 0).getStringSet(String.valueOf(j), null);
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    wp0 wp0Var = new wp0(this, new JSONObject(str));
                    File file = wp0Var.d;
                    if (file != null && file.exists()) {
                        this.e.add(wp0Var);
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            }
        }
    }

    public static void a() {
        Context context = a.b;
        if (context == null) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            context.getSharedPreferences("botdownloads_" + i, 0).edit().clear().apply();
        }
        g.clear();
    }

    public static xp0 c(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        xp0 xp0Var = (xp0) hashMap.get(pair);
        if (xp0Var == null) {
            xp0 xp0Var2 = new xp0(context, i, j);
            hashMap.put(pair, xp0Var2);
            return xp0Var2;
        }
        return xp0Var;
    }

    public final void b(String str, String str2) {
        wp0 d = d(str);
        if (d != null) {
            this.f = d;
            d.k = true;
            e();
            return;
        }
        wp0 wp0Var = new wp0(this, str, str2);
        this.f = wp0Var;
        wp0Var.l = false;
        this.e.add(wp0Var);
        f();
        e();
    }

    public final wp0 d(String str) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wp0 wp0Var = (wp0) obj;
            if (TextUtils.equals(wp0Var.b, str) && wp0Var.h) {
                return wp0Var;
            }
        }
        return null;
    }

    public final void e() {
        nr7.f(this.b).k(nr7.L3, new Object[0]);
    }

    public final void f() {
        String absolutePath;
        int i = 0;
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botdownloads_" + this.b, 0).edit();
        edit.clear();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wp0 wp0Var = (wp0) obj;
            wp0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", wp0Var.b);
                jSONObject.put("file_name", wp0Var.c);
                jSONObject.put("size", wp0Var.g);
                File file = wp0Var.d;
                if (file == null) {
                    absolutePath = null;
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject.put("path", absolutePath);
                jSONObject.put("done", wp0Var.h);
                jSONObject.put("mime", wp0Var.e);
            } catch (Exception e) {
                ae4.g(e, true);
            }
            hashSet.add(jSONObject.toString());
        }
        edit.putStringSet(String.valueOf(this.c), hashSet);
        edit.apply();
    }
}
