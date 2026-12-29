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
    public final os5 b;
    public final ps c;
    public final kf4 d;
    public final w89 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        oq1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        oq1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public z13(Context context, os5 os5Var, ps psVar, kf4 kf4Var, w89 w89Var) {
        this.a = context;
        this.b = os5Var;
        this.c = psVar;
        this.d = kf4Var;
        this.e = w89Var;
    }

    public static ab0 c(zia ziaVar, int i) {
        ab0 ab0Var;
        String str = (String) ziaVar.c;
        String str2 = (String) ziaVar.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) ziaVar.d;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        zia ziaVar2 = (zia) ziaVar.e;
        if (i >= 8) {
            zia ziaVar3 = ziaVar2;
            while (ziaVar3 != null) {
                ziaVar3 = (zia) ziaVar3.e;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d != null) {
            byte b = (byte) (0 | 1);
            if (ziaVar2 != null && i3 == 0) {
                ab0Var = c(ziaVar2, i + 1);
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
            rfe.b(eu2.o("Missing required properties:", sb));
            return null;
        }
        i3g.j("Null frames");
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
            rfe.b(eu2.o("Missing required properties:", sb));
            return null;
        }
        i3g.j("Null name");
        return null;
    }

    public final defpackage.hb0 b(int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z13.b(int):hb0");
    }
}
