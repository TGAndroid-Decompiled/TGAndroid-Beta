package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xle implements ax7 {
    public int H;
    public int I;
    public TLRPC.TL_theme J;
    public boolean K;
    public String L;
    public String M;
    public g6c N;
    public g6c O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public byte Z;
    public String a;
    public int a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public int d0;
    public String e;
    public SparseArray e0;
    public boolean f;
    public ArrayList f0;
    public LongSparseArray g0;
    public boolean h;
    public final LongSparseArray h0;
    public int i0;
    public int j0;
    public String k0;
    public String l0;
    public tle m0;
    public boolean n;
    public int n0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public xle(xle xleVar) {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
        this.a = xleVar.a;
        this.b = xleVar.b;
        this.c = xleVar.c;
        this.d = xleVar.d;
        this.e = xleVar.e;
        this.f = xleVar.f;
        this.h = xleVar.h;
        this.n = xleVar.n;
        this.r = xleVar.r;
        this.s = xleVar.s;
        this.w = xleVar.w;
        this.x = xleVar.x;
        this.y = xleVar.y;
        this.H = xleVar.H;
        this.I = xleVar.I;
        this.J = xleVar.J;
        this.K = xleVar.K;
        this.L = xleVar.L;
        this.M = xleVar.M;
        this.N = xleVar.N;
        this.O = xleVar.O;
        this.P = xleVar.P;
        this.Q = xleVar.Q;
        this.R = xleVar.R;
        this.S = xleVar.S;
        this.T = xleVar.T;
        this.U = xleVar.U;
        this.V = xleVar.V;
        this.W = xleVar.W;
        this.X = xleVar.X;
        this.Y = xleVar.Y;
        this.Z = xleVar.Z;
        this.a0 = xleVar.a0;
        this.b0 = xleVar.b0;
        this.c0 = xleVar.c0;
        this.d0 = xleVar.d0;
        this.e0 = xleVar.e0;
        this.f0 = xleVar.f0;
        this.g0 = xleVar.g0;
        this.j0 = xleVar.j0;
        this.k0 = xleVar.k0;
        this.l0 = xleVar.l0;
        this.m0 = xleVar.m0;
    }

    public static boolean a(wle wleVar, avc avcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        long j;
        long j2;
        long j3;
        int i5;
        int i6;
        String str;
        float f;
        n4d n4dVar;
        if (avcVar.message_colors.size() > 0) {
            i = avcVar.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        if (avcVar.message_colors.size() > 1) {
            i2 = avcVar.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        if (i == i2) {
            i2 = 0;
        }
        if (avcVar.message_colors.size() > 2) {
            i3 = avcVar.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        if (avcVar.message_colors.size() > 3) {
            i4 = avcVar.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        m4d m4dVar = avcVar.wallpaper;
        if (m4dVar != null && (n4dVar = m4dVar.settings) != null) {
            i5 = yle.a1(n4dVar.background_color);
            int i7 = avcVar.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = yle.a1(i7);
            }
            int i8 = avcVar.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = yle.a1(i8);
            }
            int i9 = avcVar.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = yle.a1(i9);
            }
            i6 = nm.u1(avcVar.wallpaper.settings.rotation, false);
            z = false;
            m4d m4dVar2 = avcVar.wallpaper;
            z2 = true;
            if (!(m4dVar2 instanceof r4d) && m4dVar2.pattern) {
                str = m4dVar2.slug;
                f = m4dVar2.settings.intensity / 100.0f;
                long j4 = j2;
                if (avcVar.accent_color != wleVar.c && avcVar.outbox_accent_color == wleVar.d && i == wleVar.e && i2 == wleVar.f && i3 == wleVar.g && i4 == wleVar.h && avcVar.message_colors_animated == wleVar.i && i5 == wleVar.j && j == wleVar.k && j4 == wleVar.l && j3 == wleVar.m && i6 == wleVar.n && TextUtils.equals(str, wleVar.o) && Math.abs(f - wleVar.p) < 0.001d) {
                    return z2;
                }
                return z;
            }
        } else {
            z = false;
            z2 = true;
            j = 0;
            j2 = 0;
            j3 = 0;
            i5 = 0;
            i6 = 0;
        }
        str = null;
        f = 0.0f;
        long j42 = j2;
        if (avcVar.accent_color != wleVar.c) {
        }
        return z;
    }

    public static xle e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            xle xleVar = new xle();
            xleVar.a = jSONObject.getString("name");
            xleVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                xleVar.I = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.w(jSONObject.getString("info")));
                xleVar.J = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                xleVar.K = jSONObject.getBoolean("loaded");
            }
            return xleVar;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public static xle f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        xle xleVar = new xle();
        xleVar.a = split[0];
        xleVar.b = split[1];
        return xleVar;
    }

    public static void g(wle wleVar, avc avcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        n4d n4dVar;
        int i5;
        wleVar.c = avcVar.accent_color;
        wleVar.d = avcVar.outbox_accent_color;
        if (avcVar.message_colors.size() > 0) {
            i = avcVar.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        wleVar.e = i;
        if (avcVar.message_colors.size() > 1) {
            i2 = avcVar.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        wleVar.f = i2;
        if (wleVar.e == i2) {
            wleVar.f = 0;
        }
        if (avcVar.message_colors.size() > 2) {
            i3 = avcVar.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        wleVar.g = i3;
        if (avcVar.message_colors.size() > 3) {
            i4 = avcVar.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        wleVar.h = i4;
        wleVar.i = avcVar.message_colors_animated;
        m4d m4dVar = avcVar.wallpaper;
        if (m4dVar != null && (n4dVar = m4dVar.settings) != null) {
            if (n4dVar.background_color == 0) {
                wleVar.j = 4294967296L;
            } else {
                wleVar.j = yle.a1(i5);
            }
            n4d n4dVar2 = avcVar.wallpaper.settings;
            if ((n4dVar2.flags & 16) != 0 && n4dVar2.second_background_color == 0) {
                wleVar.k = 4294967296L;
            } else {
                wleVar.k = yle.a1(n4dVar2.second_background_color);
            }
            n4d n4dVar3 = avcVar.wallpaper.settings;
            if ((n4dVar3.flags & 32) != 0 && n4dVar3.third_background_color == 0) {
                wleVar.l = 4294967296L;
            } else {
                wleVar.l = yle.a1(n4dVar3.third_background_color);
            }
            n4d n4dVar4 = avcVar.wallpaper.settings;
            if ((n4dVar4.flags & 64) != 0 && n4dVar4.fourth_background_color == 0) {
                wleVar.m = 4294967296L;
            } else {
                wleVar.m = yle.a1(n4dVar4.fourth_background_color);
            }
            wleVar.n = nm.u1(avcVar.wallpaper.settings.rotation, false);
            m4d m4dVar2 = avcVar.wallpaper;
            if (!(m4dVar2 instanceof r4d) && m4dVar2.pattern) {
                wleVar.o = m4dVar2.slug;
                n4d n4dVar5 = m4dVar2.settings;
                wleVar.p = n4dVar5.intensity / 100.0f;
                wleVar.q = n4dVar5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int X0;
        try {
            Bitmap h1 = nm.h1(nm.M(640.0f), nm.M(360.0f), file.getAbsolutePath(), null, 0);
            if (h1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(h1.getWidth(), h1.getHeight(), h1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    X0 = bp7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        X0 = nm.y0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(wf0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        X0 = nm.X0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(X0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.H / 100.0f) * 255.0f));
                canvas.drawBitmap(h1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                h1 = createBitmap;
            }
            if (this.h) {
                h1 = Utilities.e(h1);
            }
            if (this.w != 0) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
            return qwf.c(h1, compressFormat, new File(str));
        } catch (Throwable th) {
            ug4.g(th, true);
            return false;
        }
    }

    public final wle c(long j, avc avcVar, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.h0;
            wle wleVar = (wle) longSparseArray.get(j);
            if (wleVar != null) {
                return wleVar;
            }
            int i2 = this.i0 + 1;
            this.i0 = i2;
            wle wleVar2 = new wle();
            g(wleVar2, avcVar);
            wleVar2.b = this;
            wleVar2.a = i2;
            wleVar2.r = tL_theme;
            wleVar2.t = i;
            longSparseArray.put(i2, wleVar2);
            return wleVar2;
        }
        wle wleVar3 = (wle) this.g0.get(j);
        if (wleVar3 != null) {
            return wleVar3;
        }
        int i3 = this.j0 + 1;
        this.j0 = i3;
        wle wleVar4 = new wle();
        g(wleVar4, avcVar);
        wleVar4.b = this;
        wleVar4.a = i3;
        wleVar4.r = tL_theme;
        wleVar4.t = i;
        this.e0.put(i3, wleVar4);
        this.f0.add(0, wleVar4);
        yle.J1(this);
        this.g0.put(j, wleVar4);
        return wleVar4;
    }

    public final wle d(TLRPC.TL_theme tL_theme, int i, int i2) {
        avc avcVar = null;
        if (tL_theme == null) {
            return null;
        }
        if (i2 < tL_theme.settings.size()) {
            avcVar = tL_theme.settings.get(i2);
        }
        return c(tL_theme.id, avcVar, tL_theme, i, false);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.a2;
        if (i == i3 || i == ex7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.J;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.k0)) {
                    this.k0 = null;
                    Utilities.e.b(new ufb(this, (File) objArr[1], (byte) 27));
                } else if (str.equals(pg4.t(null, this.J.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.J;
                        xle j0 = yle.j0(file, tL_theme2.title, tL_theme2);
                        if (j0 != null && j0.c != null && !new File(j0.c).exists()) {
                            this.r = j0.r;
                            this.s = j0.s;
                            this.w = j0.w;
                            this.x = j0.x;
                            this.y = j0.y;
                            this.h = j0.h;
                            this.H = j0.H;
                            this.l0 = j0.c;
                            ?? tLMethod = new TLMethod();
                            ?? tLObject = new TLObject();
                            tLObject.slug = j0.e;
                            tLMethod.wallpaper = tLObject;
                            ConnectionsManager.getInstance(j0.I).sendRequest(tLMethod, new sua(this, j0, (byte) 17));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(wle wleVar, boolean z) {
        String q;
        String k;
        if (wleVar == null) {
            wleVar = i(false);
        }
        if (wleVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                k = mob.k(sb, wleVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                k = mob.k(sb2, wleVar.a, "_wp");
            }
            return k + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            q = sh4.q(str2, "_wp_o");
        } else {
            q = sh4.q(str2, "_wp");
        }
        return q + Utilities.b.nextInt() + ".jpg";
    }

    public final wle i(boolean z) {
        wle wleVar;
        if (this.f0 == null || (wleVar = (wle) this.e0.get(this.c0)) == null) {
            return null;
        }
        if (z) {
            int i = this.j0 + 1;
            this.j0 = i;
            wle wleVar2 = new wle();
            wleVar2.c = wleVar.c;
            wleVar2.d = wleVar.d;
            wleVar2.e = wleVar.e;
            wleVar2.f = wleVar.f;
            wleVar2.g = wleVar.g;
            wleVar2.h = wleVar.h;
            wleVar2.i = wleVar.i;
            wleVar2.j = wleVar.j;
            wleVar2.k = wleVar.k;
            wleVar2.l = wleVar.l;
            wleVar2.m = wleVar.m;
            wleVar2.n = wleVar.n;
            wleVar2.o = wleVar.o;
            wleVar2.p = wleVar.p;
            wleVar2.q = wleVar.q;
            wleVar2.b = this;
            tle tleVar = this.m0;
            if (tleVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = tleVar.c;
                obj.d = tleVar.d;
                obj.e = tleVar.e;
                obj.f = tleVar.f;
                obj.g = tleVar.g;
                obj.h = tleVar.h;
                obj.i = tleVar.i;
                obj.j = tleVar.j;
                obj.k = tleVar.k;
                obj.p = this;
                obj.q = wleVar2;
                if (!TextUtils.isEmpty(tleVar.a)) {
                    try {
                        File e = qwf.e(tleVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        qwf.a(e, qwf.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        ug4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(tleVar.b)) {
                    if (!tleVar.b.equals(tleVar.a)) {
                        try {
                            File e3 = qwf.e(tleVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            qwf.a(e3, qwf.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            ug4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                wleVar2.y = obj;
            }
            this.d0 = this.c0;
            wleVar2.a = i;
            this.c0 = i;
            this.m0 = wleVar2.y;
            this.e0.put(i, wleVar2);
            this.f0.add(0, wleVar2);
            yle.J1(this);
            return wleVar2;
        }
        return wleVar;
    }

    public final int j(int i) {
        wle wleVar = (wle) this.e0.get(i);
        if (wleVar != null) {
            return wleVar.c;
        }
        return 0;
    }

    public final String k() {
        if (this.J != null) {
            return "remote" + this.J.id;
        }
        return this.a;
    }

    public final String l() {
        if ("Blue".equals(this.a)) {
            return fj6.M0(2131743601, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return fj6.M0(2131743598, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return fj6.M0(2131743602, null);
        }
        if ("Day".equals(this.a)) {
            return fj6.M0(2131743597, null);
        }
        if ("Night".equals(this.a)) {
            return fj6.M0(2131743590, null);
        }
        TLRPC.TL_theme tL_theme = this.J;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.W && this.c0 == yle.n) {
            return -3155485;
        }
        return this.P;
    }

    public final int n() {
        if (this.W && this.c0 == yle.n) {
            return -983328;
        }
        return this.V;
    }

    public final boolean o() {
        int i = this.n0;
        if (i != -1) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        if (!"Dark Blue".equals(this.a) && !"Night".equals(this.a)) {
            if ("Blue".equals(this.a) || "Arctic Blue".equals(this.a) || "Day".equals(this.a)) {
                this.n0 = 0;
            }
        } else {
            this.n0 = 1;
        }
        if (this.n0 == -1) {
            yle.D(yle.T0(new File(this.b), null, new String[1]), this);
        }
        if (this.n0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, wle wleVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                tle tleVar = new tle();
                tleVar.a = jSONObject.getString("wall");
                tleVar.b = jSONObject.getString("owall");
                tleVar.d = jSONObject.getInt("pColor");
                tleVar.e = jSONObject.getInt("pGrColor");
                tleVar.f = jSONObject.optInt("pGrColor2");
                tleVar.g = jSONObject.optInt("pGrColor3");
                tleVar.h = jSONObject.getInt("pGrAngle");
                tleVar.c = jSONObject.getString("wallSlug");
                tleVar.i = jSONObject.getBoolean("wBlur");
                tleVar.j = jSONObject.getBoolean("wMotion");
                tleVar.k = (float) jSONObject.getDouble("pIntensity");
                tleVar.p = this;
                tleVar.q = wleVar;
                if (wleVar != null) {
                    wleVar.y = tleVar;
                } else {
                    this.m0 = tleVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    tleVar.c = "d";
                }
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.f0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f0.size();
            for (int i = 0; i < size; i++) {
                wle wleVar = (wle) this.f0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, wleVar, mob.k(sb, wleVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, h50.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.K = true;
        this.X = false;
        yle.x1(true, false);
        if (this == yle.I && yle.M == null) {
            if (this != yle.J) {
                z = false;
            }
            yle.K1(this, z, -1, null);
        }
    }

    public final void s() {
        ex7.f(this.I).n(this, ex7.a2);
        ex7.f(this.I).n(this, ex7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.a0 = iArr.length;
        this.f0 = new ArrayList();
        this.e0 = new SparseArray();
        this.g0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            wle wleVar = new wle();
            wleVar.a = iArr8[i];
            if (yle.k1(wleVar)) {
                wleVar.z = true;
            }
            wleVar.c = iArr[i];
            wleVar.b = this;
            wleVar.e = iArr2[i];
            wleVar.f = iArr3[i];
            long j = iArr4[i];
            wleVar.j = j;
            boolean z = this.W;
            if (z && wleVar.a == yle.n) {
                wleVar.j = 4294967296L;
            } else {
                wleVar.j = j;
            }
            if (z && wleVar.a == yle.n) {
                wleVar.k = 4294967296L;
            } else {
                wleVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && wleVar.a == yle.n) {
                    wleVar.l = 4294967296L;
                } else {
                    wleVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && wleVar.a == yle.n) {
                    wleVar.m = 4294967296L;
                } else {
                    wleVar.m = iArr7[i];
                }
            }
            wleVar.p = iArr10[i] / 100.0f;
            wleVar.n = iArr9[i];
            wleVar.o = strArr[i];
            if ((yle.k1(wleVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                wleVar.e = -14316059;
                wleVar.f = -12422433;
                wleVar.g = -8304937;
                wleVar.h = -6340950;
                if (this.a.equals("Night")) {
                    wleVar.p = -0.57f;
                    wleVar.j = -9666650L;
                    wleVar.k = -13749173L;
                    wleVar.l = -8883033L;
                    wleVar.m = -13421992L;
                }
            }
            this.e0.put(wleVar.a, wleVar);
            this.f0.add(wleVar);
        }
        this.b0 = ((wle) this.e0.get(0)).c;
    }

    public final void u(int i) {
        this.c0 = i;
        wle i2 = i(false);
        if (i2 != null) {
            this.m0 = i2.y;
        }
    }

    public final void v(tle tleVar) {
        if (this.m0 != tleVar) {
            wle i = i(false);
            tle tleVar2 = this.m0;
            if (tleVar2 != null) {
                tleVar2.a();
            }
            if (tleVar != null) {
                tleVar.q = i;
                tleVar.p = this;
                tleVar.c();
            }
            this.m0 = tleVar;
            if (i != null) {
                i.y = tleVar;
            }
        }
    }

    public xle() {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
    }
}
