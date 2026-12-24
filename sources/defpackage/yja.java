package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class yja implements gf9, im9, w79 {
    public static yja f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public yja(File file) {
        String str;
        String str2;
        this.a = (byte) 8;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(Y(bufferedReader));
        zp6 zp6Var = (zp6) hashMap.get("content-type");
        if (zp6Var == null) {
            str = null;
        } else {
            str = (String) zp6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            yp6 yp6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (yp6Var != null) {
                        yp6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(yp6Var);
                        zp6 zp6Var2 = (zp6) yp6Var.a.get("content-location");
                        if (zp6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = zp6Var2.a;
                        }
                        hashMap2.put(str2, yp6Var);
                    }
                    yp6Var = new yp6();
                    yp6Var.b = (File) this.b;
                    yp6Var.a.putAll(Y(bufferedReader));
                    yp6Var.c = jArr[0];
                }
            }
            if (yp6Var != null && yp6Var.c != 0 && yp6Var.d != 0) {
                arrayList.add(yp6Var);
                zp6 zp6Var3 = (zp6) yp6Var.a.get("content-location");
                hashMap2.put(zp6Var3 != null ? zp6Var3.a : null, yp6Var);
            }
        }
        bufferedReader.close();
    }

    public static synchronized yja E() {
        yja yjaVar;
        synchronized (yja.class) {
            yjaVar = f;
            if (yjaVar == null) {
                yjaVar = new yja((byte) 0);
                f = yjaVar;
            }
        }
        return yjaVar;
    }

    public static boolean O() {
        return pk7.e1().getBoolean("voice_field_save_text", true);
    }

    public static void Z(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static void f(String str, String str2, HashMap hashMap) {
        zp6 zp6Var = new zp6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = xu2.l(1, 1, trim3);
                    }
                    zp6Var.b.put(trim2, trim3);
                } else {
                    zp6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), zp6Var);
    }

    public final float A() {
        n7 n7Var = ((q1d) this.e).b0;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    @Override
    public final boolean B() {
        byte b = this.a;
        return false;
    }

    public final boolean C(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        q1d q1dVar = (q1d) this.e;
        if (q1dVar.O != null) {
            ChatActivityEnterView chatActivityEnterView = q1dVar.b.a;
            oya oyaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (oyaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                oyaVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > bm.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - bm.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - bm.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= bm.M(80.0f)) {
                        return false;
                    }
                }
                q1dVar.O.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    public final List D() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    public final float F() {
        float f2;
        zv1 zv1Var = ((q1d) this.e).b.a.E3;
        if (zv1Var != null) {
            if (zv1Var.V8 != null) {
                return zv1Var.f9 * 0.2f;
            }
            float f3 = zv1Var.b9;
            if (zv1Var.d9 != null) {
                f2 = zv1Var.e9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final float G() {
        ty1 ty1Var = ((q1d) this.e).b.a.F0;
        if (ty1Var != null) {
            return ty1Var.getTextSize();
        }
        return bm.M(18.0f);
    }

    public final boolean H(Context context) {
        boolean z;
        if (((Boolean) this.d) == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            this.d = Boolean.valueOf(z);
        }
        if (!((Boolean) this.c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.d).booleanValue();
    }

    public final boolean I() {
        zv1 zv1Var = ((q1d) this.e).b.a.E3;
        if (zv1Var != null && zv1Var.z()) {
            return false;
        }
        return true;
    }

    public final boolean J() {
        if (DictationAsr.a0() && DictationAsr.c0().length > 0) {
            return true;
        }
        return false;
    }

    public final boolean K(Context context) {
        boolean z;
        Boolean bool = (Boolean) this.c;
        if (bool == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z = true;
            } else {
                z = false;
            }
            bool = Boolean.valueOf(z);
            this.c = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final void L(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = tcd.A0.matcher(trim);
                int i2 = 0;
                while (true) {
                    if (!matcher.find()) {
                        break;
                    } else if (matcher.group(0).indexOf(48) == 40) {
                        i2++;
                    } else {
                        i2--;
                        if (i2 == 0) {
                            L(i, trim.substring(1, matcher.start()), hashMap);
                            trim = trim.substring(matcher.end()).trim();
                            if (TextUtils.isEmpty(trim)) {
                                return;
                            }
                        }
                    }
                }
                if (i2 != 0) {
                    throw new Exception(o40.j("Premature end of parens in ", trim));
                }
            }
            int i3 = 0;
            while (true) {
                String[] strArr = (String[]) this.e;
                if (i3 < strArr.length) {
                    String str2 = strArr[i3];
                    Locale locale = Locale.US;
                    Matcher matcher2 = Pattern.compile("(?x)([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\[([^\\]]+?)\\])?\\s*" + Pattern.quote(str2) + "(.*)$").matcher(trim);
                    if (!matcher2.find()) {
                        i3++;
                    } else {
                        L(i - 1, matcher2.group(3), hashMap);
                        String group = matcher2.group(2);
                        if (!TextUtils.isEmpty(group)) {
                            L(i, group, hashMap);
                            return;
                        } else {
                            hashMap.put(matcher2.group(1), "");
                            return;
                        }
                    }
                } else {
                    try {
                        Integer.parseInt(trim);
                        return;
                    } catch (Exception unused) {
                        Locale locale2 = Locale.US;
                        if (!Pattern.compile("(?!if|return|true|false)([a-zA-Z_$][a-zA-Z_$0-9]*)$").matcher(trim).find()) {
                            if (trim.charAt(0) != '\"' || trim.charAt(trim.length() - 1) != '\"') {
                                try {
                                    new JSONObject(trim).toString();
                                    return;
                                } catch (Exception unused2) {
                                    Locale locale3 = Locale.US;
                                    Matcher matcher3 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                                    if (matcher3.find()) {
                                        matcher3.group(1);
                                        L(i - 1, matcher3.group(2), hashMap);
                                        return;
                                    }
                                    Matcher matcher4 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\.([^(]+)|\\[([^]]+)\\])\\s*(?:\\(+([^()]*)\\))?$").matcher(trim);
                                    if (matcher4.find()) {
                                        String group2 = matcher4.group(1);
                                        String group3 = matcher4.group(2);
                                        String group4 = matcher4.group(3);
                                        if (TextUtils.isEmpty(group3)) {
                                            group3 = group4;
                                        }
                                        group3.replace("\"", "");
                                        String group5 = matcher4.group(4);
                                        if (hashMap.get(group2) == null) {
                                            ArrayList arrayList = (ArrayList) this.c;
                                            Matcher matcher5 = Pattern.compile("(?:var\\s+)?" + Pattern.quote(group2) + "\\s*=\\s*\\{\\s*(((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+')\\s*:\\s*function\\(.*?\\)\\s*\\{.*?\\}(?:,\\s*)?)*)\\}\\s*;").matcher((String) this.b);
                                            String str3 = null;
                                            while (true) {
                                                if (!matcher5.find()) {
                                                    break;
                                                }
                                                String group6 = matcher5.group();
                                                String group7 = matcher5.group(2);
                                                if (TextUtils.isEmpty(group7)) {
                                                    str3 = group7;
                                                } else {
                                                    if (!arrayList.contains(group6)) {
                                                        arrayList.add(matcher5.group());
                                                    }
                                                    str3 = group7;
                                                }
                                            }
                                            Matcher matcher6 = Pattern.compile("((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+'))\\s*:\\s*function\\(([a-z,]+)\\)\\{([^}]+)\\}").matcher(str3);
                                            while (matcher6.find()) {
                                                j(matcher6.group(3), matcher6.group(2).split(","));
                                            }
                                        }
                                        if (group5 != null) {
                                            if (trim.charAt(trim.length() - 1) == ')') {
                                                if (group5.length() != 0) {
                                                    for (String str4 : group5.split(",")) {
                                                        L(i, str4, hashMap);
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            throw new Exception("last char not ')'");
                                        }
                                        return;
                                    }
                                    Matcher matcher7 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                                    if (matcher7.find()) {
                                        hashMap.get(matcher7.group(1));
                                        L(i - 1, matcher7.group(2), hashMap);
                                        return;
                                    }
                                    int i4 = 0;
                                    while (true) {
                                        String[] strArr2 = (String[]) this.d;
                                        if (i4 < strArr2.length) {
                                            String str5 = strArr2[i4];
                                            Locale locale4 = Locale.US;
                                            Matcher matcher8 = Pattern.compile("(.+?)" + Pattern.quote(str5) + "(.+)").matcher(trim);
                                            if (matcher8.find()) {
                                                boolean[] zArr = new boolean[1];
                                                int i5 = i - 1;
                                                M(matcher8.group(1), hashMap, zArr, i5);
                                                if (!zArr[0]) {
                                                    M(matcher8.group(2), hashMap, zArr, i5);
                                                    if (zArr[0]) {
                                                        throw new Exception(ho4.q("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(ho4.q("Premature left-side return of ", str5, " in ", trim));
                                                }
                                            }
                                            i4++;
                                        } else {
                                            Locale locale5 = Locale.US;
                                            Matcher matcher9 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                            if (matcher9.find()) {
                                                t(matcher9.group(1));
                                            }
                                            throw new Exception("Unsupported JS expression ".concat(trim));
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void M(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i >= 0) {
            zArr[0] = false;
            String trim = str.trim();
            Matcher matcher = tcd.y0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = tcd.z0.matcher(trim);
                if (matcher2.find()) {
                    trim = trim.substring(matcher2.group(0).length());
                    zArr[0] = true;
                }
            }
            L(i, trim, hashMap);
            return;
        }
        throw new Exception("recursion limit reached");
    }

    public final boolean N() {
        zv1 zv1Var = ((q1d) this.e).b.a.E3;
        if (zv1Var != null) {
            if (zv1Var.k9 == null) {
                Dialog visibleDialog = zv1Var.getVisibleDialog();
                if (visibleDialog != null && visibleDialog.isShowing()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void P(uu4 uu4Var) {
        et4 et4Var = uu4Var.c;
        String str = et4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(et4Var.e, uu4Var);
        if (hu4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + et4Var);
        }
    }

    public final void Q(uu4 uu4Var) {
        HashMap hashMap = (HashMap) this.c;
        et4 et4Var = uu4Var.c;
        if (et4Var.T) {
            ((ku4) this.e).f(et4Var);
        }
        if (hashMap.get(et4Var.e) == uu4Var && ((uu4) hashMap.put(et4Var.e, null)) != null && hu4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + et4Var);
        }
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.e).values()) {
            r(jArr, uptimeMillis);
        }
        this.e = new LinkedHashMap();
    }

    public final void U(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((q1d) this.e).b.a;
        if (Math.abs(chatActivityEnterView.e6 - f2) >= 0.002f) {
            chatActivityEnterView.e6 = f2;
            if (chatActivityEnterView.D2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.D2.setAlpha(chatActivityEnterView.g6 * chatActivityEnterView.e6);
            }
        }
    }

    public final void V(float f2, float f3) {
        boolean z;
        h1d h1dVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        q1d q1dVar = (q1d) this.e;
        c cVar = q1dVar.b;
        h1d h1dVar2 = q1dVar.O;
        if (h1dVar2 != null && !h1dVar2.Q) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (h1dVar = q1dVar.O) != null && (q1dVar.c != 0 || z)) {
            h1dVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void W(float f2) {
        q1d q1dVar = (q1d) this.e;
        n7 n7Var = q1dVar.b0;
        if (n7Var != null && Math.abs(n7Var.getAlpha() - f2) > 0.002f) {
            q1dVar.b0.setAlpha(f2);
        }
    }

    public final void X(float f2, float f3, float f4, float f5) {
        q1d q1dVar = (q1d) this.e;
        int[] iArr = q1dVar.i0;
        int[] iArr2 = q1dVar.h0;
        n7 n7Var = q1dVar.b0;
        if (n7Var != null && q1dVar.O != null) {
            int max = Math.max(1, Math.round(f4 - f2));
            int max2 = Math.max(1, Math.round(f5 - f3));
            ViewGroup.LayoutParams layoutParams = n7Var.getLayoutParams();
            if (layoutParams != null && (layoutParams.width != max || layoutParams.height != max2)) {
                layoutParams.width = max;
                layoutParams.height = max2;
                n7Var.setLayoutParams(layoutParams);
            }
            Rect clipBounds = n7Var.getClipBounds();
            if (clipBounds == null || clipBounds.width() != max || clipBounds.height() != max2 || clipBounds.left != 0 || clipBounds.top != 0) {
                n7Var.setClipBounds(new Rect(0, 0, max, max2));
            }
            q1dVar.O.getLocationInWindow(iArr2);
            n7Var.getLocationInWindow(iArr);
            float translationX = iArr[0] - n7Var.getTranslationX();
            float translationY = iArr[1] - n7Var.getTranslationY();
            n7Var.setTranslationX((iArr2[0] + f2) - translationX);
            n7Var.setTranslationY((iArr2[1] + f3) - translationY);
        }
    }

    public final HashMap Y(BufferedReader bufferedReader) {
        String str;
        StringBuilder sb;
        HashMap hashMap = new HashMap();
        loop0: while (true) {
            str = null;
            sb = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break loop0;
                }
                long[] jArr = (long[]) this.e;
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                String trim = readLine.trim();
                if (trim.isEmpty()) {
                    break loop0;
                } else if (str != null && sb != null) {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                } else {
                    int indexOf = trim.indexOf(58);
                    if (indexOf >= 0) {
                        String trim2 = trim.substring(0, indexOf).trim();
                        String trim3 = trim.substring(indexOf + 1).trim();
                        if (trim3.endsWith(";")) {
                            sb = ho4.r(trim3);
                            str = trim2;
                        } else {
                            f(trim2, trim3, hashMap);
                        }
                    }
                }
            }
            f(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            f(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    public final void a(zw7 zw7Var) {
        ((ArrayList) this.c).add(zw7Var);
    }

    public final java.lang.Object a0(defpackage.oz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yja.a0(oz2):java.lang.Object");
    }

    @Override
    public final void b(android.view.View r14, defpackage.vf9 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yja.b(android.view.View, vf9, boolean, boolean):void");
    }

    public final gi0 b0(List list) {
        gi0 gi0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList h2 = h(list);
        if (h2.size() < 2) {
            return (gi0) t4f.a(h2, null);
        }
        Collections.sort(h2, new wa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((gi0) h2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= h2.size()) {
                break;
            }
            gi0 gi0Var2 = (gi0) h2.get(i3);
            if (i2 != gi0Var2.c) {
                if (arrayList.size() == 1) {
                    return (gi0) h2.get(0);
                }
            } else {
                arrayList.add(new Pair(gi0Var2.b, Integer.valueOf(gi0Var2.d)));
                i3++;
            }
        }
        gi0 gi0Var3 = (gi0) hashMap.get(arrayList);
        if (gi0Var3 == null) {
            List subList = h2.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((gi0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.e).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    gi0Var = (gi0) subList.get(i);
                    i6 += gi0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    gi0Var = (gi0) t4f.b(subList);
                    break;
                }
            }
            hashMap.put(arrayList, gi0Var);
            return gi0Var;
        }
        return gi0Var3;
    }

    @Override
    public final boolean c() {
        byte b = this.a;
        return true;
    }

    public final Bundle c0(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    public final Object clone() {
        switch (this.a) {
            case 11:
                yja yjaVar = new yja((byte) 11);
                yjaVar.c = new ArrayList((ArrayList) this.c);
                yjaVar.d = new ArrayList((ArrayList) this.d);
                yjaVar.b = (String) this.b;
                yjaVar.e = (String) this.e;
                return yjaVar;
            default:
                return super.clone();
        }
    }

    @Override
    public final void d() {
        bm.h3(new cm9((zv1) this.b, (Activity) this.c, (k0c) this.d, (fc7) this.e, (byte) 2), 200L);
    }

    public final void e(et4 et4Var) {
        if (!((ArrayList) this.b).contains(et4Var)) {
            synchronized (((ArrayList) this.b)) {
                ((ArrayList) this.b).add(et4Var);
            }
            et4Var.w = true;
            return;
        }
        nm4.i(et4Var, "Fragment already added: ");
    }

    @Override
    public final void g() {
        bm.h3(new kn1((zv1) this.b, (fc7) this.e, (byte) 8), 200L);
    }

    @Override
    public final Object mo8get() {
        return new xcd((Executor) ((w79) this.b).mo8get(), (w2a) ((w79) this.c).mo8get(), (ue3) ((on9) this.d).mo8get(), (w2a) ((w79) this.e).mo8get());
    }

    public final ArrayList h(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        Z(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        Z(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            gi0 gi0Var = (gi0) list.get(i);
            if (!hashMap.containsKey(gi0Var.b) && !hashMap2.containsKey(Integer.valueOf(gi0Var.c))) {
                arrayList.add(gi0Var);
            }
        }
        return arrayList;
    }

    public final a50 i() {
        f77 f77Var;
        boolean z;
        if (!((y4c) this.d).p() && (f77Var = (f77) this.e) != null) {
            if (((y4c) this.d).b(f77Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            vaf.f(z);
        }
        return new a50(this);
    }

    public final void j(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            M(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    public final boolean k() {
        ChatActivityEnterView chatActivityEnterView = ((q1d) this.e).b.a;
        if (!chatActivityEnterView.P && !qi3.B(chatActivityEnterView.F3)) {
            return true;
        }
        return false;
    }

    @Override
    public final void l() {
        zv1 zv1Var = (zv1) this.b;
        zv1Var.showDialog(new lv8((e) zv1Var, 3, true));
    }

    public final qm0 m(h1d h1dVar) {
        qm0 qm0Var;
        im0 im0Var;
        ChatActivityEnterView chatActivityEnterView = ((q1d) this.e).b.a;
        int i = ChatActivityEnterView.V7;
        zb2 G0 = chatActivityEnterView.G0();
        sm0 sm0Var = chatActivityEnterView.K1;
        if (sm0Var != null && G0 != null && (qm0Var = G0.r) != null && (im0Var = qm0Var.w) != null) {
            return sm0Var.c(h1dVar, im0Var, false);
        }
        return null;
    }

    public final java.lang.Object n(defpackage.oz2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yja.n(oz2):java.lang.Object");
    }

    @Override
    public final boolean p() {
        byte b = this.a;
        return false;
    }

    public final void r(long[] jArr, long j) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.c).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((te) this.d).b;
                TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-j3));
                if (M0 != null && !M0.min) {
                    j2 = M0.access_hash;
                } else {
                    j2 = 0;
                }
                ee4 ee4Var = new ee4(j3, j2, i, "list_view", null, "chat_list", null, be4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                ee4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = be4.i(i2);
                if (i3 != null) {
                    be4.e.postRunnable(new ud4(i3, ee4Var, (byte) 0));
                }
            }
        }
    }

    public final void s(kx7 kx7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                zw7 zw7Var = (zw7) obj;
                IconCompat a = zw7Var.a();
                boolean z = zw7Var.d;
                Bundle bundle2 = zw7Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = e4f.a(a, null);
                }
                Notification.Action.Builder a2 = vx7.a(icon, zw7Var.h, zw7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    wx7.a(a2, z);
                }
                if (i2 >= 31) {
                    xx7.a(a2, false);
                }
                ux7.a(a2, bundle3);
                qk9[] qk9VarArr = zw7Var.c;
                if (qk9VarArr != null) {
                    for (RemoteInput remoteInput : qk9.a(qk9VarArr)) {
                        ux7.b(a2, remoteInput);
                    }
                }
                arrayList.add(ux7.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.d).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.d;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.b;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = kx7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            kx7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final String t(String str) {
        ArrayList arrayList = (ArrayList) this.c;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.b);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                j(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            zf4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return ((gm3) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final et4 u(String str) {
        uu4 uu4Var = (uu4) ((HashMap) this.c).get(str);
        if (uu4Var != null) {
            return uu4Var.c;
        }
        return null;
    }

    public final et4 v(String str) {
        for (uu4 uu4Var : ((HashMap) this.c).values()) {
            if (uu4Var != null) {
                et4 et4Var = uu4Var.c;
                if (!str.equals(et4Var.e)) {
                    et4Var = et4Var.M.c.v(str);
                }
                if (et4Var != null) {
                    return et4Var;
                }
            }
        }
        return null;
    }

    @Override
    public final void w(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final ArrayList x() {
        ArrayList arrayList = new ArrayList();
        for (uu4 uu4Var : ((HashMap) this.c).values()) {
            if (uu4Var != null) {
                arrayList.add(uu4Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void y() {
        byte b = this.a;
    }

    public final ArrayList z() {
        ArrayList arrayList = new ArrayList();
        for (uu4 uu4Var : ((HashMap) this.c).values()) {
            if (uu4Var != null) {
                arrayList.add(uu4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    private final void S() {
    }

    private final void T() {
    }

    public yja(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public yja(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public yja(i03 i03Var, bb3 bb3Var, rj1 rj1Var) {
        this.a = (byte) 15;
        this.b = i03Var;
        this.c = rj1Var;
        this.d = aae.a(Integer.MAX_VALUE, null, 6);
        this.e = new mnd((byte) 7);
        f26 f26Var = (f26) i03Var.c().get(nm5.c);
        if (f26Var != null) {
            f26Var.invokeOnCompletion(new tq7(bb3Var, this, (byte) 1));
        }
    }

    public yja(byte b, boolean z) {
        this.a = b;
    }

    public yja(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public yja(x93 x93Var, da3 da3Var, q88 q88Var) {
        this.a = (byte) 12;
        this.c = x93Var;
        this.d = da3Var;
        this.e = q88Var;
    }

    public yja(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 6:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                return;
            case 9:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 11:
                this.c = new ArrayList();
                this.d = new ArrayList();
                return;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                return;
        }
    }

    public yja(String str) {
        this.a = (byte) 19;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public yja(is4 is4Var) {
        this.a = (byte) 2;
        this.b = is4Var;
        this.c = null;
        this.d = y4c.a;
        this.e = null;
    }

    public yja(gk9 gk9Var, sr7 sr7Var, xq4 xq4Var, sr7 sr7Var2) {
        Object obj;
        this.a = (byte) 10;
        if (gk9Var != null) {
            obj = lv5.q(gk9Var);
        } else {
            jv5 jv5Var = lv5.b;
            obj = gk9.e;
        }
        this.b = obj;
        this.c = sr7Var;
        this.d = xq4Var;
        this.e = sr7Var2;
    }

    public yja(xu3 xu3Var, HashSet hashSet, te teVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = xu3Var;
        this.c = hashSet;
        this.d = teVar;
    }

    public yja(eb3 eb3Var, List list) {
        this.a = (byte) 4;
        this.e = eb3Var;
        this.b = new or7();
        this.c = uce.a();
        this.d = co2.k(list);
    }

    public yja(q1d q1dVar, ViewGroup viewGroup) {
        this.a = (byte) 18;
        this.e = q1dVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void o(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
