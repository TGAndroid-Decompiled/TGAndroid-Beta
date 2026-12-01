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
public final class ysb implements gr7 {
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
    public usb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ysb(ysb ysbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = ysbVar.a;
        this.b = ysbVar.b;
        this.c = ysbVar.c;
        this.d = ysbVar.d;
        this.e = ysbVar.e;
        this.f = ysbVar.f;
        this.h = ysbVar.h;
        this.n = ysbVar.n;
        this.r = ysbVar.r;
        this.s = ysbVar.s;
        this.w = ysbVar.w;
        this.x = ysbVar.x;
        this.y = ysbVar.y;
        this.E = ysbVar.E;
        this.F = ysbVar.F;
        this.G = ysbVar.G;
        this.H = ysbVar.H;
        this.I = ysbVar.I;
        this.J = ysbVar.J;
        this.K = ysbVar.K;
        this.L = ysbVar.L;
        this.M = ysbVar.M;
        this.N = ysbVar.N;
        this.O = ysbVar.O;
        this.P = ysbVar.P;
        this.Q = ysbVar.Q;
        this.R = ysbVar.R;
        this.S = ysbVar.S;
        this.T = ysbVar.T;
        this.U = ysbVar.U;
        this.V = ysbVar.V;
        this.W = ysbVar.W;
        this.X = ysbVar.X;
        this.Y = ysbVar.Y;
        this.Z = ysbVar.Z;
        this.a0 = ysbVar.a0;
        this.b0 = ysbVar.b0;
        this.c0 = ysbVar.c0;
        this.d0 = ysbVar.d0;
        this.g0 = ysbVar.g0;
        this.h0 = ysbVar.h0;
        this.i0 = ysbVar.i0;
        this.j0 = ysbVar.j0;
    }

