package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class y13 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final ms5 b;
    public final ps c;
    public final jf4 d;
    public final wd1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        mq1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        mq1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public y13(Context context, ms5 ms5Var, ps psVar, jf4 jf4Var, wd1 wd1Var) {
        this.a = context;
        this.b = ms5Var;
        this.c = psVar;
        this.d = jf4Var;
        this.e = wd1Var;
    }

    public static ab0 c(fha fhaVar, int i) {
        ab0 ab0Var;
        String str = (String) fhaVar.c;
        String str2 = (String) fhaVar.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) fhaVar.d;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        fha fhaVar2 = (fha) fhaVar.e;
        if (i >= 8) {
            fha fhaVar3 = fhaVar2;
            while (fhaVar3 != null) {
                fhaVar3 = (fha) fhaVar3.e;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (fhaVar2 != null && i3 == 0) {
                ab0Var = c(fhaVar2, i + 1);
            } else {
                ab0Var = null;
            }
            if (b == 1) {
                return new ab0(str, str2, d, ab0Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            vce.b(du2.o("Missing required properties:", sb));
            return null;
        }
        i1g.h("Null frames");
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

    public static bb0 e() {
        return new bb0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        ps psVar = this.c;
        String str = psVar.e;
        if (str != null) {
            String str2 = psVar.b;
            if (b == 3) {
                return Collections.singletonList(new za0(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            vce.b(du2.o("Missing required properties:", sb));
            return null;
        }
        i1g.h("Null name");
        return null;
    }

    public final defpackage.hb0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y13.b(int):hb0");
    }
}
