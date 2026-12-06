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
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class z6d implements t39, hb9, ki9, u39 {
    public static volatile z6d f;
    public static final g48 h = new Object();
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public z6d(File file) {
        String str;
        String str2;
        this.a = (byte) 7;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(K(bufferedReader));
        fn6 fn6Var = (fn6) hashMap.get("content-type");
        if (fn6Var == null) {
            str = null;
        } else {
            str = (String) fn6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            en6 en6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (en6Var != null) {
                        en6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(en6Var);
                        fn6 fn6Var2 = (fn6) en6Var.a.get("content-location");
                        if (fn6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = fn6Var2.a;
                        }
                        hashMap2.put(str2, en6Var);
                    }
                    en6Var = new en6();
                    en6Var.b = (File) this.b;
                    en6Var.a.putAll(K(bufferedReader));
                    en6Var.c = jArr[0];
                }
            }
            if (en6Var != null && en6Var.c != 0 && en6Var.d != 0) {
                arrayList.add(en6Var);
                fn6 fn6Var3 = (fn6) en6Var.a.get("content-location");
                hashMap2.put(fn6Var3 != null ? fn6Var3.a : null, en6Var);
            }
        }
        bufferedReader.close();
    }

    public static void b(String str, String str2, HashMap hashMap) {
        fn6 fn6Var = new fn6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = gu2.m(1, 1, trim3);
                    }
                    fn6Var.b.put(trim2, trim3);
                } else {
                    fn6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), fn6Var);
    }

    public final void A(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i >= 0) {
            zArr[0] = false;
            String trim = str.trim();
            Matcher matcher = v6d.y0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = v6d.z0.matcher(trim);
                if (matcher2.find()) {
                    trim = trim.substring(matcher2.group(0).length());
                    zArr[0] = true;
                }
            }
            y(i, trim, hashMap);
            return;
        }
        throw new Exception("recursion limit reached");
    }

    public final boolean B() {
        gw1 gw1Var = ((svc) this.e).b.a.E3;
        if (gw1Var != null) {
            if (gw1Var.i9 == null) {
                Dialog visibleDialog = gw1Var.getVisibleDialog();
                if (visibleDialog != null && visibleDialog.isShowing()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean C() {
        return ((ArrayList) this.d).isEmpty();
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    public final void G(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((svc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.e6 - f2) >= 0.002f) {
            chatActivityEnterView.e6 = f2;
            if (chatActivityEnterView.D2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.D2.setAlpha(chatActivityEnterView.g6 * chatActivityEnterView.e6);
            }
        }
    }

    public final void H(float f2, float f3) {
        boolean z;
        kvc kvcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        svc svcVar = (svc) this.e;
        c cVar = svcVar.b;
        kvc kvcVar2 = svcVar.L;
        if (kvcVar2 != null && !kvcVar2.R) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (kvcVar = svcVar.L) != null && (svcVar.c != 0 || z)) {
            kvcVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void I() {
        svc svcVar = (svc) this.e;
        String trim = svcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        if4.b("VoiceLive: field: send " + trim.length() + " chars as text");
        svcVar.k("field send", true);
        ChatActivityEnterView chatActivityEnterView = svcVar.b.a;
        int i = ChatActivityEnterView.W7;
        chatActivityEnterView.K2(trim, new tw1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        svc svcVar = (svc) this.e;
        int[] iArr = svcVar.f0;
        int[] iArr2 = svcVar.e0;
        n7 n7Var = svcVar.Y;
        if (n7Var != null && svcVar.L != null) {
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
            svcVar.L.getLocationInWindow(iArr2);
            n7Var.getLocationInWindow(iArr);
            float translationX = iArr[0] - n7Var.getTranslationX();
            float translationY = iArr[1] - n7Var.getTranslationY();
            n7Var.setTranslationX((iArr2[0] + f2) - translationX);
            n7Var.setTranslationY((iArr2[1] + f3) - translationY);
        }
    }

    public final HashMap K(BufferedReader bufferedReader) {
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
                            sb = xg4.r(trim3);
                            str = trim2;
                        } else {
                            b(trim2, trim3, hashMap);
                        }
                    }
                }
            }
            b(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            b(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    public final void L() {
        boolean z;
        if (((y6d) this.c) == null) {
            y6d y6dVar = (y6d) ((ArrayDeque) this.b).pollFirst();
            this.c = y6dVar;
            if (y6dVar != null) {
                int i = 0;
                w6d w6dVar = new w6d(this, y6dVar, (byte) 0);
                this.d = w6dVar;
                ul.f3(w6dVar, 10000L);
                k49 k49Var = y6dVar.b;
                String str = k49Var.b;
                String str2 = k49Var.f;
                x6d x6dVar = new x6d(this, y6dVar);
                ou9 k = d7d.k(str);
                byte[] f2 = d7d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = p7d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        if4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (d7d.y) {
                            d7d d7dVar = d7d.A;
                            if (d7dVar != null) {
                                d7dVar.q();
                                d7d.A = null;
                            }
                            try {
                                d7d d7dVar2 = new d7d(k, str2, f2);
                                d7d.A = d7dVar2;
                                d7dVar2.x = x6dVar;
                                ms msVar = ms.f;
                                if (msVar != null) {
                                    msVar.d.add(d7dVar2);
                                }
                                d7dVar2.j.execute(new a7d(d7dVar2, (byte) 1));
                                ul.e3(new a7d(d7dVar2, (byte) 2));
                                i = d7d.A.i.getLocalPort();
                            } catch (Exception e) {
                                if4.g(e, true);
                                d7d d7dVar3 = d7d.A;
                                if (d7dVar3 != null) {
                                    d7dVar3.q();
                                    d7d.A = null;
                                }
                            }
                        }
                    }
                }
                y6dVar.d = i;
                if (i == 0) {
                    m(y6dVar);
                }
            }
        }
    }

    public final void a(au7 au7Var) {
        ((ArrayList) this.b).add(au7Var);
    }

    public final void c(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            A(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    public final Object clone() {
        switch (this.a) {
            case 10:
                z6d z6dVar = new z6d((byte) 10);
                z6dVar.b = new ArrayList((ArrayList) this.b);
                z6dVar.c = new ArrayList((ArrayList) this.c);
                z6dVar.d = (String) this.d;
                z6dVar.e = (String) this.e;
                return z6dVar;
            default:
                return super.clone();
        }
    }

    @Override
    public final void d() {
        ul.f3(new ei9((gw1) this.b, (Activity) this.c, (nvb) this.d, (k97) this.e, (byte) 2), 200L);
    }

    public final lm0 e(kvc kvcVar) {
        lm0 lm0Var;
        dm0 dm0Var;
        ChatActivityEnterView chatActivityEnterView = ((svc) this.e).b.a;
        int i = ChatActivityEnterView.W7;
        tb2 F0 = chatActivityEnterView.F0();
        nm0 nm0Var = chatActivityEnterView.K1;
        if (nm0Var != null && F0 != null && (lm0Var = F0.r) != null && (dm0Var = lm0Var.w) != null) {
            return nm0Var.c(kvcVar, dm0Var, false);
        }
        return null;
    }

    @Override
    public final void f() {
        ul.f3(new mn1((gw1) this.b, (k97) this.e, (byte) 8), 200L);
    }

    public final void g(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, ul.M(14.66f));
        RectF rectF = ul.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, ul.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (fg6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - ul.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            th3 th3Var = (th3) arrayList.get(i2);
            M = er8.D(4.0f, th3Var.g, M);
            if (M < 0) {
                break;
            }
            if (fg6.a0) {
                canvas.translate(-th3Var.g, 0.0f);
                th3Var.a(canvas);
                canvas.translate(-ul.M(4.0f), 0.0f);
            } else {
                th3Var.a(canvas);
                canvas.translate(ul.M(4.0f) + th3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            th3 th3Var2 = (th3) this.e;
            if (th3Var2 == null || th3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                hsb hsbVar = new hsb(to9.k(size, "+"), 10.0f, ul.o());
                hsbVar.q((sh3) this.b);
                obj.c = hsbVar;
                int M2 = ul.M(9.32f);
                hsb hsbVar2 = obj.c;
                obj.g = M2 + ((int) hsbVar2.c);
                hsbVar2.h();
                int i3 = svb.n8;
                obj.f = i3;
                obj.e = true;
                obj.d = svb.x0(null, i3, false);
                this.e = obj;
                th3Var2 = obj;
            }
            if (fg6.a0) {
                canvas.translate(-th3Var2.g, 0.0f);
                ((th3) this.e).a(canvas);
                canvas.translate(-ul.M(4.0f), 0.0f);
            } else {
                th3Var2.a(canvas);
                canvas.translate(ul.M(4.0f) + ((th3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override
    public final Object mo0get() {
        switch (this.a) {
            case 5:
                return new lm4((ol4) ((u9) this.b).a, (gia) ((t39) this.c).mo0get(), (oz2) ((u9) this.d).a, (eia) ((t39) this.e).mo0get());
            default:
                return new zfa((Executor) ((u39) this.b).mo0get(), (fz9) ((u39) this.c).mo0get(), (uo3) ((ou9) this.d).mo0get(), (fz9) ((u39) this.e).mo0get());
        }
    }

    @Override
    public final void j() {
        gw1 gw1Var = (gw1) this.b;
        gw1Var.showDialog(new tr8((e) gw1Var, 3, true));
    }

    public final void k(lu7 lu7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                au7 au7Var = (au7) obj;
                IconCompat a = au7Var.a();
                boolean z = au7Var.d;
                Bundle bundle2 = au7Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = dye.a(a, null);
                }
                Notification.Action.Builder a2 = wu7.a(icon, au7Var.h, au7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    xu7.a(a2, z);
                }
                if (i2 >= 31) {
                    yu7.a(a2, false);
                }
                vu7.a(a2, bundle3);
                tg9[] tg9VarArr = au7Var.c;
                if (tg9VarArr != null) {
                    for (RemoteInput remoteInput : tg9.a(tg9VarArr)) {
                        vu7.b(a2, remoteInput);
                    }
                }
                arrayList.add(vu7.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.c;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.d;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = lu7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            lu7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final String l(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.c);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                c(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            if4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void m(y6d y6dVar) {
        if (((y6d) this.c) != y6dVar) {
            return;
        }
        w6d w6dVar = (w6d) this.d;
        if (w6dVar != null) {
            ul.r(w6dVar);
            this.d = null;
        }
        w6d w6dVar2 = (w6d) this.e;
        if (w6dVar2 != null) {
            ul.r(w6dVar2);
            this.e = null;
        }
        synchronized (d7d.y) {
            d7d d7dVar = d7d.A;
            if (d7dVar != null) {
                d7dVar.q();
                d7d.A = null;
            }
        }
        this.c = null;
        y6dVar.c.run(-1L);
        L();
    }

    public final float n() {
        n7 n7Var = ((svc) this.e).Y;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final ux3 o() {
        ChatActivityEnterView chatActivityEnterView = ((svc) this.e).b.a;
        long j = chatActivityEnterView.n7;
        ux3 ux3Var = null;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.P6 != j) {
            chatActivityEnterView.P6 = j;
            TLRPC.TL_availableEffect Z0 = qh7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.n7);
            if (Z0 != null) {
                ux3Var = yx3.g(Z0.emoticon);
            }
            chatActivityEnterView.Q6 = ux3Var;
        }
        return chatActivityEnterView.Q6;
    }

    @Override
    public final void p(android.view.View r14, defpackage.wb9 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z6d.p(android.view.View, wb9, boolean, boolean):void");
    }

    public final boolean q(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        svc svcVar = (svc) this.e;
        if (svcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = svcVar.b.a;
            kua kuaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (kuaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                kuaVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > ul.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - ul.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - ul.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= ul.M(80.0f)) {
                        return false;
                    }
                }
                svcVar.L.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean r() {
        byte b = this.a;
        return true;
    }

    @Override
    public final boolean s() {
        byte b = this.a;
        return false;
    }

    public final float t() {
        float f2;
        gw1 gw1Var = ((svc) this.e).b.a.E3;
        if (gw1Var != null) {
            if (gw1Var.T8 != null) {
                return gw1Var.d9 * 0.2f;
            }
            float f3 = gw1Var.Z8;
            if (gw1Var.b9 != null) {
                f2 = gw1Var.c9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((xu4) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final float u() {
        az1 az1Var = ((svc) this.e).b.a.F0;
        if (az1Var != null) {
            return az1Var.getTextSize();
        }
        return ul.M(18.0f);
    }

    @Override
    public final void v(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final boolean w() {
        gw1 gw1Var = ((svc) this.e).b.a.E3;
        if (gw1Var != null && gw1Var.z()) {
            return false;
        }
        return true;
    }

    public final boolean x() {
        if (DictationAsr.N() && DictationAsr.P().length > 0) {
            return true;
        }
        return false;
    }

    public final void y(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = v6d.A0.matcher(trim);
                int i2 = 0;
                while (true) {
                    if (!matcher.find()) {
                        break;
                    } else if (matcher.group(0).indexOf(48) == 40) {
                        i2++;
                    } else {
                        i2--;
                        if (i2 == 0) {
                            y(i, trim.substring(1, matcher.start()), hashMap);
                            trim = trim.substring(matcher.end()).trim();
                            if (TextUtils.isEmpty(trim)) {
                                return;
                            }
                        }
                    }
                }
                if (i2 != 0) {
                    throw new Exception(f10.i("Premature end of parens in ", trim));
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
                        y(i - 1, matcher2.group(3), hashMap);
                        String group = matcher2.group(2);
                        if (!TextUtils.isEmpty(group)) {
                            y(i, group, hashMap);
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
                                        y(i - 1, matcher3.group(2), hashMap);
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
                                            ArrayList arrayList = (ArrayList) this.b;
                                            Matcher matcher5 = Pattern.compile("(?:var\\s+)?" + Pattern.quote(group2) + "\\s*=\\s*\\{\\s*(((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+')\\s*:\\s*function\\(.*?\\)\\s*\\{.*?\\}(?:,\\s*)?)*)\\}\\s*;").matcher((String) this.c);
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
                                                c(matcher6.group(3), matcher6.group(2).split(","));
                                            }
                                        }
                                        if (group5 != null) {
                                            if (trim.charAt(trim.length() - 1) == ')') {
                                                if (group5.length() != 0) {
                                                    for (String str4 : group5.split(",")) {
                                                        y(i, str4, hashMap);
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
                                        y(i - 1, matcher7.group(2), hashMap);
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
                                                A(matcher8.group(1), hashMap, zArr, i5);
                                                if (!zArr[0]) {
                                                    A(matcher8.group(2), hashMap, zArr, i5);
                                                    if (zArr[0]) {
                                                        throw new Exception(xg4.q("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(xg4.q("Premature left-side return of ", str5, " in ", trim));
                                                }
                                            }
                                            i4++;
                                        } else {
                                            Locale locale5 = Locale.US;
                                            Matcher matcher9 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                            if (matcher9.find()) {
                                                l(matcher9.group(1));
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

    @Override
    public final void z() {
        byte b = this.a;
    }

    private final void D() {
    }

    private final void F() {
    }

    public z6d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public z6d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public z6d(wz2 wz2Var, pa3 pa3Var, pj1 pj1Var) {
        this.a = (byte) 14;
        this.b = wz2Var;
        this.c = pj1Var;
        this.d = h4e.a(Integer.MAX_VALUE, null, 6);
        this.e = new mhd((byte) 7);
        rz5 rz5Var = (rz5) wz2Var.c().get(zj5.c);
        if (rz5Var != null) {
            rz5Var.invokeOnCompletion(new vn7(pa3Var, this, (byte) 1));
        }
    }

    public z6d(byte b, boolean z) {
        this.a = b;
    }

    public z6d(sh3 sh3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = sh3Var;
    }

    public z6d(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 9:
            default:
                this.b = new ArrayDeque();
                return;
            case 10:
                this.b = new ArrayList();
                this.c = new ArrayList();
                return;
        }
    }

    public z6d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = ol7.b;
        if (context == null) {
            this.e = w00.f;
        }
    }

    public z6d(l93 l93Var, r93 r93Var, v48 v48Var) {
        this.a = (byte) 11;
        this.b = l93Var;
        this.c = r93Var;
        this.d = v48Var;
    }

    public z6d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new kta(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        i48 i48Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            i48 i48Var2 = (i48) arrayList.get(i2);
            int i3 = i48Var2.e;
            if (i3 > i) {
                i48Var = i48Var2;
                i = i3;
            }
        }
        this.e = i48Var;
    }

    public z6d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public z6d(ig9 ig9Var, uo7 uo7Var, et4 et4Var, uo7 uo7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (ig9Var != null) {
            obj = ys5.q(ig9Var);
        } else {
            ws5 ws5Var = ys5.b;
            obj = ig9.e;
        }
        this.b = obj;
        this.c = uo7Var;
        this.d = et4Var;
        this.e = uo7Var2;
    }

    public z6d(svc svcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = svcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void h(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void i(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
