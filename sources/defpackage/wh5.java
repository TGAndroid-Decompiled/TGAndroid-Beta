package defpackage;

import android.content.Context;
import android.os.Build;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
public final class wh5 {
    public static final kn8 b = new kn8("fire-global");
    public static final kn8 c = new kn8("fire-count");
    public static final kn8 d = new kn8("last-used-date");
    public final ex5 a;

    public wh5(Context context, String str) {
        this.a = new ex5(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static kn8 d(dm7 dm7Var, String str) {
        for (Map.Entry entry : dm7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        String str3 = ((kn8) entry.getKey()).a;
                        str3.getClass();
                        return new kn8(str3);
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void f(dm7 dm7Var, String str) {
        kn8 d2 = d(dm7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) xue.a(dm7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            dm7Var.b();
            dm7Var.a.remove(d2);
            return;
        }
        dm7Var.d(d2, hashSet);
    }

    public final synchronized void a() {
        this.a.a(new yx2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) bzd.a(new g83(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new w90(((kn8) entry.getKey()).a, new ArrayList(hashSet)));
                }
            }
        }
        j(System.currentTimeMillis());
        return arrayList;
    }

    public final synchronized void e() {
        this.a.a(new a2(this, c(System.currentTimeMillis())));
    }

    public final synchronized boolean g(long j) {
        return h(b, j);
    }

    public final synchronized boolean h(kn8 kn8Var, long j) {
        if (c(((Long) this.a.b(kn8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        dm7 dm7Var = (dm7) bzd.a(new cx5(this.a, kn8Var, Long.valueOf(j), null, (byte) 1));
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                kn8 kn8Var = new kn8(str);
                this.a.a(new w13(this, c2, str, kn8Var, (byte) 2));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void j(final long j) {
        this.a.a(new ws4() {
            @Override
            public final Object invoke(Object obj) {
                ((dm7) obj).c(wh5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
