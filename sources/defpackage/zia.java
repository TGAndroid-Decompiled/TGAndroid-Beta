package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.ViewGroup;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Inflater;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class zia implements d79, bx7, fpb, jl9, me9, e79 {
    public static zia f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public zia(File file) {
        String str;
        String str2;
        this.a = (byte) 9;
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
        hq6 hq6Var = (hq6) hashMap.get("content-type");
        if (hq6Var == null) {
            str = null;
        } else {
            str = (String) hq6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            gq6 gq6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (gq6Var != null) {
                        gq6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(gq6Var);
                        hq6 hq6Var2 = (hq6) gq6Var.a.get("content-location");
                        if (hq6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = hq6Var2.a;
                        }
                        hashMap2.put(str2, gq6Var);
                    }
                    gq6Var = new gq6();
                    gq6Var.b = (File) this.b;
                    gq6Var.a.putAll(K(bufferedReader));
                    gq6Var.c = jArr[0];
                }
            }
            if (gq6Var != null && gq6Var.c != 0 && gq6Var.d != 0) {
                arrayList.add(gq6Var);
                hq6 hq6Var3 = (hq6) gq6Var.a.get("content-location");
                hashMap2.put(hq6Var3 != null ? hq6Var3.a : null, gq6Var);
            }
        }
        bufferedReader.close();
    }

    public static boolean D() {
        return mk7.g1().getBoolean("voice_field_save_text", true);
    }

    public static void M(long j, HashMap hashMap) {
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

    public static void e(String str, String str2, HashMap hashMap) {
        hq6 hq6Var = new hq6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = eu2.n(1, 1, trim3);
                    }
                    hq6Var.b.put(trim2, trim3);
                } else {
                    hq6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), hq6Var);
    }

    public static synchronized zia r() {
        zia ziaVar;
        synchronized (zia.class) {
            ziaVar = f;
            if (ziaVar == null) {
                ziaVar = new zia((byte) 0);
                f = ziaVar;
            }
        }
        return ziaVar;
    }

    public final boolean A() {
        yv1 yv1Var = ((sof) this.e).b.a.H3;
        if (yv1Var != null) {
            if (yv1Var.p9 == null) {
                Dialog visibleDialog = yv1Var.getVisibleDialog();
                if (visibleDialog != null && visibleDialog.isShowing()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void B(android.view.View r14, defpackage.af9 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zia.B(android.view.View, af9, boolean, boolean):void");
    }

    public final boolean C() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final void E(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((sof) this.e).b.a;
        if (Math.abs(chatActivityEnterView.h6 - f2) >= 0.002f) {
            chatActivityEnterView.h6 = f2;
            if (chatActivityEnterView.G2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.G2.setAlpha(chatActivityEnterView.j6 * chatActivityEnterView.h6);
            }
        }
    }

    public final void F(float f2, float f3) {
        boolean z;
        iof iofVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        sof sofVar = (sof) this.e;
        c cVar = sofVar.b;
        iof iofVar2 = sofVar.R;
        if (iofVar2 != null && !iofVar2.T) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (iofVar = sofVar.R) != null && (sofVar.c != 0 || z)) {
            iofVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void G(float f2) {
        sof sofVar = (sof) this.e;
        l7 l7Var = sofVar.e0;
        if (l7Var != null && Math.abs(l7Var.getAlpha() - f2) > 0.002f) {
            sofVar.e0.setAlpha(f2);
        }
    }

    public final void H(float f2, float f3, float f4, float f5) {
        sof sofVar = (sof) this.e;
        int[] iArr = sofVar.l0;
        int[] iArr2 = sofVar.k0;
        l7 l7Var = sofVar.e0;
        if (l7Var != null && sofVar.R != null) {
            int max = Math.max(1, Math.round(f4 - f2));
            int max2 = Math.max(1, Math.round(f5 - f3));
            ViewGroup.LayoutParams layoutParams = l7Var.getLayoutParams();
            if (layoutParams != null && (layoutParams.width != max || layoutParams.height != max2)) {
                layoutParams.width = max;
                layoutParams.height = max2;
                l7Var.setLayoutParams(layoutParams);
            }
            Rect clipBounds = l7Var.getClipBounds();
            if (clipBounds == null || clipBounds.width() != max || clipBounds.height() != max2 || clipBounds.left != 0 || clipBounds.top != 0) {
                l7Var.setClipBounds(new Rect(0, 0, max, max2));
            }
            sofVar.R.getLocationInWindow(iArr2);
            l7Var.getLocationInWindow(iArr);
            float translationX = iArr[0] - l7Var.getTranslationX();
            float translationY = iArr[1] - l7Var.getTranslationY();
            l7Var.setTranslationX((iArr2[0] + f2) - translationX);
            l7Var.setTranslationY((iArr2[1] + f3) - translationY);
        }
    }

    public final ys3 I(String str) {
        if (str != null) {
            ct3 ct3Var = new ct3((ArrayList) this.b, (mw5) this.d, (ArrayList) this.c);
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
                ct3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                ct3Var.i(str.substring(i));
            }
            ct3Var.f(ct3Var.n);
            lw5 h2 = ct3Var.j.h(new ey3(ct3Var.k, ct3Var.m, (byte) 12));
            for (x1 x1Var : ct3Var.o) {
                x1Var.g(h2);
            }
            ys3 ys3Var = (ys3) ct3Var.l.b;
            Iterator it = ((ArrayList) this.e).iterator();
            if (!it.hasNext()) {
                return ys3Var;
            }
            throw zt6.l(it);
        }
        i3g.j("input must not be null");
        return null;
    }

    @Override
    public final boolean J() {
        return true;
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
                            sb = sh4.s(trim3);
                            str = trim2;
                        } else {
                            e(trim2, trim3, hashMap);
                        }
                    }
                }
            }
            e(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            e(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    @Override
    public final boolean L() {
        return false;
    }

    public final wi0 N(List list) {
        wi0 wi0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList f2 = f(list);
        if (f2.size() < 2) {
            return (wi0) gth.b(f2, null);
        }
        Collections.sort(f2, new ua((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((wi0) f2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= f2.size()) {
                break;
            }
            wi0 wi0Var2 = (wi0) f2.get(i3);
            if (i2 != wi0Var2.c) {
                if (arrayList.size() == 1) {
                    return (wi0) f2.get(0);
                }
            } else {
                arrayList.add(new Pair(wi0Var2.b, Integer.valueOf(wi0Var2.d)));
                i3++;
            }
        }
        wi0 wi0Var3 = (wi0) hashMap.get(arrayList);
        if (wi0Var3 == null) {
            List subList = f2.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((wi0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.e).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    wi0Var = (wi0) subList.get(i);
                    i6 += wi0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    wi0Var = (wi0) gth.c(subList);
                    break;
                }
            }
            hashMap.put(arrayList, wi0Var);
            return wi0Var;
        }
        return wi0Var3;
    }

    @Override
    public final void a() {
        lr7 lr7Var = (lr7) this.d;
        if (((ax7) this.c) == null) {
            return;
        }
        zia ziaVar = (zia) this.e;
        if (ziaVar != null) {
            ziaVar.a();
            this.e = null;
        }
        int i = lr7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ex7 ex7Var = (ex7) this.b;
            ax7 ax7Var = (ax7) this.c;
            if (i2 >= 0 && i2 < lr7Var.b) {
                ex7Var.n(ax7Var, lr7Var.a[i2]);
            } else {
                ej6.h(lr7Var.b - 1, mob.m(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        lr7Var.b = 0;
        this.b = null;
        this.c = null;
    }

    public final zia b(int i) {
        if (((ax7) this.c) == null) {
            return this;
        }
        lr7 lr7Var = (lr7) this.d;
        int i2 = lr7Var.b + 1;
        int[] iArr = lr7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            lr7Var.a = iArr;
        }
        int i3 = lr7Var.b;
        iArr[i3] = i;
        lr7Var.b = i3 + 1;
        ((ex7) this.b).a((ax7) this.c, i);
        return this;
    }

    @Override
    public final void c() {
        nm.i3(new fl9((e) this.b, (Context) this.c, (ule) this.d, (po9) this.e, (byte) 2), 200L);
    }

    public final zia d(int i) {
        if (((ax7) this.c) == null) {
            return this;
        }
        zia ziaVar = (zia) this.e;
        if (ziaVar == null) {
            ziaVar = new zia(ex7.e(), (ax7) this.c);
            this.e = ziaVar;
        }
        ziaVar.b(i);
        return this;
    }

    public final ArrayList f(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        M(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        M(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            wi0 wi0Var = (wi0) list.get(i);
            if (!hashMap.containsKey(wi0Var.b) && !hashMap2.containsKey(Integer.valueOf(wi0Var.c))) {
                arrayList.add(wi0Var);
            }
        }
        return arrayList;
    }

    public final u50 g() {
        h77 h77Var;
        boolean z;
        if (!((dqe) this.d).p() && (h77Var = (h77) this.e) != null) {
            if (((dqe) this.d).b(h77Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            wyh.f(z);
        }
        return new u50(this);
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 6:
                return new bo4((en4) ((zd3) this.b).b, (cla) ((d79) this.c).mo6get(), (jz2) ((zd3) this.d).b, (ala) ((d79) this.e).mo6get());
            default:
                return new zzf((Executor) ((e79) this.b).mo6get(), (a2a) ((e79) this.c).mo6get(), (cl2) ((cc7) this.d).mo6get(), (a2a) ((e79) this.e).mo6get(), false, (byte) 22);
        }
    }

    public final void h(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            z(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    public final boolean i() {
        ChatActivityEnterView chatActivityEnterView = ((sof) this.e).b.a;
        if (!chatActivityEnterView.S && !gj3.B(chatActivityEnterView.I3)) {
            return true;
        }
        return false;
    }

    @Override
    public final void j() {
        nm.i3(new n99((e) this.b, (po9) this.e, (byte) 22), 200L);
    }

    @Override
    public final void k() {
        e eVar = (e) this.b;
        eVar.showDialog(new dv8(eVar, 3, true));
    }

    @Override
    public final void k0(byte[] bArr, int i, int i2, epb epbVar, ov2 ov2Var) {
        k63 k63Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        jh8 jh8Var = (jh8) this.d;
        int[] iArr = jh8Var.b;
        r88 r88Var = jh8Var.a;
        r88 r88Var2 = (r88) this.c;
        r88 r88Var3 = (r88) this.b;
        r88Var3.L(i + i2, bArr);
        r88Var3.N(i);
        Inflater inflater = (Inflater) this.e;
        if (inflater == null) {
            inflater = new Inflater();
            this.e = inflater;
        }
        if (lbf.V(r88Var3, r88Var2, inflater)) {
            r88Var3.L(r88Var2.c, r88Var2.a);
        }
        int i8 = 0;
        jh8Var.d = 0;
        jh8Var.e = 0;
        jh8Var.f = 0;
        jh8Var.g = 0;
        jh8Var.h = 0;
        jh8Var.i = 0;
        r88Var.K(0);
        jh8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (r88Var3.a() >= 3) {
            int i9 = r88Var3.c;
            int A2 = r88Var3.A();
            int H = r88Var3.H();
            int i10 = r88Var3.b + H;
            if (i10 > i9) {
                r88Var3.N(i9);
                i3 = i8;
                k63Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                r88Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = r88Var3.A();
                                    char c2 = c;
                                    double A4 = r88Var3.A();
                                    double A5 = r88Var3.A() - 128;
                                    double A6 = r88Var3.A() - 128;
                                    iArr[A3] = (r88Var3.A() << 24) | (lbf.j((int) ((1.402d * A5) + A4), 0, 255) << 16) | (lbf.j((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | lbf.j((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    jh8Var = jh8Var;
                                }
                                jh8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                r88Var3.O(3);
                                if ((r88Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = r88Var3.D()) >= 4) {
                                        jh8Var.h = r88Var3.H();
                                        jh8Var.i = r88Var3.H();
                                        r88Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = r88Var.b;
                                int i15 = r88Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    r88Var3.k(i14, min, r88Var.a);
                                    r88Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                jh8Var.d = r88Var3.H();
                                jh8Var.e = r88Var3.H();
                                r88Var3.O(11);
                                jh8Var.f = r88Var3.H();
                                jh8Var.g = r88Var3.H();
                                break;
                            }
                            break;
                    }
                    k63Var = null;
                    i3 = 0;
                } else {
                    if (jh8Var.d != 0 && jh8Var.e != 0 && jh8Var.h != 0 && jh8Var.i != 0 && (i4 = r88Var.c) != 0 && r88Var.b == i4 && jh8Var.c) {
                        r88Var.N(0);
                        int i16 = jh8Var.h * jh8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = r88Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = r88Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | r88Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[r88Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, jh8Var.h, jh8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = jh8Var.d;
                        float f3 = jh8Var.e;
                        k63Var = new k63(null, null, null, createBitmap, jh8Var.g / f3, 0, 0, jh8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, jh8Var.h / f2, jh8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        k63Var = null;
                    }
                    i3 = 0;
                    jh8Var.d = 0;
                    jh8Var.e = 0;
                    jh8Var.f = 0;
                    jh8Var.g = 0;
                    jh8Var.h = 0;
                    jh8Var.i = 0;
                    r88Var.K(0);
                    jh8Var.c = false;
                }
                r88Var3.N(i10);
            }
            if (k63Var != null) {
                arrayList.add(k63Var);
            }
            i8 = i3;
        }
        ov2Var.accept(new n63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final in0 l(iof iofVar) {
        in0 in0Var;
        an0 an0Var;
        ChatActivityEnterView chatActivityEnterView = ((sof) this.e).b.a;
        float f2 = ChatActivityEnterView.s9;
        ub2 I0 = chatActivityEnterView.I0();
        kn0 kn0Var = chatActivityEnterView.N1;
        if (kn0Var != null && I0 != null && (in0Var = I0.r) != null && (an0Var = in0Var.w) != null) {
            return kn0Var.c(iofVar, an0Var, false);
        }
        return null;
    }

    public final void m(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, nm.M(14.66f));
        RectF rectF = nm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, nm.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (fj6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - nm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            zi3 zi3Var = (zi3) arrayList.get(i2);
            M = nu8.C(4.0f, zi3Var.g, M);
            if (M < 0) {
                break;
            }
            if (fj6.a0) {
                canvas.translate(-zi3Var.g, 0.0f);
                zi3Var.a(canvas);
                canvas.translate(-nm.M(4.0f), 0.0f);
            } else {
                zi3Var.a(canvas);
                canvas.translate(nm.M(4.0f) + zi3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            zi3 zi3Var2 = (zi3) this.e;
            if (zi3Var2 == null || zi3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                mie mieVar = new mie(mob.j(size, "+"), 10.0f, nm.o());
                mieVar.q((yi3) this.b);
                obj.c = mieVar;
                int M2 = nm.M(9.32f);
                mie mieVar2 = obj.c;
                obj.g = M2 + ((int) mieVar2.c);
                mieVar2.h();
                int i3 = yle.h8;
                obj.f = i3;
                obj.e = true;
                obj.d = yle.v0(null, i3, false);
                this.e = obj;
                zi3Var2 = obj;
            }
            if (fj6.a0) {
                canvas.translate(-zi3Var2.g, 0.0f);
                ((zi3) this.e).a(canvas);
                canvas.translate(-nm.M(4.0f), 0.0f);
            } else {
                zi3Var2.a(canvas);
                canvas.translate(nm.M(4.0f) + ((zi3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override
    public final int m0() {
        return 2;
    }

    public final String n(String str) {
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
                h(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            ug4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    @Override
    public final boolean n0() {
        return false;
    }

    public final float o() {
        l7 l7Var = ((sof) this.e).e0;
        if (l7Var == null) {
            return -1.0f;
        }
        if (l7Var.getLayout() != null) {
            return l7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final boolean p(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        sof sofVar = (sof) this.e;
        if (sofVar.R != null) {
            ChatActivityEnterView chatActivityEnterView = sofVar.b.a;
            uwa uwaVar = chatActivityEnterView.e2;
            RectF rectF2 = chatActivityEnterView.J4;
            if (uwaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                uwaVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > nm.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - nm.M(64.0f);
                    if (chatActivityEnterView.G2 != null && !rectF2.isEmpty() && chatActivityEnterView.G2.getVisibility() == 0) {
                        chatActivityEnterView.G2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - nm.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= nm.M(80.0f)) {
                        return false;
                    }
                }
                sofVar.R.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    @Override
    public final vob q(int i, int i2, byte[] bArr) {
        return mob.e(this, bArr, i2);
    }

    public final float s() {
        float f2;
        yv1 yv1Var = ((sof) this.e).b.a.H3;
        if (yv1Var != null) {
            if (yv1Var.a9 != null) {
                return yv1Var.k9 * 0.2f;
            }
            float f3 = yv1Var.g9;
            if (yv1Var.i9 != null) {
                f2 = yv1Var.j9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final float t() {
        vy1 vy1Var = ((sof) this.e).b.a.I0;
        if (vy1Var != null) {
            return vy1Var.getTextSize();
        }
        return nm.M(18.0f);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((be3) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final boolean u(Context context) {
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

    public final boolean v() {
        yv1 yv1Var = ((sof) this.e).b.a.H3;
        if (yv1Var != null && yv1Var.C()) {
            return false;
        }
        return true;
    }

    public final boolean w() {
        if (DictationAsr.a0() && DictationAsr.c0().length > 0) {
            return true;
        }
        return false;
    }

    public final boolean x(Context context) {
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

    public final void y(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = vzf.D0.matcher(trim);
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
                    throw new Exception(h50.i("Premature end of parens in ", trim));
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
                                    j0i.c(trim).toString();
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
                                                h(matcher6.group(3), matcher6.group(2).split(","));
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
                                                z(matcher8.group(1), hashMap, zArr, i5);
                                                if (!zArr[0]) {
                                                    z(matcher8.group(2), hashMap, zArr, i5);
                                                    if (zArr[0]) {
                                                        throw new Exception(zt6.p("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(zt6.p("Premature left-side return of ", str5, " in ", trim));
                                                }
                                            }
                                            i4++;
                                        } else {
                                            Locale locale5 = Locale.US;
                                            Matcher matcher9 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                            if (matcher9.find()) {
                                                n(matcher9.group(1));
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

    public final void z(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i >= 0) {
            zArr[0] = false;
            String trim = str.trim();
            Matcher matcher = vzf.B0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = vzf.C0.matcher(trim);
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

    @Override
    public final void b0() {
    }

    @Override
    public final void reset() {
    }

    public zia(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public zia(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public zia(rz2 rz2Var, ma3 ma3Var, xj1 xj1Var) {
        this.a = (byte) 17;
        this.b = rz2Var;
        this.c = xj1Var;
        this.d = yyg.a(Integer.MAX_VALUE, null, 6);
        this.e = new sw9((byte) 7);
        i26 i26Var = (i26) rz2Var.c().get(lo7.b);
        if (i26Var != null) {
            i26Var.invokeOnCompletion(new uq7(ma3Var, this, (byte) 1));
        }
    }

    public zia(byte b, boolean z) {
        this.a = b;
    }

    public zia(vn2 vn2Var) {
        this.a = (byte) 13;
        LinkedHashSet linkedHashSet = ct3.p;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) vn2Var.d);
        for (Class cls : (LinkedHashSet) vn2Var.e) {
            arrayList.add(ct3.q.get(cls));
        }
        this.b = arrayList;
        ey3 ey3Var = (ey3) vn2Var.f;
        ey3 obj = ey3Var == null ? new Object() : ey3Var;
        this.d = obj;
        this.e = (ArrayList) vn2Var.c;
        ArrayList arrayList2 = (ArrayList) vn2Var.b;
        this.c = arrayList2;
        obj.h(new ey3(arrayList2, Collections.EMPTY_MAP, (byte) 12));
    }

    public zia(yi3 yi3Var) {
        this.a = (byte) 5;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = yi3Var;
    }

    public zia(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public zia(Typeface typeface, sn7 sn7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = (byte) 11;
        this.e = typeface;
        this.b = sn7Var;
        this.d = new un7(1024);
        int a = sn7Var.a(6);
        if (a != 0) {
            int i5 = a + sn7Var.a;
            i = sn7Var.b.getInt(sn7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i << 1];
        int a2 = sn7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + sn7Var.a;
            i2 = sn7Var.b.getInt(sn7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            m14 m14Var = new m14(this, i7);
            rn7 b = m14Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.c, i7 << 1);
            rn7 b2 = m14Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                un7 un7Var = (un7) this.d;
                rn7 b3 = m14Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i9 = a5 + b3.a;
                    i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                un7Var.a(m14Var, 0, i4 - 1);
            } else {
                ej6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public zia(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 10:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 14:
                this.b = new r88();
                this.c = new r88();
                this.d = new jh8();
                return;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                return;
        }
    }

    public zia(String str) {
        this.a = (byte) 22;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public zia(et4 et4Var) {
        this.a = (byte) 2;
        this.b = et4Var;
        this.c = null;
        this.d = dqe.a;
        this.e = null;
    }

    public zia(sof sofVar, ViewGroup viewGroup) {
        this.a = (byte) 21;
        this.e = sofVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    public zia(ex7 ex7Var, ax7 ax7Var) {
        this.a = (byte) 12;
        ?? obj = new Object();
        obj.a = new int[16];
        this.d = obj;
        this.b = ex7Var;
        this.c = ax7Var;
    }

    public zia(b0f b0fVar, boolean[] zArr) {
        this.a = (byte) 15;
        this.b = b0fVar;
        this.c = zArr;
        int i = b0fVar.a;
        this.d = new boolean[i];
        this.e = new boolean[i];
    }

    @Override
    public final void a0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
