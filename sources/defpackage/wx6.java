package defpackage;

import android.util.LruCache;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
public final class wx6 implements l95, jga {
    public static final wx6[] h = new wx6[4];
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public wx6(int i, ay6 ay6Var) {
        long[] jArr;
        this.a = (byte) 0;
        this.e = new HashMap();
        this.f = new LruCache(48);
        this.b = i;
        this.c = ay6Var;
        ux6 c = ay6Var.c(ay6Var.j().index, new cs6(ay6Var, (byte) 4));
        byte[] g = c.g((int) c.c, 0L);
        if (g.length >= 16 && "MAPINDEX".equals(new String(g, 0, 8, StandardCharsets.US_ASCII))) {
            int s = s(8, g);
            int s2 = s(12, g);
            if (s == 1 && s2 >= 0 && (s2 << 3) + 16 <= g.length) {
                this.d = new long[s2];
                int i2 = 0;
                while (true) {
                    jArr = (long[]) this.d;
                    if (i2 >= s2) {
                        break;
                    }
                    int i3 = i2 << 3;
                    jArr[i2] = (s(i3 + 16, g) & 4294967295L) | (s(i3 + 20, g) << 32);
                    i2++;
                }
                Arrays.sort(jArr);
                ux6 c2 = ay6Var.c(ay6Var.j().style, new cs6(ay6Var, (byte) 4));
                ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(c2.g((int) c2.c, 0L)));
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry != null) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            while (true) {
                                int read = zipInputStream.read(bArr);
                                if (read > 0) {
                                    byteArrayOutputStream.write(bArr, 0, read);
                                }
                            }
                            ((HashMap) this.e).put(nextEntry.getName(), byteArrayOutputStream.toString("UTF-8"));
                        } else {
                            zipInputStream.close();
                            return;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        zipInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                po6.o(w50.h(s, s2, "unsupported map index ", "/"));
                throw null;
            }
        } else {
            po6.o("bad map index");
            throw null;
        }
    }

    public static void d(float f, float f2, float f3, float f4, int i, float[] fArr) {
        int i2 = i << 3;
        fArr[i2] = f;
        fArr[i2 + 1] = f2;
        fArr[i2 + 2] = f3;
        fArr[i2 + 3] = f2;
        fArr[i2 + 4] = f3;
        fArr[i2 + 5] = f4;
        fArr[i2 + 6] = f;
        fArr[i2 + 7] = f4;
    }

    public static void m(wx6 wx6Var, String str, int i, int i2) {
        String str2;
        if ((i2 & 2) != 0) {
            i = wx6Var.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        } else {
            str2 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
        }
        wx6Var.l(i, str, str2);
        throw null;
    }

    public static int s(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static wx6 t(int i) {
        ay6 d = ay6.d(i);
        int h2 = d.h();
        wx6[] wx6VarArr = h;
        synchronized (wx6VarArr) {
            wx6 wx6Var = wx6VarArr[i];
            if (wx6Var != null && wx6Var.b == h2) {
                return wx6Var;
            }
            wx6 wx6Var2 = new wx6(h2, d);
            synchronized (wx6VarArr) {
                wx6VarArr[i] = wx6Var2;
            }
            return wx6Var2;
        }
    }

    public final void A(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String k = k();
                this.b = i;
                if (i46.a(k, "null")) {
                    l(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        n(mxf.a(c), true);
        throw null;
    }

    public final void B(int i) {
        dmd[] dmdVarArr;
        int[] iArr = (int[]) this.e;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (dmd dmdVar : ((dmd[][]) this.d)[i]) {
            B(dmdVar.a.b);
            int i2 = this.b;
            this.b = i2 - 1;
            ((dmd[]) this.c)[i2] = dmdVar;
        }
        iArr[i] = 2;
    }

    @Override
    public final synchronized void C() {
        vvd vvdVar = (vvd) ((ArrayDeque) this.f).poll();
        if (vvdVar == null) {
            this.b++;
            return;
        }
        ((fke) this.e).f(new eh1(this, vvdVar, (byte) 4), true);
        vvd vvdVar2 = (vvd) ((ArrayDeque) this.f).peek();
        if (vvdVar2 != null && vvdVar2.b == Long.MIN_VALUE) {
            n95 n95Var = (n95) this.d;
            Objects.requireNonNull(n95Var);
            ((fke) this.e).f(new fh1(n95Var, (byte) 1), true);
            ((ArrayDeque) this.f).remove();
        }
    }

    @Override
    public final synchronized void N0() {
        this.b = 0;
        ((ArrayDeque) this.f).clear();
    }

    @Override
    public final void a(te8 te8Var) {
        ywd ywdVar;
        int i;
        ywd ywdVar2;
        SparseArray sparseArray;
        int i2;
        xg1 xg1Var;
        int i3;
        wae g0;
        int i4;
        int i5;
        ywd ywdVar3;
        SparseArray sparseArray2 = (SparseArray) this.d;
        SparseIntArray sparseIntArray = (SparseIntArray) this.e;
        xg1 xg1Var2 = (xg1) this.c;
        tae taeVar = (tae) this.f;
        SparseArray sparseArray3 = taeVar.h;
        SparseBooleanArray sparseBooleanArray = taeVar.i;
        re reVar = taeVar.f;
        List list = taeVar.c;
        byte b = taeVar.a;
        if (te8Var.A() == 2) {
            if (b != 1 && b != 2 && taeVar.n != 1) {
                ywdVar = new ywd(((ywd) list.get(0)).d());
                list.add(ywdVar);
            } else {
                ywdVar = (ywd) list.get(0);
            }
            if ((te8Var.A() & 128) != 0) {
                te8Var.O(1);
                int H = te8Var.H();
                te8Var.O(3);
                te8Var.k(0, 2, xg1Var2.b);
                xg1Var2.l(0);
                xg1Var2.n(3);
                taeVar.t = xg1Var2.f(13);
                te8Var.k(0, 2, xg1Var2.b);
                xg1Var2.l(0);
                xg1Var2.n(4);
                te8Var.O(xg1Var2.f(12));
                if (b == 2 && taeVar.r == null) {
                    wae g02 = reVar.g0(21, new hf9(21, null, 0, null, ghe.b));
                    taeVar.r = g02;
                    if (g02 != null) {
                        g02.b(ywdVar, taeVar.m, new vae(H, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a = te8Var.a();
                while (a > 0) {
                    te8Var.k(0, 5, xg1Var2.b);
                    xg1Var2.l(0);
                    int f = xg1Var2.f(8);
                    xg1Var2.n(3);
                    int f2 = xg1Var2.f(13);
                    xg1Var2.n(4);
                    int f3 = xg1Var2.f(12);
                    int i6 = te8Var.b;
                    int i7 = i6 + f3;
                    int i8 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i9 = 0;
                    int i10 = a;
                    while (true) {
                        if (te8Var.b < i7) {
                            int A = te8Var.A();
                            xg1Var = xg1Var2;
                            int A2 = te8Var.b + te8Var.A();
                            if (A2 > i7) {
                                break;
                            }
                            SparseArray sparseArray4 = sparseArray3;
                            if (A == 5) {
                                long C = te8Var.C();
                                if (C == 1094921523) {
                                    i8 = 129;
                                } else if (C == 1161904947) {
                                    i8 = 135;
                                } else {
                                    if (C != 1094921524) {
                                        if (C == 1212503619) {
                                            i8 = 36;
                                        }
                                    }
                                    i8 = 172;
                                }
                                i4 = A2;
                                i5 = H;
                                ywdVar3 = ywdVar;
                            } else if (A == 106) {
                                i4 = A2;
                                i5 = H;
                                ywdVar3 = ywdVar;
                                i8 = 129;
                            } else if (A == 122) {
                                i5 = H;
                                ywdVar3 = ywdVar;
                                i8 = 135;
                                i4 = A2;
                            } else {
                                if (A == 127) {
                                    int A3 = te8Var.A();
                                    if (A3 != 21) {
                                        if (A3 == 14) {
                                            i8 = 136;
                                        } else if (A3 == 33) {
                                            i8 = 139;
                                        }
                                    }
                                    i8 = 172;
                                } else if (A == 123) {
                                    i8 = 138;
                                } else if (A == 10) {
                                    str = te8Var.y(3, StandardCharsets.UTF_8).trim();
                                    i4 = A2;
                                    i9 = te8Var.A();
                                    i5 = H;
                                    ywdVar3 = ywdVar;
                                } else if (A == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (te8Var.b < A2) {
                                        String trim = te8Var.y(3, StandardCharsets.UTF_8).trim();
                                        te8Var.A();
                                        ywd ywdVar4 = ywdVar;
                                        byte[] bArr = new byte[4];
                                        te8Var.k(0, 4, bArr);
                                        arrayList2.add(new uae(trim, bArr));
                                        ywdVar = ywdVar4;
                                        A2 = A2;
                                        H = H;
                                    }
                                    i4 = A2;
                                    i5 = H;
                                    ywdVar3 = ywdVar;
                                    arrayList = arrayList2;
                                    i8 = 89;
                                } else {
                                    i4 = A2;
                                    i5 = H;
                                    ywdVar3 = ywdVar;
                                    if (A == 111) {
                                        i8 = 257;
                                    }
                                }
                                i4 = A2;
                                i5 = H;
                                ywdVar3 = ywdVar;
                            }
                            te8Var.O(i4 - te8Var.b);
                            ywdVar = ywdVar3;
                            xg1Var2 = xg1Var;
                            sparseArray3 = sparseArray4;
                            H = i5;
                        } else {
                            xg1Var = xg1Var2;
                            break;
                        }
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i11 = H;
                    ywd ywdVar5 = ywdVar;
                    te8Var.N(i7);
                    hf9 hf9Var = new hf9(i8, str, i9, arrayList, Arrays.copyOfRange(te8Var.a, i6, i7));
                    if (f == 6 || f == 5) {
                        f = i8;
                    }
                    int i12 = i10 - (f3 + 5);
                    if (b == 2) {
                        i3 = f;
                    } else {
                        i3 = f2;
                    }
                    if (!sparseBooleanArray.get(i3)) {
                        if (b == 2 && f == 21) {
                            g0 = taeVar.r;
                        } else {
                            g0 = reVar.g0(f, hf9Var);
                        }
                        if (b != 2 || f2 < sparseIntArray.get(i3, 8192)) {
                            sparseIntArray.put(i3, f2);
                            sparseArray2.put(i3, g0);
                        }
                    }
                    a = i12;
                    ywdVar = ywdVar5;
                    xg1Var2 = xg1Var;
                    sparseArray3 = sparseArray5;
                    H = i11;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i13 = H;
                ywd ywdVar6 = ywdVar;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (i14 < size) {
                    int keyAt = sparseIntArray.keyAt(i14);
                    int valueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(keyAt, true);
                    taeVar.j.put(valueAt, true);
                    wae waeVar = (wae) sparseArray2.valueAt(i14);
                    if (waeVar != null) {
                        if (waeVar != taeVar.r) {
                            i2 = i13;
                            ywdVar2 = ywdVar6;
                            waeVar.b(ywdVar2, taeVar.m, new vae(i2, keyAt, 8192));
                        } else {
                            ywdVar2 = ywdVar6;
                            i2 = i13;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, waeVar);
                    } else {
                        ywdVar2 = ywdVar6;
                        sparseArray = sparseArray6;
                        i2 = i13;
                    }
                    i14++;
                    sparseArray6 = sparseArray;
                    i13 = i2;
                    ywdVar6 = ywdVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (b == 2) {
                    if (!taeVar.o) {
                        taeVar.m.S();
                        taeVar.n = 0;
                        taeVar.o = true;
                        return;
                    }
                    return;
                }
                sparseArray7.remove(this.b);
                if (b == 1) {
                    i = 0;
                } else {
                    i = taeVar.n - 1;
                }
                taeVar.n = i;
                if (i == 0) {
                    taeVar.m.S();
                    taeVar.o = true;
                }
            }
        }
    }

    public final int c(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 >= charSequence.length()) {
            this.b = i;
            if (i2 < charSequence.length()) {
                return c(this.b, charSequence);
            }
            m(this, "Unexpected EOF during unicode escape", 0, 6);
            throw null;
        }
        ((StringBuilder) this.e).append((char) (o(i + 3, charSequence) + (o(i, charSequence) << 12) + (o(i + 1, charSequence) << 8) + (o(i + 2, charSequence) << 4)));
        return i2;
    }

    public final boolean e() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        String str = (String) this.f;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.b = i;
                if (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') {
                    return false;
                }
                return true;
            }
            i++;
        }
        this.b = i;
        return false;
    }

    public final void f(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i >= str.length()) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                    m(this, "Expected valid boolean literal prefix, but had '" + k() + '\'', 0, 6);
                    throw null;
                }
            }
            this.b = str.length() + i;
            return;
        }
        m(this, "Unexpected end of boolean literal", 0, 6);
        throw null;
    }

    public final String g() {
        String str;
        char c;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        h('\"');
        int i = this.b;
        int g = wwb.g(str2, '\"', i, 4);
        if (g != -1) {
            int i2 = i;
            while (i2 < g) {
                if (str2.charAt(i2) == '\\') {
                    int i3 = this.b;
                    char charAt = str2.charAt(i2);
                    boolean z = false;
                    while (charAt != '\"') {
                        if (charAt == '\\') {
                            sb.append((CharSequence) str2, i3, i2);
                            int u = u(i2 + 1);
                            if (u != -1) {
                                int i4 = u + 1;
                                char charAt2 = str2.charAt(u);
                                if (charAt2 == 'u') {
                                    i4 = c(i4, str2);
                                } else {
                                    if (charAt2 < 'u') {
                                        c = xm1.a[charAt2];
                                    } else {
                                        c = 0;
                                    }
                                    if (c != 0) {
                                        sb.append(c);
                                    } else {
                                        m(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                        throw null;
                                    }
                                }
                                i3 = u(i4);
                                if (i3 == -1) {
                                    m(this, "Unexpected EOF", i3, 4);
                                    throw null;
                                }
                            } else {
                                m(this, "Expected escape sequence to continue, got EOF", 0, 6);
                                throw null;
                            }
                        } else {
                            i2++;
                            if (i2 >= str2.length()) {
                                sb.append((CharSequence) str2, i3, i2);
                                i3 = u(i2);
                                if (i3 == -1) {
                                    m(this, "Unexpected EOF", i3, 4);
                                    throw null;
                                }
                            } else {
                                continue;
                                charAt = str2.charAt(i2);
                            }
                        }
                        i2 = i3;
                        z = true;
                        charAt = str2.charAt(i2);
                    }
                    if (!z) {
                        str = str2.subSequence(i3, i2).toString();
                    } else {
                        sb.append((CharSequence) str2, i3, i2);
                        String sb2 = sb.toString();
                        sb.setLength(0);
                        str = sb2;
                    }
                    this.b = i2 + 1;
                    return str;
                }
                i2++;
            }
            this.b = g + 1;
            return str2.substring(i, g);
        }
        k();
        n((byte) 1, false);
        throw null;
    }

    public final void h(char c) {
        int i = this.b;
        if (i != -1) {
            String str = (String) this.f;
            while (i < str.length()) {
                int i2 = i + 1;
                char charAt = str.charAt(i);
                if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                    this.b = i2;
                    if (charAt == c) {
                        return;
                    }
                    A(c);
                    throw null;
                }
                i = i2;
            }
            this.b = -1;
            A(c);
            throw null;
        }
        A(c);
        throw null;
    }

    public final long i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx6.i():long");
    }

    public final String j() {
        String str = (String) this.d;
        if (str != null) {
            str.getClass();
            this.d = null;
            return str;
        }
        return g();
    }

    public final String k() {
        String str;
        StringBuilder sb = (StringBuilder) this.e;
        String str2 = (String) this.f;
        String str3 = (String) this.d;
        if (str3 != null) {
            str3.getClass();
            this.d = null;
            return str3;
        }
        int y = y();
        if (y < str2.length() && y != -1) {
            byte a = mxf.a(str2.charAt(y));
            if (a == 1) {
                return j();
            }
            if (a == 0) {
                boolean z = false;
                while (mxf.a(str2.charAt(y)) == 0) {
                    y++;
                    if (y >= str2.length()) {
                        sb.append((CharSequence) str2, this.b, y);
                        int u = u(y);
                        if (u == -1) {
                            this.b = y;
                            sb.append((CharSequence) str2, 0, 0);
                            String sb2 = sb.toString();
                            sb.setLength(0);
                            return sb2;
                        }
                        y = u;
                        z = true;
                    }
                }
                int i = this.b;
                if (!z) {
                    str = str2.subSequence(i, y).toString();
                } else {
                    sb.append((CharSequence) str2, i, y);
                    String sb3 = sb.toString();
                    sb.setLength(0);
                    str = sb3;
                }
                this.b = y;
                return str;
            }
            m(this, "Expected beginning of the string, but got " + str2.charAt(y), 0, 6);
            throw null;
        }
        m(this, "EOF", y, 4);
        throw null;
    }

    public final void l(int i, String str, String str2) {
        String concat;
        String str3;
        str2.getClass();
        if (str2.length() == 0) {
            concat = "";
        } else {
            concat = "\n".concat(str2);
        }
        StringBuilder l = w50.l(str, " at path: ");
        l.append(((jr) this.c).n());
        l.append(concat);
        String sb = l.toString();
        ((String) this.f).getClass();
        String str4 = sb + "\nJSON input: " + ((Object) ezg.b(i, str3));
        if (i >= 0) {
            str4 = "Unexpected JSON token at offset " + i + ": " + str4;
        }
        throw new IllegalArgumentException(str4);
    }

    public final void n(byte b, boolean z) {
        String str;
        int i;
        String str2;
        String str3 = (String) this.f;
        if (b == 1) {
            str = "quotation mark '\"'";
        } else if (b == 2) {
            str = "string escape sequence '\\'";
        } else if (b == 4) {
            str = "comma ','";
        } else if (b == 5) {
            str = "colon ':'";
        } else if (b == 6) {
            str = "start of the object '{'";
        } else if (b == 7) {
            str = "end of the object '}'";
        } else if (b == 8) {
            str = "start of the array '['";
        } else if (b == 9) {
            str = "end of the array ']'";
        } else if (b == 10) {
            str = "end of the input";
        } else if (b == Byte.MAX_VALUE) {
            str = "invalid token";
        } else {
            str = "valid token";
        }
        int i2 = this.b;
        if (z) {
            i = i2 - 1;
        } else {
            i = i2;
        }
        if (i2 != str3.length() && i >= 0) {
            str2 = String.valueOf(str3.charAt(i));
        } else {
            str2 = "EOF";
        }
        m(this, w50.j("Expected ", str, ", but had '", str2, "' instead"), i, 4);
        throw null;
    }

    public final int o(int i, CharSequence charSequence) {
        char charAt = charSequence.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        m(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public final byte[] p(int i, int i2, int i3) {
        long j;
        cb8 cb8Var;
        int i4 = i;
        while (true) {
            if (i4 >= 0) {
                int i5 = i - i4;
                j = cb8.e(i4, i2 >> i5, i3 >> i5);
                if (Arrays.binarySearch((long[]) this.d, j) >= 0) {
                    break;
                }
                i4--;
            } else {
                j = -1;
                break;
            }
        }
        if (j < 0) {
            return null;
        }
        synchronized (((LruCache) this.f)) {
            cb8Var = (cb8) ((LruCache) this.f).get(Long.valueOf(j));
            if (cb8Var == null) {
                cb8Var = new cb8(((ay6) this.c).e(j));
                synchronized (((LruCache) this.f)) {
                    ((LruCache) this.f).put(Long.valueOf(j), cb8Var);
                }
            }
        }
        return cb8Var.a(i, i2, i3);
    }

    public final boolean q(wx6 wx6Var, int i) {
        if (Objects.equals(((as9[]) this.c)[i], ((as9[]) wx6Var.c)[i]) && Objects.equals(((ge4[]) this.d)[i], ((ge4[]) wx6Var.d)[i])) {
            return true;
        }
        return false;
    }

    public final boolean r(int i) {
        if (((as9[]) this.c)[i] != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((hu7) this.c);
                sb.append("\n ecLevel: ");
                sb.append((nb4) this.d);
                sb.append("\n version: ");
                sb.append((bje) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((n11) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((n11) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            case 5:
                return "JsonReader(source='" + ((Object) ((String) this.f)) + "', currentPosition=" + this.b + ')';
            default:
                return super.toString();
        }
    }

    public final int u(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public final synchronized void v(final o95 o95Var, final long j) {
        if (this.b > 0) {
            ((fke) this.e).f(new eke() {
                @Override
                public final void run() {
                    wx6 wx6Var = wx6.this;
                    ((n95) wx6Var.d).c((h95) wx6Var.c, o95Var, j);
                }
            }, true);
            this.b--;
        } else {
            ((ArrayDeque) this.f).add(new vvd(o95Var, j));
        }
    }

    public final void w(int i, int i2) {
        int[] iArr = (int[]) this.f;
        int i3 = i << 2;
        iArr[i3] = i2;
        iArr[i3 + 1] = i2;
        iArr[i3 + 2] = i2;
        iArr[i3 + 3] = i2;
    }

    public final synchronized void x() {
        if (!((ArrayDeque) this.f).isEmpty()) {
            ((ArrayDeque) this.f).add(new vvd(o95.e, Long.MIN_VALUE));
        } else {
            n95 n95Var = (n95) this.d;
            Objects.requireNonNull(n95Var);
            ((fke) this.e).f(new fh1(n95Var, (byte) 1), true);
        }
    }

    public final int y() {
        char charAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        String str = (String) this.f;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
            i++;
        }
        this.b = i;
        return i;
    }

    public final boolean z() {
        int y = y();
        String str = (String) this.f;
        if (y >= str.length() || y == -1 || str.charAt(y) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    @Override
    public final void M(o95 o95Var) {
    }

    @Override
    public final void b(ywd ywdVar, of4 of4Var, vae vaeVar) {
    }

    public wx6() {
        this.a = (byte) 4;
    }

    public wx6(int i) {
        this.a = (byte) 2;
        this.b = i;
        int i2 = i << 3;
        this.c = new float[i2];
        this.d = new float[i2];
        this.e = new short[i * 6];
        this.f = new int[i << 2];
        for (short s = 0; s < i; s = (short) (s + 1)) {
            int i3 = s * 6;
            int i4 = s << 2;
            short[] sArr = (short[]) this.e;
            short s2 = (short) i4;
            sArr[i3] = s2;
            sArr[i3 + 1] = (short) (i4 + 1);
            short s3 = (short) (i4 + 2);
            sArr[i3 + 2] = s3;
            sArr[i3 + 3] = s3;
            sArr[i3 + 4] = (short) (i4 + 3);
            sArr[i3 + 5] = s2;
        }
    }

    public wx6(h95 h95Var, n95 n95Var, fke fkeVar) {
        this.a = (byte) 3;
        this.c = h95Var;
        this.d = n95Var;
        this.e = fkeVar;
        this.f = new ArrayDeque();
    }

    public wx6(as9[] as9VarArr, ge4[] ge4VarArr, g6e g6eVar, t35 t35Var) {
        this.a = (byte) 1;
        i4h.f(as9VarArr.length == ge4VarArr.length);
        this.c = as9VarArr;
        this.d = (ge4[]) ge4VarArr.clone();
        this.e = g6eVar;
        this.f = t35Var;
        this.b = as9VarArr.length;
    }

    public wx6(String str) {
        this.a = (byte) 5;
        str.getClass();
        jr jrVar = new jr((byte) 7, false);
        jrVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        jrVar.d = iArr;
        jrVar.b = -1;
        this.c = jrVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public wx6(tae taeVar, int i) {
        this.a = (byte) 7;
        this.f = taeVar;
        this.c = new xg1(5, new byte[5]);
        this.d = new SparseArray();
        this.e = new SparseIntArray();
        this.b = i;
    }

    public wx6(fmd fmdVar, dmd[] dmdVarArr) {
        this.a = (byte) 6;
        this.f = fmdVar;
        int length = dmdVarArr.length;
        this.c = new dmd[length];
        this.b = length - 1;
        int e = fmdVar.e() + 1;
        dmd[][] dmdVarArr2 = new dmd[e];
        int[] iArr = new int[e];
        for (dmd dmdVar : dmdVarArr) {
            int i = dmdVar.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < e; i2++) {
            dmdVarArr2[i2] = new dmd[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (dmd dmdVar2 : dmdVarArr) {
            int i3 = dmdVar2.a.a;
            dmd[] dmdVarArr3 = dmdVarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            dmdVarArr3[i4] = dmdVar2;
        }
        this.d = dmdVarArr2;
        this.e = new int[((fmd) this.f).e() + 1];
    }
}
