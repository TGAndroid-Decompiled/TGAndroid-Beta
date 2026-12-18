package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Inflater;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class zpa implements s18, ywb, kr9, uc9 {
    public static zpa f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public zpa(File file) {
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
        hashMap.putAll(X(bufferedReader));
        ru6 ru6Var = (ru6) hashMap.get("content-type");
        if (ru6Var == null) {
            str = null;
        } else {
            str = (String) ru6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            qu6 qu6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (qu6Var != null) {
                        qu6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(qu6Var);
                        ru6 ru6Var2 = (ru6) qu6Var.a.get("content-location");
                        if (ru6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = ru6Var2.a;
                        }
                        hashMap2.put(str2, qu6Var);
                    }
                    qu6Var = new qu6();
                    qu6Var.b = (File) this.b;
                    qu6Var.a.putAll(X(bufferedReader));
                    qu6Var.c = jArr[0];
                }
            }
            if (qu6Var != null && qu6Var.c != 0 && qu6Var.d != 0) {
                arrayList.add(qu6Var);
                ru6 ru6Var3 = (ru6) qu6Var.a.get("content-location");
                hashMap2.put(ru6Var3 != null ? ru6Var3.a : null, qu6Var);
            }
        }
        bufferedReader.close();
    }

    public static synchronized zpa B() {
        zpa zpaVar;
        synchronized (zpa.class) {
            zpaVar = f;
            if (zpaVar == null) {
                zpaVar = new zpa((byte) 0);
                f = zpaVar;
            }
        }
        return zpaVar;
    }

    public static boolean M() {
        return ep7.e1().getBoolean("voice_field_save_text", true);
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

    public static void g(String str, String str2, HashMap hashMap) {
        ru6 ru6Var = new ru6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = xv2.n(1, 1, trim3);
                    }
                    ru6Var.b.put(trim2, trim3);
                } else {
                    ru6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), ru6Var);
    }

    public final List A() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    public final float C() {
        float f2;
        zw1 zw1Var = ((s8d) this.e).b.a.H3;
        if (zw1Var != null) {
            if (zw1Var.X8 != null) {
                return zw1Var.h9 * 0.2f;
            }
            float f3 = zw1Var.d9;
            if (zw1Var.f9 != null) {
                f2 = zw1Var.g9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final float D() {
        yz1 yz1Var = ((s8d) this.e).b.a.I0;
        if (yz1Var != null) {
            return yz1Var.getTextSize();
        }
        return cm.M(18.0f);
    }

    public final boolean E(Context context) {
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

    public final boolean F() {
        zw1 zw1Var = ((s8d) this.e).b.a.H3;
        if (zw1Var != null && zw1Var.B()) {
            return false;
        }
        return true;
    }

    public final boolean G() {
        if (DictationAsr.Q() && DictationAsr.S().length > 0) {
            return true;
        }
        return false;
    }

    public final boolean H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpa.H():boolean");
    }

    public final boolean I(Context context) {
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

    public final void J(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = vjd.D0.matcher(trim);
                int i2 = 0;
                while (true) {
                    if (!matcher.find()) {
                        break;
                    } else if (matcher.group(0).indexOf(48) == 40) {
                        i2++;
                    } else {
                        i2--;
                        if (i2 == 0) {
                            J(i, trim.substring(1, matcher.start()), hashMap);
                            trim = trim.substring(matcher.end()).trim();
                            if (TextUtils.isEmpty(trim)) {
                                return;
                            }
                        }
                    }
                }
                if (i2 != 0) {
                    throw new Exception(y40.i("Premature end of parens in ", trim));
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
                        J(i - 1, matcher2.group(3), hashMap);
                        String group = matcher2.group(2);
                        if (!TextUtils.isEmpty(group)) {
                            J(i, group, hashMap);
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
                                        J(i - 1, matcher3.group(2), hashMap);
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
                                                        J(i, str4, hashMap);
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
                                        J(i - 1, matcher7.group(2), hashMap);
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
                                                K(matcher8.group(1), hashMap, zArr, i5);
                                                if (!zArr[0]) {
                                                    K(matcher8.group(2), hashMap, zArr, i5);
                                                    if (zArr[0]) {
                                                        throw new Exception(ny6.n("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(ny6.n("Premature left-side return of ", str5, " in ", trim));
                                                }
                                            }
                                            i4++;
                                        } else {
                                            Locale locale5 = Locale.US;
                                            Matcher matcher9 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                            if (matcher9.find()) {
                                                s(matcher9.group(1));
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

    public final void K(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i >= 0) {
            zArr[0] = false;
            String trim = str.trim();
            Matcher matcher = vjd.B0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = vjd.C0.matcher(trim);
                if (matcher2.find()) {
                    trim = trim.substring(matcher2.group(0).length());
                    zArr[0] = true;
                }
            }
            J(i, trim, hashMap);
            return;
        }
        throw new Exception("recursion limit reached");
    }

    public final boolean L() {
        zw1 zw1Var = ((s8d) this.e).b.a.H3;
        if (zw1Var != null) {
            if (zw1Var.m9 == null) {
                Dialog visibleDialog = zw1Var.getVisibleDialog();
                if (visibleDialog != null && visibleDialog.isShowing()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void N(qy4 qy4Var) {
        ax4 ax4Var = qy4Var.c;
        String str = ax4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(ax4Var.e, qy4Var);
        if (dy4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + ax4Var);
        }
    }

    public final void O(qy4 qy4Var) {
        HashMap hashMap = (HashMap) this.c;
        ax4 ax4Var = qy4Var.c;
        if (ax4Var.W) {
            ((gy4) this.e).f(ax4Var);
        }
        if (hashMap.get(ax4Var.e) == qy4Var && ((qy4) hashMap.put(ax4Var.e, null)) != null && dy4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + ax4Var);
        }
    }

    public final void P() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.e).values()) {
            p(uptimeMillis, jArr);
        }
        this.e = new LinkedHashMap();
    }

    public final boolean Q(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(v(i9Var), new le7((Context) this.c, (ayb) menuItem));
    }

    public final boolean R(i9 i9Var, de7 de7Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        vxb v = v(i9Var);
        j3b j3bVar = (j3b) this.e;
        Menu menu = (Menu) j3bVar.get(de7Var);
        if (menu == null) {
            menu = new bf7((Context) this.c, de7Var);
            j3bVar.put(de7Var, menu);
        }
        return callback.onCreateActionMode(v, menu);
    }

    public final void S(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((s8d) this.e).b.a;
        if (Math.abs(chatActivityEnterView.h6 - f2) >= 0.002f) {
            chatActivityEnterView.h6 = f2;
            if (chatActivityEnterView.G2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.G2.setAlpha(chatActivityEnterView.j6 * chatActivityEnterView.h6);
            }
        }
    }

    public final void T(float f2, float f3) {
        boolean z;
        j8d j8dVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        s8d s8dVar = (s8d) this.e;
        c cVar = s8dVar.b;
        j8d j8dVar2 = s8dVar.R;
        if (j8dVar2 != null && !j8dVar2.T) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (j8dVar = s8dVar.R) != null && (s8dVar.c != 0 || z)) {
            j8dVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void U(float f2) {
        s8d s8dVar = (s8d) this.e;
        n7 n7Var = s8dVar.e0;
        if (n7Var != null && Math.abs(n7Var.getAlpha() - f2) > 0.002f) {
            s8dVar.e0.setAlpha(f2);
        }
    }

    public final void V(float f2, float f3, float f4, float f5) {
        s8d s8dVar = (s8d) this.e;
        int[] iArr = s8dVar.l0;
        int[] iArr2 = s8dVar.k0;
        n7 n7Var = s8dVar.e0;
        if (n7Var != null && s8dVar.R != null) {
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
            s8dVar.R.getLocationInWindow(iArr2);
            n7Var.getLocationInWindow(iArr);
            float translationX = iArr[0] - n7Var.getTranslationX();
            float translationY = iArr[1] - n7Var.getTranslationY();
            n7Var.setTranslationX((iArr2[0] + f2) - translationX);
            n7Var.setTranslationY((iArr2[1] + f3) - translationY);
        }
    }

    public final xu3 W(String str) {
        if (str != null) {
            bv3 bv3Var = new bv3((ArrayList) this.b, (b16) this.d, (ArrayList) this.c);
            int i = 0;
            while (true) {
                int length = str.length();
                int i2 = i;
                while (true) {
                    if (i2 < length) {
                        char charAt = str.charAt(i2);
                        if (charAt == '\n' || charAt == '\r') {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 == -1) {
                    break;
                }
                bv3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                bv3Var.i(str.substring(i));
            }
            bv3Var.f(bv3Var.n);
            a16 l = bv3Var.j.l(new bb4(bv3Var.k, bv3Var.m, (byte) 9));
            for (x1 x1Var : bv3Var.o) {
                x1Var.g(l);
            }
            xu3 xu3Var = (xu3) bv3Var.l.b;
            Iterator it = ((ArrayList) this.e).iterator();
            if (!it.hasNext()) {
                return xu3Var;
            }
            throw ny6.j(it);
        }
        ild.c("input must not be null");
        return null;
    }

    public final HashMap X(BufferedReader bufferedReader) {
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
                            sb = nk4.s(trim3);
                            str = trim2;
                        } else {
                            g(trim2, trim3, hashMap);
                        }
                    }
                }
            }
            g(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            g(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    public final void Y(int i, j9a j9aVar) {
        boolean z;
        SparseArray sparseArray = (SparseArray) this.c;
        String str = ovc.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        nif.p("Exactly one SampleExporter can be added for each track type.", !z);
        sparseArray.put(i, j9aVar);
    }

    @Override
    public final void a() {
        dw7 dw7Var = (dw7) this.d;
        if (((r18) this.c) == null) {
            return;
        }
        zpa zpaVar = (zpa) this.e;
        if (zpaVar != null) {
            zpaVar.a();
            this.e = null;
        }
        int i = dw7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            v18 v18Var = (v18) this.b;
            r18 r18Var = (r18) this.c;
            if (i2 >= 0 && i2 < dw7Var.b) {
                v18Var.n(r18Var, dw7Var.a[i2]);
            } else {
                nn6.h(dw7Var.b - 1, le9.m(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        dw7Var.b = 0;
        this.b = null;
        this.c = null;
    }

    public final java.lang.Object a0(defpackage.w03 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpa.a0(w03):java.lang.Object");
    }

    @Override
    public final void b() {
        cm.g3(new fr9((e) this.b, (Context) this.c, (f6c) this.d, (ay9) this.e, (byte) 2), 200L);
    }

    public final si0 b0(List list) {
        si0 si0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList h2 = h(list);
        if (h2.size() < 2) {
            return (si0) kcf.b(h2, null);
        }
        Collections.sort(h2, new wa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((si0) h2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= h2.size()) {
                break;
            }
            si0 si0Var2 = (si0) h2.get(i3);
            if (i2 != si0Var2.c) {
                if (arrayList.size() == 1) {
                    return (si0) h2.get(0);
                }
            } else {
                arrayList.add(new Pair(si0Var2.b, Integer.valueOf(si0Var2.d)));
                i3++;
            }
        }
        si0 si0Var3 = (si0) hashMap.get(arrayList);
        if (si0Var3 == null) {
            List subList = h2.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((si0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.e).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    si0Var = (si0) subList.get(i);
                    i6 += si0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    si0Var = (si0) kcf.c(subList);
                    break;
                }
            }
            hashMap.put(arrayList, si0Var);
            return si0Var;
        }
        return si0Var3;
    }

    public final zpa c(int i) {
        if (((r18) this.c) == null) {
            return this;
        }
        dw7 dw7Var = (dw7) this.d;
        int i2 = dw7Var.b + 1;
        int[] iArr = dw7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            dw7Var.a = iArr;
        }
        int i3 = dw7Var.b;
        iArr[i3] = i;
        dw7Var.b = i3 + 1;
        ((v18) this.b).a((r18) this.c, i);
        return this;
    }

    public final synchronized void c0(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.b;
        if (countDownLatch != null && ((ArrayList) this.c) != null) {
            if (((Exception) this.e) == null) {
                this.e = exc;
            }
            countDownLatch.countDown();
        } else {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
    }

    public final void d(ax4 ax4Var) {
        if (!((ArrayList) this.b).contains(ax4Var)) {
            synchronized (((ArrayList) this.b)) {
                ((ArrayList) this.b).add(ax4Var);
            }
            ax4Var.w = true;
            return;
        }
        cq4.g(ax4Var, "Fragment already added: ");
    }

    public final Bundle d0(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    @Override
    public final void e() {
        cm.g3(new of9((e) this.b, (ay9) this.e, (byte) 16), 200L);
    }

    public final synchronized void e0(n5b n5bVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.b) != null && (arrayList = (ArrayList) this.c) != null) {
            if (((Socket) this.d) == null) {
                this.d = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    n5b n5bVar2 = (n5b) obj;
                    if (n5bVar2 != n5bVar) {
                        n5bVar2.a(new InterruptedException());
                        n5bVar2.interrupt();
                    }
                }
            } else {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
            ((CountDownLatch) this.b).countDown();
        } else {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
    }

    public final zpa f(int i) {
        if (((r18) this.c) == null) {
            return this;
        }
        zpa zpaVar = (zpa) this.e;
        if (zpaVar == null) {
            zpaVar = new zpa(v18.e(), (r18) this.c);
            this.e = zpaVar;
        }
        zpaVar.c(i);
        return this;
    }

    @Override
    public final Object mo4get() {
        return new zjd((Executor) ((uc9) this.b).mo4get(), (p8a) ((uc9) this.c).mo4get(), (re3) ((e29) this.d).mo4get(), (p8a) ((uc9) this.e).mo4get(), (byte) 20);
    }

    public final ArrayList h(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        Z(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        Z(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            si0 si0Var = (si0) list.get(i);
            if (!hashMap.containsKey(si0Var.b) && !hashMap2.containsKey(Integer.valueOf(si0Var.c))) {
                arrayList.add(si0Var);
            }
        }
        return arrayList;
    }

    public final l50 i() {
        sb7 sb7Var;
        boolean z;
        if (!((uac) this.d).p() && (sb7Var = (sb7) this.e) != null) {
            if (((uac) this.d).b(sb7Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            nif.f(z);
        }
        return new l50(this);
    }

    public final void j(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            K(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    @Override
    public final owb k(int i, int i2, byte[] bArr) {
        return le9.a(this, bArr, i2);
    }

    public final boolean l() {
        ChatActivityEnterView chatActivityEnterView = ((s8d) this.e).b.a;
        if (!chatActivityEnterView.S && !gl3.B(chatActivityEnterView.I3)) {
            return true;
        }
        return false;
    }

    public final hn0 m(j8d j8dVar) {
        hn0 hn0Var;
        zm0 zm0Var;
        ChatActivityEnterView chatActivityEnterView = ((s8d) this.e).b.a;
        float f2 = ChatActivityEnterView.j9;
        dd2 H0 = chatActivityEnterView.H0();
        jn0 jn0Var = chatActivityEnterView.N1;
        if (jn0Var != null && H0 != null && (hn0Var = H0.r) != null && (zm0Var = hn0Var.w) != null) {
            return jn0Var.c(j8dVar, zm0Var, false);
        }
        return null;
    }

    public final java.lang.Object n(defpackage.w03 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpa.n(w03):java.lang.Object");
    }

    @Override
    public final void o() {
        e eVar = (e) this.b;
        eVar.showDialog(new m09(eVar, 3, true));
    }

    public final void p(long j, long[] jArr) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.c).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((ue) this.d).b;
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-j3));
                if (M0 != null && !M0.min) {
                    j2 = M0.access_hash;
                } else {
                    j2 = 0;
                }
                th4 th4Var = new th4(j3, j2, i, "list_view", null, "chat_list", null, qh4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                th4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = qh4.i(i2);
                if (i3 != null) {
                    qh4.e.postRunnable(new kh4(i3, th4Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void q(byte[] bArr, int i, int i2, xwb xwbVar, kx2 kx2Var) {
        k83 k83Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        nm8 nm8Var = (nm8) this.d;
        int[] iArr = nm8Var.b;
        jd8 jd8Var = nm8Var.a;
        jd8 jd8Var2 = (jd8) this.c;
        jd8 jd8Var3 = (jd8) this.b;
        jd8Var3.L(i + i2, bArr);
        jd8Var3.N(i);
        Inflater inflater = (Inflater) this.e;
        if (inflater == null) {
            inflater = new Inflater();
            this.e = inflater;
        }
        if (ovc.V(jd8Var3, jd8Var2, inflater)) {
            jd8Var3.L(jd8Var2.c, jd8Var2.a);
        }
        int i8 = 0;
        nm8Var.d = 0;
        nm8Var.e = 0;
        nm8Var.f = 0;
        nm8Var.g = 0;
        nm8Var.h = 0;
        nm8Var.i = 0;
        jd8Var.K(0);
        nm8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (jd8Var3.a() >= 3) {
            int i9 = jd8Var3.c;
            int A2 = jd8Var3.A();
            int H = jd8Var3.H();
            int i10 = jd8Var3.b + H;
            if (i10 > i9) {
                jd8Var3.N(i9);
                i3 = i8;
                k83Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                jd8Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = jd8Var3.A();
                                    char c2 = c;
                                    double A4 = jd8Var3.A();
                                    double A5 = jd8Var3.A() - 128;
                                    double A6 = jd8Var3.A() - 128;
                                    iArr[A3] = (jd8Var3.A() << 24) | (ovc.j((int) ((1.402d * A5) + A4), 0, 255) << 16) | (ovc.j((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | ovc.j((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    nm8Var = nm8Var;
                                }
                                nm8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                jd8Var3.O(3);
                                if ((jd8Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = jd8Var3.D()) >= 4) {
                                        nm8Var.h = jd8Var3.H();
                                        nm8Var.i = jd8Var3.H();
                                        jd8Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = jd8Var.b;
                                int i15 = jd8Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    jd8Var3.k(i14, min, jd8Var.a);
                                    jd8Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                nm8Var.d = jd8Var3.H();
                                nm8Var.e = jd8Var3.H();
                                jd8Var3.O(11);
                                nm8Var.f = jd8Var3.H();
                                nm8Var.g = jd8Var3.H();
                                break;
                            }
                            break;
                    }
                    k83Var = null;
                    i3 = 0;
                } else {
                    if (nm8Var.d != 0 && nm8Var.e != 0 && nm8Var.h != 0 && nm8Var.i != 0 && (i4 = jd8Var.c) != 0 && jd8Var.b == i4 && nm8Var.c) {
                        jd8Var.N(0);
                        int i16 = nm8Var.h * nm8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = jd8Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = jd8Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | jd8Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[jd8Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, nm8Var.h, nm8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = nm8Var.d;
                        float f3 = nm8Var.e;
                        k83Var = new k83(null, null, null, createBitmap, nm8Var.g / f3, 0, 0, nm8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, nm8Var.h / f2, nm8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        k83Var = null;
                    }
                    i3 = 0;
                    nm8Var.d = 0;
                    nm8Var.e = 0;
                    nm8Var.f = 0;
                    nm8Var.g = 0;
                    nm8Var.h = 0;
                    nm8Var.i = 0;
                    jd8Var.K(0);
                    nm8Var.c = false;
                }
                jd8Var3.N(i10);
            }
            if (k83Var != null) {
                arrayList.add(k83Var);
            }
            i8 = i3;
        }
        kx2Var.accept(new n83(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final int r() {
        return 2;
    }

    public final String s(String str) {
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
            pj4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final ax4 t(String str) {
        qy4 qy4Var = (qy4) ((HashMap) this.c).get(str);
        if (qy4Var != null) {
            return qy4Var.c;
        }
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return ((br4) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final ax4 u(String str) {
        for (qy4 qy4Var : ((HashMap) this.c).values()) {
            if (qy4Var != null) {
                ax4 ax4Var = qy4Var.c;
                if (!str.equals(ax4Var.e)) {
                    ax4Var = ax4Var.P.c.u(str);
                }
                if (ax4Var != null) {
                    return ax4Var;
                }
            }
        }
        return null;
    }

    public final vxb v(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            vxb vxbVar = (vxb) arrayList.get(i);
            if (vxbVar != null && vxbVar.b == i9Var) {
                return vxbVar;
            }
        }
        vxb vxbVar2 = new vxb((Context) this.c, i9Var);
        arrayList.add(vxbVar2);
        return vxbVar2;
    }

    public final ArrayList w() {
        ArrayList arrayList = new ArrayList();
        for (qy4 qy4Var : ((HashMap) this.c).values()) {
            if (qy4Var != null) {
                arrayList.add(qy4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList x() {
        ArrayList arrayList = new ArrayList();
        for (qy4 qy4Var : ((HashMap) this.c).values()) {
            if (qy4Var != null) {
                arrayList.add(qy4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final float y() {
        n7 n7Var = ((s8d) this.e).e0;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final boolean z(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        s8d s8dVar = (s8d) this.e;
        if (s8dVar.R != null) {
            ChatActivityEnterView chatActivityEnterView = s8dVar.b.a;
            l4b l4bVar = chatActivityEnterView.e2;
            RectF rectF2 = chatActivityEnterView.J4;
            if (l4bVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                l4bVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > cm.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - cm.M(64.0f);
                    if (chatActivityEnterView.G2 != null && !rectF2.isEmpty() && chatActivityEnterView.G2.getVisibility() == 0) {
                        chatActivityEnterView.G2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - cm.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= cm.M(80.0f)) {
                        return false;
                    }
                }
                s8dVar.R.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void reset() {
    }

    public zpa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public zpa(byte b, boolean z) {
        this.a = b;
    }

    public zpa(pp2 pp2Var) {
        this.a = (byte) 12;
        LinkedHashSet linkedHashSet = bv3.p;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) pp2Var.d);
        for (Class cls : (LinkedHashSet) pp2Var.e) {
            arrayList.add(bv3.q.get(cls));
        }
        this.b = arrayList;
        b16 b16Var = (lu4) pp2Var.f;
        b16Var = b16Var == null ? new c5g((byte) 23) : b16Var;
        this.d = b16Var;
        this.e = (ArrayList) pp2Var.c;
        ArrayList arrayList2 = (ArrayList) pp2Var.b;
        this.c = arrayList2;
        b16Var.l(new bb4(arrayList2, Collections.EMPTY_MAP, (byte) 9));
    }

    public zpa(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public zpa(Typeface typeface, is7 is7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = (byte) 10;
        this.e = typeface;
        this.b = is7Var;
        this.d = new ks7(1024);
        int a = is7Var.a(6);
        if (a != 0) {
            int i5 = a + is7Var.a;
            i = is7Var.b.getInt(is7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i << 1];
        int a2 = is7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + is7Var.a;
            i2 = is7Var.b.getInt(is7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            l34 l34Var = new l34(this, i7);
            hs7 b = l34Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.c, i7 << 1);
            hs7 b2 = l34Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                ks7 ks7Var = (ks7) this.d;
                hs7 b3 = l34Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i9 = a5 + b3.a;
                    i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                ks7Var.a(l34Var, 0, i4 - 1);
            } else {
                nn6.k("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public zpa(br4 br4Var, Object obj, Object obj2, Object[] objArr) {
        this.a = (byte) 7;
        this.e = br4Var;
        this.b = obj;
        this.c = obj2;
        this.d = objArr;
    }

    public zpa(byte b) {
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
            case 13:
                this.b = new jd8();
                this.c = new jd8();
                this.d = new nm8();
                return;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                return;
        }
    }

    public zpa(Context context, ActionMode.Callback callback) {
        this.a = (byte) 17;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new j3b(0);
    }

    public zpa(String str) {
        this.a = (byte) 20;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public zpa(ew4 ew4Var) {
        this.a = (byte) 2;
        this.b = ew4Var;
        this.c = null;
        this.d = uac.a;
        this.e = null;
    }

    public zpa(au3 au3Var, HashSet hashSet, ue ueVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = au3Var;
        this.c = hashSet;
        this.d = ueVar;
    }

    public zpa(pc3 pc3Var, List list) {
        this.a = (byte) 4;
        this.e = pc3Var;
        this.b = new lw7();
        this.c = cze.a();
        this.d = hp2.k(list);
    }

    public zpa(s8d s8dVar, ViewGroup viewGroup) {
        this.a = (byte) 19;
        this.e = s8dVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    public zpa(v18 v18Var, r18 r18Var) {
        this.a = (byte) 11;
        ?? obj = new Object();
        obj.a = new int[16];
        this.d = obj;
        this.b = v18Var;
        this.c = r18Var;
    }

    public zpa(av2 av2Var) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        for (int i = 0; i < av2Var.b.size(); i++) {
            ((ArrayList) this.b).add(new vlc());
        }
        this.c = new SparseArray();
        this.d = new SparseBooleanArray();
        this.e = new SparseIntArray();
    }

    public zpa(okc okcVar, boolean[] zArr) {
        this.a = (byte) 14;
        this.b = okcVar;
        this.c = zArr;
        int i = okcVar.a;
        this.d = new boolean[i];
        this.e = new boolean[i];
    }
}
