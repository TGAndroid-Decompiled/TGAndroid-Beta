package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class z13 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final tp5 b;
    public final pr c;
    public final em4 d;
    public final gd1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        cq1.q(5, hashMap, "armeabi", 6, "armeabi-v7a");
        cq1.q(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public z13(Context context, tp5 tp5Var, pr prVar, em4 em4Var, gd1 gd1Var) {
        this.a = context;
        this.b = tp5Var;
        this.c = prVar;
        this.d = em4Var;
        this.e = gd1Var;
    }

    public static v90 c(hea heaVar, int i) {
        v90 v90Var;
        String str = (String) heaVar.b;
        String str2 = (String) heaVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) heaVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        hea heaVar2 = (hea) heaVar.d;
        if (i >= 8) {
            hea heaVar3 = heaVar2;
            while (heaVar3 != null) {
                heaVar3 = (hea) heaVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (heaVar2 != null && i3 == 0) {
                v90Var = c(heaVar2, i + 1);
            } else {
                v90Var = null;
            }
            if (b == 1) {
                return new v90(str, str2, d, v90Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            knb.g(wt2.o("Missing required properties:", sb));
            return null;
        }
        h7d.j("Null frames");
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        long j;
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            ?? obj = new Object();
            obj.e = i;
            obj.f = (byte) (obj.f | 4);
            long j2 = 0;
            if (stackTraceElement.isNativeMethod()) {
                j = Math.max(stackTraceElement.getLineNumber(), 0L);
            } else {
                j = 0;
            }
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j2 = stackTraceElement.getLineNumber();
            }
            obj.a = j;
            obj.b = str;
            obj.c = fileName;
            obj.d = j2;
            obj.f = (byte) (((byte) (obj.f | 1)) | 2);
            arrayList.add(obj.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static w90 e() {
        return new w90(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        pr prVar = this.c;
        String str = prVar.e;
        if (str != null) {
            String str2 = prVar.b;
            if (b == 3) {
                return Collections.singletonList(new u90(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            knb.g(wt2.o("Missing required properties:", sb));
            return null;
        }
        h7d.j("Null name");
        return null;
    }

    public final defpackage.ca0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z13.b(int):ca0");
    }
}
