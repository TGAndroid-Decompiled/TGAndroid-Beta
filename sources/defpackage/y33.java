package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
public final class y33 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final dx5 b;
    public final es c;
    public final lu4 d;
    public final le1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        fr1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        fr1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public y33(Context context, dx5 dx5Var, es esVar, lu4 lu4Var, le1 le1Var) {
        this.a = context;
        this.b = dx5Var;
        this.c = esVar;
        this.d = lu4Var;
        this.e = le1Var;
    }

    public static sa0 c(zjd zjdVar, int i) {
        sa0 sa0Var;
        String str = (String) zjdVar.c;
        String str2 = (String) zjdVar.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) zjdVar.d;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        zjd zjdVar2 = (zjd) zjdVar.e;
        if (i >= 8) {
            zjd zjdVar3 = zjdVar2;
            while (zjdVar3 != null) {
                zjdVar3 = (zjd) zjdVar3.e;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (zjdVar2 != null && i3 == 0) {
                sa0Var = c(zjdVar2, i + 1);
            } else {
                sa0Var = null;
            }
            if (b == 1) {
                return new sa0(str, str2, d, sa0Var, i3);
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" overflowCount");
            }
            wzb.b(xv2.o("Missing required properties:", sb));
            return null;
        }
        ild.c("Null frames");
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

    public static ta0 e() {
        return new ta0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        es esVar = this.c;
        String str = esVar.e;
        if (str != null) {
            String str2 = esVar.b;
            if (b == 3) {
                return Collections.singletonList(new ra0(str, str2, 0L, 0L));
            }
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b & 2) == 0) {
                sb.append(" size");
            }
            wzb.b(xv2.o("Missing required properties:", sb));
            return null;
        }
        ild.c("Null name");
        return null;
    }

    public final defpackage.za0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y33.b(int):za0");
    }
}
