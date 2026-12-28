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
public final class zie implements uv7 {
    public int H;
    public int I;
    public TLRPC.TL_theme J;
    public boolean K;
    public String L;
    public String M;
    public p3c N;
    public p3c O;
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
    public vie m0;
    public boolean n;
    public int n0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public zie(zie zieVar) {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
        this.a = zieVar.a;
        this.b = zieVar.b;
        this.c = zieVar.c;
        this.d = zieVar.d;
        this.e = zieVar.e;
        this.f = zieVar.f;
        this.h = zieVar.h;
        this.n = zieVar.n;
        this.r = zieVar.r;
        this.s = zieVar.s;
        this.w = zieVar.w;
        this.x = zieVar.x;
        this.y = zieVar.y;
        this.H = zieVar.H;
        this.I = zieVar.I;
        this.J = zieVar.J;
        this.K = zieVar.K;
        this.L = zieVar.L;
        this.M = zieVar.M;
        this.N = zieVar.N;
        this.O = zieVar.O;
        this.P = zieVar.P;
        this.Q = zieVar.Q;
        this.R = zieVar.R;
        this.S = zieVar.S;
        this.T = zieVar.T;
        this.U = zieVar.U;
        this.V = zieVar.V;
        this.W = zieVar.W;
        this.X = zieVar.X;
        this.Y = zieVar.Y;
        this.Z = zieVar.Z;
        this.a0 = zieVar.a0;
        this.b0 = zieVar.b0;
        this.c0 = zieVar.c0;
        this.d0 = zieVar.d0;
        this.e0 = zieVar.e0;
        this.f0 = zieVar.f0;
        this.g0 = zieVar.g0;
        this.j0 = zieVar.j0;
        this.k0 = zieVar.k0;
        this.l0 = zieVar.l0;
        this.m0 = zieVar.m0;
    }

    public static boolean a(yie yieVar, hsc hscVar) {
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
        t1d t1dVar;
        if (hscVar.message_colors.size() > 0) {
            i = hscVar.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        if (hscVar.message_colors.size() > 1) {
            i2 = hscVar.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        if (i == i2) {
            i2 = 0;
        }
        if (hscVar.message_colors.size() > 2) {
            i3 = hscVar.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        if (hscVar.message_colors.size() > 3) {
            i4 = hscVar.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        s1d s1dVar = hscVar.wallpaper;
        if (s1dVar != null && (t1dVar = s1dVar.settings) != null) {
            i5 = aje.a1(t1dVar.background_color);
            int i7 = hscVar.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = aje.a1(i7);
            }
            int i8 = hscVar.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = aje.a1(i8);
            }
            int i9 = hscVar.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = aje.a1(i9);
            }
            i6 = nm.u1(hscVar.wallpaper.settings.rotation, false);
            z = false;
            s1d s1dVar2 = hscVar.wallpaper;
            z2 = true;
            if (!(s1dVar2 instanceof x1d) && s1dVar2.pattern) {
                str = s1dVar2.slug;
                f = s1dVar2.settings.intensity / 100.0f;
                long j4 = j2;
                if (hscVar.accent_color != yieVar.c && hscVar.outbox_accent_color == yieVar.d && i == yieVar.e && i2 == yieVar.f && i3 == yieVar.g && i4 == yieVar.h && hscVar.message_colors_animated == yieVar.i && i5 == yieVar.j && j == yieVar.k && j4 == yieVar.l && j3 == yieVar.m && i6 == yieVar.n && TextUtils.equals(str, yieVar.o) && Math.abs(f - yieVar.p) < 0.001d) {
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
        if (hscVar.accent_color != yieVar.c) {
        }
        return z;
    }

    public static zie e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            zie zieVar = new zie();
            zieVar.a = jSONObject.getString("name");
            zieVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                zieVar.I = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.w(jSONObject.getString("info")));
                zieVar.J = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                zieVar.K = jSONObject.getBoolean("loaded");
            }
            return zieVar;
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }

    public static zie f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        zie zieVar = new zie();
        zieVar.a = split[0];
        zieVar.b = split[1];
        return zieVar;
    }

