package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class xac {
    public static WeakReference d;
    public final SharedPreferences a;
    public en9 b;
    public final ScheduledThreadPoolExecutor c;

    public xac(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized l8c a() {
        l8c l8cVar;
        String w = this.b.w();
        Pattern pattern = l8c.d;
        l8cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                l8cVar = new l8c(split[0], split[1]);
            }
        }
        return l8cVar;
    }

    public final synchronized void b() {
        this.b = en9.l(this.a, this.c);
    }

    public final synchronized void c(l8c l8cVar) {
        this.b.A(l8cVar.c);
    }
}
