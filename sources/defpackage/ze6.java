package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.JniCommon;
public final class ze6 implements Runnable {
    public final byte a;
    public final long b;

    public ze6(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override
    public final void run() {
        long elapsedRealtime;
        switch (this.a) {
            case 0:
                long j = this.b;
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                boolean[] zArr = {true};
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("core");
                    String[] strArr = cf6.a;
                    for (int i = 0; i < 82; i++) {
                        String str = strArr[i];
                        String[] strArr2 = {str, str + "_in", str + "_out"};
                        for (int i2 = 0; i2 < 3; i2++) {
                            String str2 = strArr2[i2];
                            if (cf6.i(str2)) {
                                arrayList.add(str2);
                            }
                        }
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(4);
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        newFixedThreadPool.execute(new tb5((String) arrayList.get(i3), (Serializable) concurrentHashMap, (Serializable) concurrentHashMap2, (Object) zArr, (byte) 13));
                    }
                    newFixedThreadPool.shutdown();
                    if (!newFixedThreadPool.awaitTermination(1L, TimeUnit.MINUTES)) {
                        newFixedThreadPool.shutdownNow();
                        zArr[0] = false;
                    }
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        edit.putLong("ltr_size_" + ((String) entry.getKey()), ((Long) entry.getValue()).longValue());
                    }
                    if (zArr[0]) {
                        edit.putLong("ltr_sizes_checked", j);
                    }
                    edit.apply();
                    if (zArr[0]) {
                        elapsedRealtime = 0;
                    } else {
                        elapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    cf6.h = elapsedRealtime;
                    synchronized (cf6.class) {
                        cf6.g = false;
                    }
                } catch (Throwable th) {
                    try {
                        qe4.g(th, true);
                        synchronized (cf6.class) {
                            cf6.g = false;
                        }
                    } catch (Throwable th2) {
                        synchronized (cf6.class) {
                            cf6.g = false;
                            throw th2;
                        }
                    }
                }
                pm.h3(new zv5(new HashMap(concurrentHashMap2), (byte) 14));
                cf6.n();
                return;
            case 1:
                JniCommon.nativeReleaseRef(this.b);
                return;
            case 2:
                long j2 = this.b;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(wu1.ra(j2));
                    return;
                }
                return;
            case 3:
                long j3 = this.b;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(wu1.ra(j3));
                    return;
                }
                return;
            case 4:
                long j4 = this.b;
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", j4);
                    bundle.putBoolean("my_profile", true);
                    bundle.putBoolean("open_gifts", true);
                    T3.presentFragment(new ProfileActivity(bundle, null));
                    return;
                }
                return;
            default:
                long j5 = this.b;
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(wu1.ra(j5));
                    return;
                }
                return;
        }
    }
}
