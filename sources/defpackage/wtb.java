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
public final class wtb implements as7 {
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
    public rtb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public wtb(wtb wtbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = wtbVar.a;
        this.b = wtbVar.b;
        this.c = wtbVar.c;
        this.d = wtbVar.d;
        this.e = wtbVar.e;
        this.f = wtbVar.f;
        this.h = wtbVar.h;
        this.n = wtbVar.n;
        this.r = wtbVar.r;
        this.s = wtbVar.s;
        this.w = wtbVar.w;
        this.x = wtbVar.x;
        this.y = wtbVar.y;
        this.E = wtbVar.E;
        this.F = wtbVar.F;
        this.G = wtbVar.G;
        this.H = wtbVar.H;
        this.I = wtbVar.I;
        this.J = wtbVar.J;
        this.K = wtbVar.K;
        this.L = wtbVar.L;
        this.M = wtbVar.M;
        this.N = wtbVar.N;
        this.O = wtbVar.O;
        this.P = wtbVar.P;
        this.Q = wtbVar.Q;
        this.R = wtbVar.R;
        this.S = wtbVar.S;
        this.T = wtbVar.T;
        this.U = wtbVar.U;
        this.V = wtbVar.V;
        this.W = wtbVar.W;
        this.X = wtbVar.X;
        this.Y = wtbVar.Y;
        this.Z = wtbVar.Z;
        this.a0 = wtbVar.a0;
        this.b0 = wtbVar.b0;
        this.c0 = wtbVar.c0;
        this.d0 = wtbVar.d0;
        this.g0 = wtbVar.g0;
        this.h0 = wtbVar.h0;
        this.i0 = wtbVar.i0;
        this.j0 = wtbVar.j0;
    }

