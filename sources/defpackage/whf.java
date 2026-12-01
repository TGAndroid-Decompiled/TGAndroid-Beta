package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
public final class whf {
    public static final Charset b = Charset.forName("UTF-8");
    public static final gs9 c;
    public static final gs9 d;
    public static final ConcurrentHashMap e;
    public static final HashMap f;
    public static Boolean g;
    public static Long h;
    public static final aid i;
    public final Context a;

    static {
        gs9 gs9Var = new gs9(Uri.parse("content://com.google.android.gms.phenotype/com.google.android.gms.clearcut.public"), "gms:playlog:service:samplingrules_", "LogSamplingRules__", (byte) 21);
        c = gs9Var;
        d = new gs9(Uri.parse("content://com.google.android.gms.phenotype/com.google.android.gms.clearcut.public"), "gms:playlog:service:sampling_", "LogSampling__", (byte) 21);
        e = new ConcurrentHashMap();
        f = new HashMap();
        g = null;
        h = null;
        i = new aid(gs9Var, "enable_log_sampling_rules", Boolean.FALSE, (byte) 0);
    }

    public whf(Context context) {
        this.a = context;
        if (context != null) {
            rgd.b(context);
        }
    }

    public static long a(long j, String str) {
        if (str != null && !str.isEmpty()) {
            byte[] bytes = str.getBytes(b);
            ByteBuffer allocate = ByteBuffer.allocate(bytes.length + 8);
            allocate.put(bytes);
            allocate.putLong(j);
            return qdf.c(allocate.array());
        }
        return qdf.c(ByteBuffer.allocate(8).putLong(j).array());
    }

    public static boolean b(long j, long j2, long j3) {
        if (j2 >= 0 && j3 > 0) {
            if (j < 0) {
                j = ((j & Long.MAX_VALUE) % j3) + (Long.MAX_VALUE % j3) + 1;
            }
            if (j % j3 >= j2) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean c(Context context) {
        boolean z;
        Boolean bool = g;
        if (bool == null) {
            if (a9d.a(context).a.checkCallingOrSelfPermission("com.google.android.providers.gsf.permission.READ_GSERVICES") == 0) {
                z = true;
            } else {
                z = false;
            }
            bool = Boolean.valueOf(z);
            g = bool;
        }
        return bool.booleanValue();
    }

    public static long d(Context context) {
        Object obj;
        long j = 0;
        Long l = 0L;
        Long l2 = h;
        if (l2 == null) {
            if (context == null) {
                return 0L;
            }
            if (c(context)) {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uri = xrf.a;
                synchronized (xrf.class) {
                    xrf.c(contentResolver);
                    obj = xrf.k;
                }
                HashMap hashMap = xrf.i;
                Long l3 = (Long) xrf.a(hashMap, "android_id", l);
                if (l3 != null) {
                    j = l3.longValue();
                } else {
                    String b2 = xrf.b(contentResolver, "android_id");
                    if (b2 != null) {
                        try {
                            long parseLong = Long.parseLong(b2);
                            l3 = Long.valueOf(parseLong);
                            j = parseLong;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    xrf.e(obj, hashMap, "android_id", l3);
                }
                l = Long.valueOf(j);
            }
            h = l;
        } else {
            l = l2;
        }
        return l.longValue();
    }
}