    public static void g(yie yieVar, hsc hscVar) {
        int i;
        int i2;
        int i3;
        int i4;
        t1d t1dVar;
        int i5;
        yieVar.c = hscVar.accent_color;
        yieVar.d = hscVar.outbox_accent_color;
        if (hscVar.message_colors.size() > 0) {
            i = hscVar.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        yieVar.e = i;
        if (hscVar.message_colors.size() > 1) {
            i2 = hscVar.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        yieVar.f = i2;
        if (yieVar.e == i2) {
            yieVar.f = 0;
        }
        if (hscVar.message_colors.size() > 2) {
            i3 = hscVar.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        yieVar.g = i3;
        if (hscVar.message_colors.size() > 3) {
            i4 = hscVar.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        yieVar.h = i4;
        yieVar.i = hscVar.message_colors_animated;
        s1d s1dVar = hscVar.wallpaper;
        if (s1dVar != null && (t1dVar = s1dVar.settings) != null) {
            if (t1dVar.background_color == 0) {
                yieVar.j = 4294967296L;
            } else {
                yieVar.j = aje.a1(i5);
            }
            t1d t1dVar2 = hscVar.wallpaper.settings;
            if ((t1dVar2.flags & 16) != 0 && t1dVar2.second_background_color == 0) {
                yieVar.k = 4294967296L;
            } else {
                yieVar.k = aje.a1(t1dVar2.second_background_color);
            }
            t1d t1dVar3 = hscVar.wallpaper.settings;
            if ((t1dVar3.flags & 32) != 0 && t1dVar3.third_background_color == 0) {
                yieVar.l = 4294967296L;
            } else {
                yieVar.l = aje.a1(t1dVar3.third_background_color);
            }
            t1d t1dVar4 = hscVar.wallpaper.settings;
            if ((t1dVar4.flags & 64) != 0 && t1dVar4.fourth_background_color == 0) {
                yieVar.m = 4294967296L;
            } else {
                yieVar.m = aje.a1(t1dVar4.fourth_background_color);
            }
            yieVar.n = nm.u1(hscVar.wallpaper.settings.rotation, false);
            s1d s1dVar2 = hscVar.wallpaper;
            if (!(s1dVar2 instanceof x1d) && s1dVar2.pattern) {
                yieVar.o = s1dVar2.slug;
                t1d t1dVar5 = s1dVar2.settings;
                yieVar.p = t1dVar5.intensity / 100.0f;
                yieVar.q = t1dVar5.motion;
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
                    X0 = wn7.g(this.r, this.s, i, this.x);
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
            return wsf.c(h1, compressFormat, new File(str));
        } catch (Throwable th) {
            tg4.g(th, true);
            return false;
        }
    }

    public final yie c(long j, hsc hscVar, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.h0;
            yie yieVar = (yie) longSparseArray.get(j);
            if (yieVar != null) {
                return yieVar;
            }
            int i2 = this.i0 + 1;
            this.i0 = i2;
            yie yieVar2 = new yie();
            g(yieVar2, hscVar);
            yieVar2.b = this;
            yieVar2.a = i2;
            yieVar2.r = tL_theme;
            yieVar2.t = i;
            longSparseArray.put(i2, yieVar2);
            return yieVar2;
        }
        yie yieVar3 = (yie) this.g0.get(j);
        if (yieVar3 != null) {
            return yieVar3;
        }
        int i3 = this.j0 + 1;
        this.j0 = i3;
        yie yieVar4 = new yie();
        g(yieVar4, hscVar);
        yieVar4.b = this;
        yieVar4.a = i3;
        yieVar4.r = tL_theme;
        yieVar4.t = i;
        this.e0.put(i3, yieVar4);
        this.f0.add(0, yieVar4);
        aje.J1(this);
        this.g0.put(j, yieVar4);
        return yieVar4;
    }

    public final yie d(TLRPC.TL_theme tL_theme, int i, int i2) {
        hsc hscVar = null;
        if (tL_theme == null) {
            return null;
        }
        if (i2 < tL_theme.settings.size()) {
            hscVar = tL_theme.settings.get(i2);
        }
        return c(tL_theme.id, hscVar, tL_theme, i, false);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.a2;
        if (i == i3 || i == yv7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.J;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.k0)) {
                    this.k0 = null;
                    Utilities.e.b(new oeb(this, (File) objArr[1], (byte) 22));
                } else if (str.equals(og4.t(null, this.J.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.J;
                        zie j0 = aje.j0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(j0.I).sendRequest(tLMethod, new ata(this, j0, (byte) 16));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(yie yieVar, boolean z) {
        String q;
        String k;
        if (yieVar == null) {
            yieVar = i(false);
        }
        if (yieVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                k = emb.k(sb, yieVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                k = emb.k(sb2, yieVar.a, "_wp");
            }
            return k + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            q = rh4.q(str2, "_wp_o");
        } else {
            q = rh4.q(str2, "_wp");
        }
        return q + Utilities.b.nextInt() + ".jpg";
    }

    public final yie i(boolean z) {
        yie yieVar;
        if (this.f0 == null || (yieVar = (yie) this.e0.get(this.c0)) == null) {
            return null;
        }
        if (z) {
            int i = this.j0 + 1;
            this.j0 = i;
            yie yieVar2 = new yie();
            yieVar2.c = yieVar.c;
            yieVar2.d = yieVar.d;
            yieVar2.e = yieVar.e;
            yieVar2.f = yieVar.f;
            yieVar2.g = yieVar.g;
            yieVar2.h = yieVar.h;
            yieVar2.i = yieVar.i;
            yieVar2.j = yieVar.j;
            yieVar2.k = yieVar.k;
            yieVar2.l = yieVar.l;
            yieVar2.m = yieVar.m;
            yieVar2.n = yieVar.n;
            yieVar2.o = yieVar.o;
            yieVar2.p = yieVar.p;
            yieVar2.q = yieVar.q;
            yieVar2.b = this;
            vie vieVar = this.m0;
            if (vieVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = vieVar.c;
                obj.d = vieVar.d;
                obj.e = vieVar.e;
                obj.f = vieVar.f;
                obj.g = vieVar.g;
                obj.h = vieVar.h;
                obj.i = vieVar.i;
                obj.j = vieVar.j;
                obj.k = vieVar.k;
                obj.p = this;
                obj.q = yieVar2;
                if (!TextUtils.isEmpty(vieVar.a)) {
                    try {
                        File e = wsf.e(vieVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        wsf.a(e, wsf.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        tg4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(vieVar.b)) {
                    if (!vieVar.b.equals(vieVar.a)) {
                        try {
                            File e3 = wsf.e(vieVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            wsf.a(e3, wsf.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            tg4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                yieVar2.y = obj;
            }
            this.d0 = this.c0;
            yieVar2.a = i;
            this.c0 = i;
            this.m0 = yieVar2.y;
            this.e0.put(i, yieVar2);
            this.f0.add(0, yieVar2);
            aje.J1(this);
            return yieVar2;
        }
        return yieVar;
    }

    public final int j(int i) {
        yie yieVar = (yie) this.e0.get(i);
        if (yieVar != null) {
            return yieVar.c;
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
            return ki6.M0(2131743635, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return ki6.M0(2131743632, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return ki6.M0(2131743636, null);
        }
        if ("Day".equals(this.a)) {
            return ki6.M0(2131743631, null);
        }
        if ("Night".equals(this.a)) {
            return ki6.M0(2131743624, null);
        }
        TLRPC.TL_theme tL_theme = this.J;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.W && this.c0 == aje.n) {
            return -3155485;
        }
        return this.P;
    }

    public final int n() {
        if (this.W && this.c0 == aje.n) {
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
            aje.D(aje.T0(new File(this.b), null, new String[1]), this);
        }
        if (this.n0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, yie yieVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                vie vieVar = new vie();
                vieVar.a = jSONObject.getString("wall");
                vieVar.b = jSONObject.getString("owall");
                vieVar.d = jSONObject.getInt("pColor");
                vieVar.e = jSONObject.getInt("pGrColor");
                vieVar.f = jSONObject.optInt("pGrColor2");
                vieVar.g = jSONObject.optInt("pGrColor3");
                vieVar.h = jSONObject.getInt("pGrAngle");
                vieVar.c = jSONObject.getString("wallSlug");
                vieVar.i = jSONObject.getBoolean("wBlur");
                vieVar.j = jSONObject.getBoolean("wMotion");
                vieVar.k = (float) jSONObject.getDouble("pIntensity");
                vieVar.p = this;
                vieVar.q = yieVar;
                if (yieVar != null) {
                    yieVar.y = vieVar;
                } else {
                    this.m0 = vieVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    vieVar.c = "d";
                }
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.f0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f0.size();
            for (int i = 0; i < size; i++) {
                yie yieVar = (yie) this.f0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, yieVar, emb.k(sb, yieVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, h50.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.K = true;
        this.X = false;
        aje.x1(true, false);
        if (this == aje.I && aje.M == null) {
            if (this != aje.J) {
                z = false;
            }
            aje.K1(this, z, -1, null);
        }
    }

    public final void s() {
        yv7.f(this.I).n(this, yv7.a2);
        yv7.f(this.I).n(this, yv7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.a0 = iArr.length;
        this.f0 = new ArrayList();
        this.e0 = new SparseArray();
        this.g0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            yie yieVar = new yie();
            yieVar.a = iArr8[i];
            if (aje.k1(yieVar)) {
                yieVar.z = true;
            }
            yieVar.c = iArr[i];
            yieVar.b = this;
            yieVar.e = iArr2[i];
            yieVar.f = iArr3[i];
            long j = iArr4[i];
            yieVar.j = j;
            boolean z = this.W;
            if (z && yieVar.a == aje.n) {
                yieVar.j = 4294967296L;
            } else {
                yieVar.j = j;
            }
            if (z && yieVar.a == aje.n) {
                yieVar.k = 4294967296L;
            } else {
                yieVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && yieVar.a == aje.n) {
                    yieVar.l = 4294967296L;
                } else {
                    yieVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && yieVar.a == aje.n) {
                    yieVar.m = 4294967296L;
                } else {
                    yieVar.m = iArr7[i];
                }
            }
            yieVar.p = iArr10[i] / 100.0f;
            yieVar.n = iArr9[i];
            yieVar.o = strArr[i];
            if ((aje.k1(yieVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                yieVar.e = -14316059;
                yieVar.f = -12422433;
                yieVar.g = -8304937;
                yieVar.h = -6340950;
                if (this.a.equals("Night")) {
                    yieVar.p = -0.57f;
                    yieVar.j = -9666650L;
                    yieVar.k = -13749173L;
                    yieVar.l = -8883033L;
                    yieVar.m = -13421992L;
                }
            }
            this.e0.put(yieVar.a, yieVar);
            this.f0.add(yieVar);
        }
        this.b0 = ((yie) this.e0.get(0)).c;
    }

    public final void u(int i) {
        this.c0 = i;
        yie i2 = i(false);
        if (i2 != null) {
            this.m0 = i2.y;
        }
    }

    public final void v(vie vieVar) {
        if (this.m0 != vieVar) {
            yie i = i(false);
            vie vieVar2 = this.m0;
            if (vieVar2 != null) {
                vieVar2.a();
            }
            if (vieVar != null) {
                vieVar.q = i;
                vieVar.p = this;
                vieVar.c();
            }
            this.m0 = vieVar;
            if (i != null) {
                i.y = vieVar;
            }
        }
    }

    public zie() {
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
