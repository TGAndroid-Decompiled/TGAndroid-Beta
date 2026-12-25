package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class z43 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final gy5 b;
    public final et c;
    public final at4 d;
    public final jf1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        bs1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        bs1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public z43(Context context, gy5 gy5Var, et etVar, at4 at4Var, jf1 jf1Var) {
        this.a = context;
        this.b = gy5Var;
        this.c = etVar;
        this.d = at4Var;
        this.e = jf1Var;
    }

    public static sb0 c(fld fldVar, int i) {
        sb0 sb0Var;
        String str = (String) fldVar.c;
        String str2 = (String) fldVar.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) fldVar.d;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        fld fldVar2 = (fld) fldVar.e;
        if (i >= 8) {
            fld fldVar3 = fldVar2;
            while (fldVar3 != null) {
                fldVar3 = (fld) fldVar3.e;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (fldVar2 != null && i3 == 0) {
                sb0Var = c(fldVar2, i + 1);
            } else {
                sb0Var = null;
            }
            if (b == 1) {
                return new sb0(str, str2, d, sb0Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            qac.g(yw2.o("Missing required properties:", sb));
            return null;
        }
        pod.j("Null frames");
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

    public static tb0 e() {
        return new tb0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        et etVar = this.c;
        String str = etVar.e;
        if (str != null) {
            String str2 = etVar.b;
            if (b == 3) {
                return Collections.singletonList(new rb0(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            qac.g(yw2.o("Missing required properties:", sb));
            return null;
        }
        pod.j("Null name");
        return null;
    }

    public final defpackage.zb0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z43.b(int):zb0");
    }
}
