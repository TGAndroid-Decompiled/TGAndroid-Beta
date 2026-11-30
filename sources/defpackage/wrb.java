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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class wrb implements hq7 {
    public int E;
    public int F;
    public TLRPC.TL_theme G;
    public boolean H;
    public String I;
    public String J;
    public TLRPC.InputFile K;
    public TLRPC.InputFile L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public byte W;
    public int X;
    public int Y;
    public int Z;
    public String a;
    public int a0;
    public String b;
    public SparseArray b0;
    public String c;
    public ArrayList c0;
    public String d;
    public LongSparseArray d0;
    public String e;
    public final LongSparseArray e0;
    public boolean f;
    public int f0;
    public int g0;
    public boolean h;
    public String h0;
    public String i0;
    public srb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public wrb(wrb wrbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = wrbVar.a;
        this.b = wrbVar.b;
        this.c = wrbVar.c;
        this.d = wrbVar.d;
        this.e = wrbVar.e;
        this.f = wrbVar.f;
        this.h = wrbVar.h;
        this.n = wrbVar.n;
        this.r = wrbVar.r;
        this.s = wrbVar.s;
        this.w = wrbVar.w;
        this.x = wrbVar.x;
        this.y = wrbVar.y;
        this.E = wrbVar.E;
        this.F = wrbVar.F;
        this.G = wrbVar.G;
        this.H = wrbVar.H;
        this.I = wrbVar.I;
        this.J = wrbVar.J;
        this.K = wrbVar.K;
        this.L = wrbVar.L;
        this.M = wrbVar.M;
        this.N = wrbVar.N;
        this.O = wrbVar.O;
        this.P = wrbVar.P;
        this.Q = wrbVar.Q;
        this.R = wrbVar.R;
        this.S = wrbVar.S;
        this.T = wrbVar.T;
        this.U = wrbVar.U;
        this.V = wrbVar.V;
        this.W = wrbVar.W;
        this.X = wrbVar.X;
        this.Y = wrbVar.Y;
        this.Z = wrbVar.Z;
        this.a0 = wrbVar.a0;
        this.b0 = wrbVar.b0;
        this.c0 = wrbVar.c0;
        this.d0 = wrbVar.d0;
        this.g0 = wrbVar.g0;
        this.h0 = wrbVar.h0;
        this.i0 = wrbVar.i0;
        this.j0 = wrbVar.j0;
    }

    public static boolean a(vrb vrbVar, TLRPC.ThemeSettings themeSettings) {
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
        TLRPC.WallPaperSettings wallPaperSettings;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        if (i == i2) {
            i2 = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            i5 = xrb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = xrb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = xrb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = xrb.Y0(i9);
            }
            i6 = hl.r1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != vrbVar.c && themeSettings.outbox_accent_color == vrbVar.d && i == vrbVar.e && i2 == vrbVar.f && i3 == vrbVar.g && i4 == vrbVar.h && themeSettings.message_colors_animated == vrbVar.i && i5 == vrbVar.j && j == vrbVar.k && j4 == vrbVar.l && j3 == vrbVar.m && i6 == vrbVar.n && TextUtils.equals(str, vrbVar.o) && Math.abs(f - vrbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != vrbVar.c) {
        }
        return z;
    }

    public static wrb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            wrb wrbVar = new wrb();
            wrbVar.a = jSONObject.getString("name");
            wrbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                wrbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                wrbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                wrbVar.H = jSONObject.getBoolean("loaded");
            }
            return wrbVar;
        } catch (Exception e) {
            ed4.g(e, true);
            return null;
        }
    }

    public static wrb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        wrb wrbVar = new wrb();
        wrbVar.a = split[0];
        wrbVar.b = split[1];
        return wrbVar;
    }

    public static void g(vrb vrbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        vrbVar.c = themeSettings.accent_color;
        vrbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        vrbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        vrbVar.f = i2;
        if (vrbVar.e == i2) {
            vrbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        vrbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        vrbVar.h = i4;
        vrbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                vrbVar.j = 4294967296L;
            } else {
                vrbVar.j = xrb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                vrbVar.k = 4294967296L;
            } else {
                vrbVar.k = xrb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                vrbVar.l = 4294967296L;
            } else {
                vrbVar.l = xrb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                vrbVar.m = 4294967296L;
            } else {
                vrbVar.m = xrb.Y0(wallPaperSettings4.fourth_background_color);
            }
            vrbVar.n = hl.r1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                vrbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                vrbVar.p = wallPaperSettings5.intensity / 100.0f;
                vrbVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int V0;
        try {
            Bitmap e1 = hl.e1(hl.M(640.0f), hl.M(360.0f), file.getAbsolutePath(), null, 0);
            if (e1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(e1.getWidth(), e1.getHeight(), e1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    V0 = sj7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        V0 = hl.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(yd0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        V0 = hl.V0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(V0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.E / 100.0f) * 255.0f));
                canvas.drawBitmap(e1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                e1 = createBitmap;
            }
            if (this.h) {
                e1 = Utilities.e(e1);
            }
            if (this.w != 0) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
            return tzc.c(e1, compressFormat, new File(str));
        } catch (Throwable th) {
            ed4.g(th, true);
            return false;
        }
    }

    public final vrb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            vrb vrbVar = (vrb) longSparseArray.get(j);
            if (vrbVar != null) {
                return vrbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            vrb vrbVar2 = new vrb();
            g(vrbVar2, themeSettings);
            vrbVar2.b = this;
            vrbVar2.a = i2;
            vrbVar2.r = tL_theme;
            vrbVar2.t = i;
            longSparseArray.put(i2, vrbVar2);
            return vrbVar2;
        }
        vrb vrbVar3 = (vrb) this.d0.get(j);
        if (vrbVar3 != null) {
            return vrbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        vrb vrbVar4 = new vrb();
        g(vrbVar4, themeSettings);
        vrbVar4.b = this;
        vrbVar4.a = i3;
        vrbVar4.r = tL_theme;
        vrbVar4.t = i;
        this.b0.put(i3, vrbVar4);
        this.c0.add(0, vrbVar4);
        xrb.H1(this);
        this.d0.put(j, vrbVar4);
        return vrbVar4;
    }

    public final vrb d(TLRPC.TL_theme tL_theme, int i, int i2) {
        TLRPC.ThemeSettings themeSettings = null;
        if (tL_theme == null) {
            return null;
        }
        if (i2 < tL_theme.settings.size()) {
            themeSettings = tL_theme.settings.get(i2);
        }
        return c(tL_theme.id, themeSettings, tL_theme, i, false);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.Y1;
        if (i == i3 || i == lq7.Z1) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.c(new pcb(this, (File) objArr[1], (byte) 9));
                } else if (str.equals(zc4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        wrb k0 = xrb.k0(file, tL_theme2.title, tL_theme2);
                        if (k0 != null && k0.c != null && !new File(k0.c).exists()) {
                            this.r = k0.r;
                            this.s = k0.s;
                            this.w = k0.w;
                            this.x = k0.x;
                            this.y = k0.y;
                            this.h = k0.h;
                            this.E = k0.E;
                            this.i0 = k0.c;
                            TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                            tL_inputWallPaperSlug.slug = k0.e;
                            getwallpaper.wallpaper = tL_inputWallPaperSlug;
                            ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new bwa(this, k0, (byte) 13));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(vrb vrbVar, boolean z) {
        String p;
        String k;
        if (vrbVar == null) {
            vrbVar = i(false);
        }
        if (vrbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                k = jl9.k(sb, vrbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                k = jl9.k(sb2, vrbVar.a, "_wp");
            }
            return k + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            p = se4.p(str2, "_wp_o");
        } else {
            p = se4.p(str2, "_wp");
        }
        return p + Utilities.b.nextInt() + ".jpg";
    }

    public final vrb i(boolean z) {
        vrb vrbVar;
        if (this.c0 == null || (vrbVar = (vrb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            vrb vrbVar2 = new vrb();
            vrbVar2.c = vrbVar.c;
            vrbVar2.d = vrbVar.d;
            vrbVar2.e = vrbVar.e;
            vrbVar2.f = vrbVar.f;
            vrbVar2.g = vrbVar.g;
            vrbVar2.h = vrbVar.h;
            vrbVar2.i = vrbVar.i;
            vrbVar2.j = vrbVar.j;
            vrbVar2.k = vrbVar.k;
            vrbVar2.l = vrbVar.l;
            vrbVar2.m = vrbVar.m;
            vrbVar2.n = vrbVar.n;
            vrbVar2.o = vrbVar.o;
            vrbVar2.p = vrbVar.p;
            vrbVar2.q = vrbVar.q;
            vrbVar2.b = this;
            srb srbVar = this.j0;
            if (srbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = srbVar.c;
                obj.d = srbVar.d;
                obj.e = srbVar.e;
                obj.f = srbVar.f;
                obj.g = srbVar.g;
                obj.h = srbVar.h;
                obj.i = srbVar.i;
                obj.j = srbVar.j;
                obj.k = srbVar.k;
                obj.p = this;
                obj.q = vrbVar2;
                if (!TextUtils.isEmpty(srbVar.a)) {
                    try {
                        File e = tzc.e(srbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        tzc.a(e, tzc.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        ed4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(srbVar.b)) {
                    if (!srbVar.b.equals(srbVar.a)) {
                        try {
                            File e3 = tzc.e(srbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            tzc.a(e3, tzc.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            ed4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                vrbVar2.y = obj;
            }
            this.a0 = this.Z;
            vrbVar2.a = i;
            this.Z = i;
            this.j0 = vrbVar2.y;
            this.b0.put(i, vrbVar2);
            this.c0.add(0, vrbVar2);
            xrb.H1(this);
            return vrbVar2;
        }
        return vrbVar;
    }

    public final int j(int i) {
        vrb vrbVar = (vrb) this.b0.get(i);
        if (vrbVar != null) {
            return vrbVar.c;
        }
        return 0;
    }

    public final String k() {
        if (this.G != null) {
            return "remote" + this.G.id;
        }
        return this.a;
    }

    public final String l() {
        if ("Blue".equals(this.a)) {
            return xd6.M0(2131743831, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return xd6.M0(2131743828, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return xd6.M0(2131743832, null);
        }
        if ("Day".equals(this.a)) {
            return xd6.M0(2131743827, null);
        }
        if ("Night".equals(this.a)) {
            return xd6.M0(2131743820, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == xrb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == xrb.n) {
            return -983328;
        }
        return this.S;
    }

    public final boolean o() {
        int i = this.k0;
        if (i != -1) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        if (!"Dark Blue".equals(this.a) && !"Night".equals(this.a)) {
            if ("Blue".equals(this.a) || "Arctic Blue".equals(this.a) || "Day".equals(this.a)) {
                this.k0 = 0;
            }
        } else {
            this.k0 = 1;
        }
        if (this.k0 == -1) {
            xrb.G(xrb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, vrb vrbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                srb srbVar = new srb();
                srbVar.a = jSONObject.getString("wall");
                srbVar.b = jSONObject.getString("owall");
                srbVar.d = jSONObject.getInt("pColor");
                srbVar.e = jSONObject.getInt("pGrColor");
                srbVar.f = jSONObject.optInt("pGrColor2");
                srbVar.g = jSONObject.optInt("pGrColor3");
                srbVar.h = jSONObject.getInt("pGrAngle");
                srbVar.c = jSONObject.getString("wallSlug");
                srbVar.i = jSONObject.getBoolean("wBlur");
                srbVar.j = jSONObject.getBoolean("wMotion");
                srbVar.k = (float) jSONObject.getDouble("pIntensity");
                srbVar.p = this;
                srbVar.q = vrbVar;
                if (vrbVar != null) {
                    vrbVar.y = srbVar;
                } else {
                    this.j0 = srbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    srbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            ed4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                vrb vrbVar = (vrb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, vrbVar, jl9.k(sb, vrbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, b00.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        xrb.w1(true, false);
        if (this == xrb.I && xrb.M == null) {
            if (this != xrb.J) {
                z = false;
            }
            xrb.I1(this, z, -1, null);
        }
    }

    public final void s() {
        lq7.f(this.F).n(this, lq7.Y1);
        lq7.f(this.F).n(this, lq7.Z1);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            vrb vrbVar = new vrb();
            vrbVar.a = iArr8[i];
            if (xrb.j1(vrbVar)) {
                vrbVar.z = true;
            }
            vrbVar.c = iArr[i];
            vrbVar.b = this;
            vrbVar.e = iArr2[i];
            vrbVar.f = iArr3[i];
            long j = iArr4[i];
            vrbVar.j = j;
            boolean z = this.T;
            if (z && vrbVar.a == xrb.n) {
                vrbVar.j = 4294967296L;
            } else {
                vrbVar.j = j;
            }
            if (z && vrbVar.a == xrb.n) {
                vrbVar.k = 4294967296L;
            } else {
                vrbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && vrbVar.a == xrb.n) {
                    vrbVar.l = 4294967296L;
                } else {
                    vrbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && vrbVar.a == xrb.n) {
                    vrbVar.m = 4294967296L;
                } else {
                    vrbVar.m = iArr7[i];
                }
            }
            vrbVar.p = iArr10[i] / 100.0f;
            vrbVar.n = iArr9[i];
            vrbVar.o = strArr[i];
            if ((xrb.j1(vrbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                vrbVar.e = -14316059;
                vrbVar.f = -12422433;
                vrbVar.g = -8304937;
                vrbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    vrbVar.p = -0.57f;
                    vrbVar.j = -9666650L;
                    vrbVar.k = -13749173L;
                    vrbVar.l = -8883033L;
                    vrbVar.m = -13421992L;
                }
            }
            this.b0.put(vrbVar.a, vrbVar);
            this.c0.add(vrbVar);
        }
        this.Y = ((vrb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        vrb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(srb srbVar) {
        if (this.j0 != srbVar) {
            vrb i = i(false);
            srb srbVar2 = this.j0;
            if (srbVar2 != null) {
                srbVar2.a();
            }
            if (srbVar != null) {
                srbVar.q = i;
                srbVar.p = this;
                srbVar.c();
            }
            this.j0 = srbVar;
            if (i != null) {
                i.y = srbVar;
            }
        }
    }

    public wrb() {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
    }
}