    public static boolean a(vtb vtbVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = xtb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = xtb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = xtb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = xtb.Y0(i9);
            }
            i6 = ol.r1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != vtbVar.c && themeSettings.outbox_accent_color == vtbVar.d && i == vtbVar.e && i2 == vtbVar.f && i3 == vtbVar.g && i4 == vtbVar.h && themeSettings.message_colors_animated == vtbVar.i && i5 == vtbVar.j && j == vtbVar.k && j4 == vtbVar.l && j3 == vtbVar.m && i6 == vtbVar.n && TextUtils.equals(str, vtbVar.o) && Math.abs(f - vtbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != vtbVar.c) {
        }
        return z;
    }

    public static wtb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            wtb wtbVar = new wtb();
            wtbVar.a = jSONObject.getString("name");
            wtbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                wtbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                wtbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                wtbVar.H = jSONObject.getBoolean("loaded");
            }
            return wtbVar;
        } catch (Exception e) {
            ve4.g(e, true);
            return null;
        }
    }

    public static wtb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        wtb wtbVar = new wtb();
        wtbVar.a = split[0];
        wtbVar.b = split[1];
        return wtbVar;
    }

    public static void g(vtb vtbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        vtbVar.c = themeSettings.accent_color;
        vtbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        vtbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        vtbVar.f = i2;
        if (vtbVar.e == i2) {
            vtbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        vtbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        vtbVar.h = i4;
        vtbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                vtbVar.j = 4294967296L;
            } else {
                vtbVar.j = xtb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                vtbVar.k = 4294967296L;
            } else {
                vtbVar.k = xtb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                vtbVar.l = 4294967296L;
            } else {
                vtbVar.l = xtb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                vtbVar.m = 4294967296L;
            } else {
                vtbVar.m = xtb.Y0(wallPaperSettings4.fourth_background_color);
            }
            vtbVar.n = ol.r1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                vtbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                vtbVar.p = wallPaperSettings5.intensity / 100.0f;
                vtbVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int V0;
        try {
            Bitmap e1 = ol.e1(ol.M(640.0f), ol.M(360.0f), file.getAbsolutePath(), null, 0);
            if (e1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(e1.getWidth(), e1.getHeight(), e1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    V0 = nl7.f(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        V0 = ol.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(ve0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        V0 = ol.V0(i3, false);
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
            return s1d.c(e1, compressFormat, new File(str));
        } catch (Throwable th) {
            ve4.g(th, true);
            return false;
        }
    }

    public final vtb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            vtb vtbVar = (vtb) longSparseArray.get(j);
            if (vtbVar != null) {
                return vtbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            vtb vtbVar2 = new vtb();
            g(vtbVar2, themeSettings);
            vtbVar2.b = this;
            vtbVar2.a = i2;
            vtbVar2.r = tL_theme;
            vtbVar2.t = i;
            longSparseArray.put(i2, vtbVar2);
            return vtbVar2;
        }
        vtb vtbVar3 = (vtb) this.d0.get(j);
        if (vtbVar3 != null) {
            return vtbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        vtb vtbVar4 = new vtb();
        g(vtbVar4, themeSettings);
        vtbVar4.b = this;
        vtbVar4.a = i3;
        vtbVar4.r = tL_theme;
        vtbVar4.t = i;
        this.b0.put(i3, vtbVar4);
        this.c0.add(0, vtbVar4);
        xtb.H1(this);
        this.d0.put(j, vtbVar4);
        return vtbVar4;
    }

    public final vtb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = es7.Y1;
        if (i == i3 || i == es7.Z1) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.c(new ieb(this, (File) objArr[1], (byte) 10));
                } else if (str.equals(qe4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        wtb k0 = xtb.k0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new zxa(this, k0, (byte) 13));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(vtb vtbVar, boolean z) {
        String o;
        String l;
        if (vtbVar == null) {
            vtbVar = i(false);
        }
        if (vtbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                l = dn9.l(sb, vtbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                l = dn9.l(sb2, vtbVar.a, "_wp");
            }
            return l + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            o = jg4.o(str2, "_wp_o");
        } else {
            o = jg4.o(str2, "_wp");
        }
        return o + Utilities.b.nextInt() + ".jpg";
    }

    public final vtb i(boolean z) {
        vtb vtbVar;
        if (this.c0 == null || (vtbVar = (vtb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            vtb vtbVar2 = new vtb();
            vtbVar2.c = vtbVar.c;
            vtbVar2.d = vtbVar.d;
            vtbVar2.e = vtbVar.e;
            vtbVar2.f = vtbVar.f;
            vtbVar2.g = vtbVar.g;
            vtbVar2.h = vtbVar.h;
            vtbVar2.i = vtbVar.i;
            vtbVar2.j = vtbVar.j;
            vtbVar2.k = vtbVar.k;
            vtbVar2.l = vtbVar.l;
            vtbVar2.m = vtbVar.m;
            vtbVar2.n = vtbVar.n;
            vtbVar2.o = vtbVar.o;
            vtbVar2.p = vtbVar.p;
            vtbVar2.q = vtbVar.q;
            vtbVar2.b = this;
            rtb rtbVar = this.j0;
            if (rtbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = rtbVar.c;
                obj.d = rtbVar.d;
                obj.e = rtbVar.e;
                obj.f = rtbVar.f;
                obj.g = rtbVar.g;
                obj.h = rtbVar.h;
                obj.i = rtbVar.i;
                obj.j = rtbVar.j;
                obj.k = rtbVar.k;
                obj.p = this;
                obj.q = vtbVar2;
                if (!TextUtils.isEmpty(rtbVar.a)) {
                    try {
                        File e = s1d.e(rtbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        s1d.a(e, s1d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        ve4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(rtbVar.b)) {
                    if (!rtbVar.b.equals(rtbVar.a)) {
                        try {
                            File e3 = s1d.e(rtbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            s1d.a(e3, s1d.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            ve4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                vtbVar2.y = obj;
            }
            this.a0 = this.Z;
            vtbVar2.a = i;
            this.Z = i;
            this.j0 = vtbVar2.y;
            this.b0.put(i, vtbVar2);
            this.c0.add(0, vtbVar2);
            xtb.H1(this);
            return vtbVar2;
        }
        return vtbVar;
    }

    public final int j(int i) {
        vtb vtbVar = (vtb) this.b0.get(i);
        if (vtbVar != null) {
            return vtbVar.c;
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
            return pf6.M0(2131743825, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return pf6.M0(2131743822, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return pf6.M0(2131743826, null);
        }
        if ("Day".equals(this.a)) {
            return pf6.M0(2131743821, null);
        }
        if ("Night".equals(this.a)) {
            return pf6.M0(2131743814, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == xtb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == xtb.n) {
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
            xtb.G(xtb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, vtb vtbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                rtb rtbVar = new rtb();
                rtbVar.a = jSONObject.getString("wall");
                rtbVar.b = jSONObject.getString("owall");
                rtbVar.d = jSONObject.getInt("pColor");
                rtbVar.e = jSONObject.getInt("pGrColor");
                rtbVar.f = jSONObject.optInt("pGrColor2");
                rtbVar.g = jSONObject.optInt("pGrColor3");
                rtbVar.h = jSONObject.getInt("pGrAngle");
                rtbVar.c = jSONObject.getString("wallSlug");
                rtbVar.i = jSONObject.getBoolean("wBlur");
                rtbVar.j = jSONObject.getBoolean("wMotion");
                rtbVar.k = (float) jSONObject.getDouble("pIntensity");
                rtbVar.p = this;
                rtbVar.q = vtbVar;
                if (vtbVar != null) {
                    vtbVar.y = rtbVar;
                } else {
                    this.j0 = rtbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    rtbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                vtb vtbVar = (vtb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, vtbVar, dn9.l(sb, vtbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, z00.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        xtb.w1(true, false);
        if (this == xtb.I && xtb.M == null) {
            if (this != xtb.J) {
                z = false;
            }
            xtb.I1(this, z, -1, null);
        }
    }

    public final void s() {
        es7.f(this.F).n(this, es7.Y1);
        es7.f(this.F).n(this, es7.Z1);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            vtb vtbVar = new vtb();
            vtbVar.a = iArr8[i];
            if (xtb.j1(vtbVar)) {
                vtbVar.z = true;
            }
            vtbVar.c = iArr[i];
            vtbVar.b = this;
            vtbVar.e = iArr2[i];
            vtbVar.f = iArr3[i];
            long j = iArr4[i];
            vtbVar.j = j;
            boolean z = this.T;
            if (z && vtbVar.a == xtb.n) {
                vtbVar.j = 4294967296L;
            } else {
                vtbVar.j = j;
            }
            if (z && vtbVar.a == xtb.n) {
                vtbVar.k = 4294967296L;
            } else {
                vtbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && vtbVar.a == xtb.n) {
                    vtbVar.l = 4294967296L;
                } else {
                    vtbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && vtbVar.a == xtb.n) {
                    vtbVar.m = 4294967296L;
                } else {
                    vtbVar.m = iArr7[i];
                }
            }
            vtbVar.p = iArr10[i] / 100.0f;
            vtbVar.n = iArr9[i];
            vtbVar.o = strArr[i];
            if ((xtb.j1(vtbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                vtbVar.e = -14316059;
                vtbVar.f = -12422433;
                vtbVar.g = -8304937;
                vtbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    vtbVar.p = -0.57f;
                    vtbVar.j = -9666650L;
                    vtbVar.k = -13749173L;
                    vtbVar.l = -8883033L;
                    vtbVar.m = -13421992L;
                }
            }
            this.b0.put(vtbVar.a, vtbVar);
            this.c0.add(vtbVar);
        }
        this.Y = ((vtb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        vtb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(rtb rtbVar) {
        if (this.j0 != rtbVar) {
            vtb i = i(false);
            rtb rtbVar2 = this.j0;
            if (rtbVar2 != null) {
                rtbVar2.a();
            }
            if (rtbVar != null) {
                rtbVar.q = i;
                rtbVar.p = this;
                rtbVar.c();
            }
            this.j0 = rtbVar;
            if (i != null) {
                i.y = rtbVar;
            }
        }
    }

    public wtb() {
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