    public static boolean a(xsb xsbVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = zsb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = zsb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = zsb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = zsb.Y0(i9);
            }
            i6 = gl.r1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != xsbVar.c && themeSettings.outbox_accent_color == xsbVar.d && i == xsbVar.e && i2 == xsbVar.f && i3 == xsbVar.g && i4 == xsbVar.h && themeSettings.message_colors_animated == xsbVar.i && i5 == xsbVar.j && j == xsbVar.k && j4 == xsbVar.l && j3 == xsbVar.m && i6 == xsbVar.n && TextUtils.equals(str, xsbVar.o) && Math.abs(f - xsbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != xsbVar.c) {
        }
        return z;
    }

    public static ysb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            ysb ysbVar = new ysb();
            ysbVar.a = jSONObject.getString("name");
            ysbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                ysbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                ysbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                ysbVar.H = jSONObject.getBoolean("loaded");
            }
            return ysbVar;
        } catch (Exception e) {
            zd4.g(e, true);
            return null;
        }
    }

    public static ysb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        ysb ysbVar = new ysb();
        ysbVar.a = split[0];
        ysbVar.b = split[1];
        return ysbVar;
    }

    public static void g(xsb xsbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        xsbVar.c = themeSettings.accent_color;
        xsbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        xsbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        xsbVar.f = i2;
        if (xsbVar.e == i2) {
            xsbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        xsbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        xsbVar.h = i4;
        xsbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                xsbVar.j = 4294967296L;
            } else {
                xsbVar.j = zsb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                xsbVar.k = 4294967296L;
            } else {
                xsbVar.k = zsb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                xsbVar.l = 4294967296L;
            } else {
                xsbVar.l = zsb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                xsbVar.m = 4294967296L;
            } else {
                xsbVar.m = zsb.Y0(wallPaperSettings4.fourth_background_color);
            }
            xsbVar.n = gl.r1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                xsbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                xsbVar.p = wallPaperSettings5.intensity / 100.0f;
                xsbVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int V0;
        try {
            Bitmap e1 = gl.e1(gl.M(640.0f), gl.M(360.0f), file.getAbsolutePath(), null, 0);
            if (e1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(e1.getWidth(), e1.getHeight(), e1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    V0 = sk7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        V0 = gl.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(ie0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        V0 = gl.V0(i3, false);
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
            return t0d.c(e1, compressFormat, new File(str));
        } catch (Throwable th) {
            zd4.g(th, true);
            return false;
        }
    }

    public final xsb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            xsb xsbVar = (xsb) longSparseArray.get(j);
            if (xsbVar != null) {
                return xsbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            xsb xsbVar2 = new xsb();
            g(xsbVar2, themeSettings);
            xsbVar2.b = this;
            xsbVar2.a = i2;
            xsbVar2.r = tL_theme;
            xsbVar2.t = i;
            longSparseArray.put(i2, xsbVar2);
            return xsbVar2;
        }
        xsb xsbVar3 = (xsb) this.d0.get(j);
        if (xsbVar3 != null) {
            return xsbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        xsb xsbVar4 = new xsb();
        g(xsbVar4, themeSettings);
        xsbVar4.b = this;
        xsbVar4.a = i3;
        xsbVar4.r = tL_theme;
        xsbVar4.t = i;
        this.b0.put(i3, xsbVar4);
        this.c0.add(0, xsbVar4);
        zsb.H1(this);
        this.d0.put(j, xsbVar4);
        return xsbVar4;
    }

    public final xsb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = kr7.Y1;
        if (i == i3 || i == kr7.Z1) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.c(new pdb(this, (File) objArr[1], (byte) 9));
                } else if (str.equals(ud4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        ysb k0 = zsb.k0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new cxa(this, k0, (byte) 13));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(xsb xsbVar, boolean z) {
        String p;
        String k;
        if (xsbVar == null) {
            xsbVar = i(false);
        }
        if (xsbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                k = jm9.k(sb, xsbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                k = jm9.k(sb2, xsbVar.a, "_wp");
            }
            return k + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            p = nf4.p(str2, "_wp_o");
        } else {
            p = nf4.p(str2, "_wp");
        }
        return p + Utilities.b.nextInt() + ".jpg";
    }

    public final xsb i(boolean z) {
        xsb xsbVar;
        if (this.c0 == null || (xsbVar = (xsb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            xsb xsbVar2 = new xsb();
            xsbVar2.c = xsbVar.c;
            xsbVar2.d = xsbVar.d;
            xsbVar2.e = xsbVar.e;
            xsbVar2.f = xsbVar.f;
            xsbVar2.g = xsbVar.g;
            xsbVar2.h = xsbVar.h;
            xsbVar2.i = xsbVar.i;
            xsbVar2.j = xsbVar.j;
            xsbVar2.k = xsbVar.k;
            xsbVar2.l = xsbVar.l;
            xsbVar2.m = xsbVar.m;
            xsbVar2.n = xsbVar.n;
            xsbVar2.o = xsbVar.o;
            xsbVar2.p = xsbVar.p;
            xsbVar2.q = xsbVar.q;
            xsbVar2.b = this;
            usb usbVar = this.j0;
            if (usbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = usbVar.c;
                obj.d = usbVar.d;
                obj.e = usbVar.e;
                obj.f = usbVar.f;
                obj.g = usbVar.g;
                obj.h = usbVar.h;
                obj.i = usbVar.i;
                obj.j = usbVar.j;
                obj.k = usbVar.k;
                obj.p = this;
                obj.q = xsbVar2;
                if (!TextUtils.isEmpty(usbVar.a)) {
                    try {
                        File e = t0d.e(usbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        t0d.a(e, t0d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        zd4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(usbVar.b)) {
                    if (!usbVar.b.equals(usbVar.a)) {
                        try {
                            File e3 = t0d.e(usbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            t0d.a(e3, t0d.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            zd4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                xsbVar2.y = obj;
            }
            this.a0 = this.Z;
            xsbVar2.a = i;
            this.Z = i;
            this.j0 = xsbVar2.y;
            this.b0.put(i, xsbVar2);
            this.c0.add(0, xsbVar2);
            zsb.H1(this);
            return xsbVar2;
        }
        return xsbVar;
    }

    public final int j(int i) {
        xsb xsbVar = (xsb) this.b0.get(i);
        if (xsbVar != null) {
            return xsbVar.c;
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
            return ue6.M0(2131743831, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return ue6.M0(2131743828, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return ue6.M0(2131743832, null);
        }
        if ("Day".equals(this.a)) {
            return ue6.M0(2131743827, null);
        }
        if ("Night".equals(this.a)) {
            return ue6.M0(2131743820, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == zsb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == zsb.n) {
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
            zsb.G(zsb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, xsb xsbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                usb usbVar = new usb();
                usbVar.a = jSONObject.getString("wall");
                usbVar.b = jSONObject.getString("owall");
                usbVar.d = jSONObject.getInt("pColor");
                usbVar.e = jSONObject.getInt("pGrColor");
                usbVar.f = jSONObject.optInt("pGrColor2");
                usbVar.g = jSONObject.optInt("pGrColor3");
                usbVar.h = jSONObject.getInt("pGrAngle");
                usbVar.c = jSONObject.getString("wallSlug");
                usbVar.i = jSONObject.getBoolean("wBlur");
                usbVar.j = jSONObject.getBoolean("wMotion");
                usbVar.k = (float) jSONObject.getDouble("pIntensity");
                usbVar.p = this;
                usbVar.q = xsbVar;
                if (xsbVar != null) {
                    xsbVar.y = usbVar;
                } else {
                    this.j0 = usbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    usbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                xsb xsbVar = (xsb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, xsbVar, jm9.k(sb, xsbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, m00.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        zsb.w1(true, false);
        if (this == zsb.I && zsb.M == null) {
            if (this != zsb.J) {
                z = false;
            }
            zsb.I1(this, z, -1, null);
        }
    }

    public final void s() {
        kr7.f(this.F).n(this, kr7.Y1);
        kr7.f(this.F).n(this, kr7.Z1);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            xsb xsbVar = new xsb();
            xsbVar.a = iArr8[i];
            if (zsb.j1(xsbVar)) {
                xsbVar.z = true;
            }
            xsbVar.c = iArr[i];
            xsbVar.b = this;
            xsbVar.e = iArr2[i];
            xsbVar.f = iArr3[i];
            long j = iArr4[i];
            xsbVar.j = j;
            boolean z = this.T;
            if (z && xsbVar.a == zsb.n) {
                xsbVar.j = 4294967296L;
            } else {
                xsbVar.j = j;
            }
            if (z && xsbVar.a == zsb.n) {
                xsbVar.k = 4294967296L;
            } else {
                xsbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && xsbVar.a == zsb.n) {
                    xsbVar.l = 4294967296L;
                } else {
                    xsbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && xsbVar.a == zsb.n) {
                    xsbVar.m = 4294967296L;
                } else {
                    xsbVar.m = iArr7[i];
                }
            }
            xsbVar.p = iArr10[i] / 100.0f;
            xsbVar.n = iArr9[i];
            xsbVar.o = strArr[i];
            if ((zsb.j1(xsbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                xsbVar.e = -14316059;
                xsbVar.f = -12422433;
                xsbVar.g = -8304937;
                xsbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    xsbVar.p = -0.57f;
                    xsbVar.j = -9666650L;
                    xsbVar.k = -13749173L;
                    xsbVar.l = -8883033L;
                    xsbVar.m = -13421992L;
                }
            }
            this.b0.put(xsbVar.a, xsbVar);
            this.c0.add(xsbVar);
        }
        this.Y = ((xsb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        xsb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(usb usbVar) {
        if (this.j0 != usbVar) {
            xsb i = i(false);
            usb usbVar2 = this.j0;
            if (usbVar2 != null) {
                usbVar2.a();
            }
            if (usbVar != null) {
                usbVar.q = i;
                usbVar.p = this;
                usbVar.c();
            }
            this.j0 = usbVar;
            if (i != null) {
                i.y = usbVar;
            }
        }
    }

    public ysb() {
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
