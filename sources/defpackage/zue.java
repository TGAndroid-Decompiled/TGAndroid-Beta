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
public final class zue implements ss7 {
    public int H;
    public int I;
    public c1d J;
    public boolean K;
    public String L;
    public String M;
    public k1c N;
    public k1c O;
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
    public vue m0;
    public boolean n;
    public int n0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public zue(zue zueVar) {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
        this.a = zueVar.a;
        this.b = zueVar.b;
        this.c = zueVar.c;
        this.d = zueVar.d;
        this.e = zueVar.e;
        this.f = zueVar.f;
        this.h = zueVar.h;
        this.n = zueVar.n;
        this.r = zueVar.r;
        this.s = zueVar.s;
        this.w = zueVar.w;
        this.x = zueVar.x;
        this.y = zueVar.y;
        this.H = zueVar.H;
        this.I = zueVar.I;
        this.J = zueVar.J;
        this.K = zueVar.K;
        this.L = zueVar.L;
        this.M = zueVar.M;
        this.N = zueVar.N;
        this.O = zueVar.O;
        this.P = zueVar.P;
        this.Q = zueVar.Q;
        this.R = zueVar.R;
        this.S = zueVar.S;
        this.T = zueVar.T;
        this.U = zueVar.U;
        this.V = zueVar.V;
        this.W = zueVar.W;
        this.X = zueVar.X;
        this.Y = zueVar.Y;
        this.Z = zueVar.Z;
        this.a0 = zueVar.a0;
        this.b0 = zueVar.b0;
        this.c0 = zueVar.c0;
        this.d0 = zueVar.d0;
        this.e0 = zueVar.e0;
        this.f0 = zueVar.f0;
        this.g0 = zueVar.g0;
        this.j0 = zueVar.j0;
        this.k0 = zueVar.k0;
        this.l0 = zueVar.l0;
        this.m0 = zueVar.m0;
    }

    public static boolean a(yue yueVar, d1d d1dVar) {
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
        jbd jbdVar;
        if (d1dVar.message_colors.size() > 0) {
            i = d1dVar.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        if (d1dVar.message_colors.size() > 1) {
            i2 = d1dVar.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        if (i == i2) {
            i2 = 0;
        }
        if (d1dVar.message_colors.size() > 2) {
            i3 = d1dVar.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        if (d1dVar.message_colors.size() > 3) {
            i4 = d1dVar.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        ibd ibdVar = d1dVar.wallpaper;
        if (ibdVar != null && (jbdVar = ibdVar.settings) != null) {
            i5 = ave.a1(jbdVar.background_color);
            int i7 = d1dVar.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = ave.a1(i7);
            }
            int i8 = d1dVar.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = ave.a1(i8);
            }
            int i9 = d1dVar.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = ave.a1(i9);
            }
            i6 = pm.u1(d1dVar.wallpaper.settings.rotation, false);
            z = false;
            ibd ibdVar2 = d1dVar.wallpaper;
            z2 = true;
            if (!(ibdVar2 instanceof nbd) && ibdVar2.pattern) {
                str = ibdVar2.slug;
                f = ibdVar2.settings.intensity / 100.0f;
                long j4 = j2;
                if (d1dVar.accent_color != yueVar.c && d1dVar.outbox_accent_color == yueVar.d && i == yueVar.e && i2 == yueVar.f && i3 == yueVar.g && i4 == yueVar.h && d1dVar.message_colors_animated == yueVar.i && i5 == yueVar.j && j == yueVar.k && j4 == yueVar.l && j3 == yueVar.m && i6 == yueVar.n && TextUtils.equals(str, yueVar.o) && Math.abs(f - yueVar.p) < 0.001d) {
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
        if (d1dVar.accent_color != yueVar.c) {
        }
        return z;
    }

    public static zue e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            zue zueVar = new zue();
            zueVar.a = jSONObject.getString("name");
            zueVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                zueVar.I = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.w(jSONObject.getString("info")));
                zueVar.J = c1d.a(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                zueVar.K = jSONObject.getBoolean("loaded");
            }
            return zueVar;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public static zue f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        zue zueVar = new zue();
        zueVar.a = split[0];
        zueVar.b = split[1];
        return zueVar;
    }

    public static void g(yue yueVar, d1d d1dVar) {
        int i;
        int i2;
        int i3;
        int i4;
        jbd jbdVar;
        int i5;
        yueVar.c = d1dVar.accent_color;
        yueVar.d = d1dVar.outbox_accent_color;
        if (d1dVar.message_colors.size() > 0) {
            i = d1dVar.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        yueVar.e = i;
        if (d1dVar.message_colors.size() > 1) {
            i2 = d1dVar.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        yueVar.f = i2;
        if (yueVar.e == i2) {
            yueVar.f = 0;
        }
        if (d1dVar.message_colors.size() > 2) {
            i3 = d1dVar.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        yueVar.g = i3;
        if (d1dVar.message_colors.size() > 3) {
            i4 = d1dVar.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        yueVar.h = i4;
        yueVar.i = d1dVar.message_colors_animated;
        ibd ibdVar = d1dVar.wallpaper;
        if (ibdVar != null && (jbdVar = ibdVar.settings) != null) {
            if (jbdVar.background_color == 0) {
                yueVar.j = 4294967296L;
            } else {
                yueVar.j = ave.a1(i5);
            }
            jbd jbdVar2 = d1dVar.wallpaper.settings;
            if ((jbdVar2.flags & 16) != 0 && jbdVar2.second_background_color == 0) {
                yueVar.k = 4294967296L;
            } else {
                yueVar.k = ave.a1(jbdVar2.second_background_color);
            }
            jbd jbdVar3 = d1dVar.wallpaper.settings;
            if ((jbdVar3.flags & 32) != 0 && jbdVar3.third_background_color == 0) {
                yueVar.l = 4294967296L;
            } else {
                yueVar.l = ave.a1(jbdVar3.third_background_color);
            }
            jbd jbdVar4 = d1dVar.wallpaper.settings;
            if ((jbdVar4.flags & 64) != 0 && jbdVar4.fourth_background_color == 0) {
                yueVar.m = 4294967296L;
            } else {
                yueVar.m = ave.a1(jbdVar4.fourth_background_color);
            }
            yueVar.n = pm.u1(d1dVar.wallpaper.settings.rotation, false);
            ibd ibdVar2 = d1dVar.wallpaper;
            if (!(ibdVar2 instanceof nbd) && ibdVar2.pattern) {
                yueVar.o = ibdVar2.slug;
                jbd jbdVar5 = ibdVar2.settings;
                yueVar.p = jbdVar5.intensity / 100.0f;
                yueVar.q = jbdVar5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int X0;
        try {
            Bitmap h1 = pm.h1(pm.M(640.0f), pm.M(360.0f), file.getAbsolutePath(), null, 0);
            if (h1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(h1.getWidth(), h1.getHeight(), h1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    X0 = vk7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        X0 = pm.y0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(qf0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        X0 = pm.X0(i3, false);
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
            return k4g.c(h1, compressFormat, new File(str));
        } catch (Throwable th) {
            qe4.g(th, true);
            return false;
        }
    }

    public final yue c(long j, d1d d1dVar, c1d c1dVar, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.h0;
            yue yueVar = (yue) longSparseArray.get(j);
            if (yueVar != null) {
                return yueVar;
            }
            int i2 = this.i0 + 1;
            this.i0 = i2;
            yue yueVar2 = new yue();
            g(yueVar2, d1dVar);
            yueVar2.b = this;
            yueVar2.a = i2;
            yueVar2.r = c1dVar;
            yueVar2.t = i;
            longSparseArray.put(i2, yueVar2);
            return yueVar2;
        }
        yue yueVar3 = (yue) this.g0.get(j);
        if (yueVar3 != null) {
            return yueVar3;
        }
        int i3 = this.j0 + 1;
        this.j0 = i3;
        yue yueVar4 = new yue();
        g(yueVar4, d1dVar);
        yueVar4.b = this;
        yueVar4.a = i3;
        yueVar4.r = c1dVar;
        yueVar4.t = i;
        this.e0.put(i3, yueVar4);
        this.f0.add(0, yueVar4);
        ave.J1(this);
        this.g0.put(j, yueVar4);
        return yueVar4;
    }

    public final yue d(c1d c1dVar, int i, int i2) {
        d1d d1dVar = null;
        if (c1dVar == null) {
            return null;
        }
        if (i2 < c1dVar.settings.size()) {
            d1dVar = c1dVar.settings.get(i2);
        }
        return c(c1dVar.id, d1dVar, c1dVar, i, false);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.a2;
        if (i == i3 || i == ws7.b2) {
            String str = (String) objArr[0];
            c1d c1dVar = this.J;
            if (c1dVar != null && c1dVar.document != null) {
                if (str.equals(this.k0)) {
                    this.k0 = null;
                    Utilities.e.b(new q8b(this, (File) objArr[1], (byte) 27));
                } else if (str.equals(le4.t(null, this.J.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        c1d c1dVar2 = this.J;
                        zue j0 = ave.j0(file, c1dVar2.title, c1dVar2);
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
                            ConnectionsManager.getInstance(j0.I).sendRequest(tLMethod, new boa(this, j0, (byte) 17));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(yue yueVar, boolean z) {
        String r;
        String l;
        if (yueVar == null) {
            yueVar = i(false);
        }
        if (yueVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                l = loa.l(sb, yueVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                l = loa.l(sb2, yueVar.a, "_wp");
            }
            return l + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            r = of4.r(str2, "_wp_o");
        } else {
            r = of4.r(str2, "_wp");
        }
        return r + Utilities.b.nextInt() + ".jpg";
    }

    public final yue i(boolean z) {
        yue yueVar;
        if (this.f0 == null || (yueVar = (yue) this.e0.get(this.c0)) == null) {
            return null;
        }
        if (z) {
            int i = this.j0 + 1;
            this.j0 = i;
            yue yueVar2 = new yue();
            yueVar2.c = yueVar.c;
            yueVar2.d = yueVar.d;
            yueVar2.e = yueVar.e;
            yueVar2.f = yueVar.f;
            yueVar2.g = yueVar.g;
            yueVar2.h = yueVar.h;
            yueVar2.i = yueVar.i;
            yueVar2.j = yueVar.j;
            yueVar2.k = yueVar.k;
            yueVar2.l = yueVar.l;
            yueVar2.m = yueVar.m;
            yueVar2.n = yueVar.n;
            yueVar2.o = yueVar.o;
            yueVar2.p = yueVar.p;
            yueVar2.q = yueVar.q;
            yueVar2.b = this;
            vue vueVar = this.m0;
            if (vueVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = vueVar.c;
                obj.d = vueVar.d;
                obj.e = vueVar.e;
                obj.f = vueVar.f;
                obj.g = vueVar.g;
                obj.h = vueVar.h;
                obj.i = vueVar.i;
                obj.j = vueVar.j;
                obj.k = vueVar.k;
                obj.p = this;
                obj.q = yueVar2;
                if (!TextUtils.isEmpty(vueVar.a)) {
                    try {
                        File e = k4g.e(vueVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        k4g.a(e, k4g.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        qe4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(vueVar.b)) {
                    if (!vueVar.b.equals(vueVar.a)) {
                        try {
                            File e3 = k4g.e(vueVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            k4g.a(e3, k4g.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            qe4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                yueVar2.y = obj;
            }
            this.d0 = this.c0;
            yueVar2.a = i;
            this.c0 = i;
            this.m0 = yueVar2.y;
            this.e0.put(i, yueVar2);
            this.f0.add(0, yueVar2);
            ave.J1(this);
            return yueVar2;
        }
        return yueVar;
    }

    public final int j(int i) {
        yue yueVar = (yue) this.e0.get(i);
        if (yueVar != null) {
            return yueVar.c;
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
            return rf6.M0(2131743599, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return rf6.M0(2131743596, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return rf6.M0(2131743600, null);
        }
        if ("Day".equals(this.a)) {
            return rf6.M0(2131743595, null);
        }
        if ("Night".equals(this.a)) {
            return rf6.M0(2131743588, null);
        }
        c1d c1dVar = this.J;
        if (c1dVar != null) {
            return c1dVar.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.W && this.c0 == ave.n) {
            return -3155485;
        }
        return this.P;
    }

    public final int n() {
        if (this.W && this.c0 == ave.n) {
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
            ave.D(ave.T0(new File(this.b), null, new String[1]), this);
        }
        if (this.n0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, yue yueVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                vue vueVar = new vue();
                vueVar.a = jSONObject.getString("wall");
                vueVar.b = jSONObject.getString("owall");
                vueVar.d = jSONObject.getInt("pColor");
                vueVar.e = jSONObject.getInt("pGrColor");
                vueVar.f = jSONObject.optInt("pGrColor2");
                vueVar.g = jSONObject.optInt("pGrColor3");
                vueVar.h = jSONObject.getInt("pGrAngle");
                vueVar.c = jSONObject.getString("wallSlug");
                vueVar.i = jSONObject.getBoolean("wBlur");
                vueVar.j = jSONObject.getBoolean("wMotion");
                vueVar.k = (float) jSONObject.getDouble("pIntensity");
                vueVar.p = this;
                vueVar.q = yueVar;
                if (yueVar != null) {
                    yueVar.y = vueVar;
                } else {
                    this.m0 = vueVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    vueVar.c = "d";
                }
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.f0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f0.size();
            for (int i = 0; i < size; i++) {
                yue yueVar = (yue) this.f0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, yueVar, loa.l(sb, yueVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, c50.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.K = true;
        this.X = false;
        ave.x1(true, false);
        if (this == ave.I && ave.M == null) {
            if (this != ave.J) {
                z = false;
            }
            ave.K1(this, z, -1, null);
        }
    }

    public final void s() {
        ws7.f(this.I).n(this, ws7.a2);
        ws7.f(this.I).n(this, ws7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.a0 = iArr.length;
        this.f0 = new ArrayList();
        this.e0 = new SparseArray();
        this.g0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            yue yueVar = new yue();
            yueVar.a = iArr8[i];
            if (ave.k1(yueVar)) {
                yueVar.z = true;
            }
            yueVar.c = iArr[i];
            yueVar.b = this;
            yueVar.e = iArr2[i];
            yueVar.f = iArr3[i];
            long j = iArr4[i];
            yueVar.j = j;
            boolean z = this.W;
            if (z && yueVar.a == ave.n) {
                yueVar.j = 4294967296L;
            } else {
                yueVar.j = j;
            }
            if (z && yueVar.a == ave.n) {
                yueVar.k = 4294967296L;
            } else {
                yueVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && yueVar.a == ave.n) {
                    yueVar.l = 4294967296L;
                } else {
                    yueVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && yueVar.a == ave.n) {
                    yueVar.m = 4294967296L;
                } else {
                    yueVar.m = iArr7[i];
                }
            }
            yueVar.p = iArr10[i] / 100.0f;
            yueVar.n = iArr9[i];
            yueVar.o = strArr[i];
            if ((ave.k1(yueVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                yueVar.e = -14316059;
                yueVar.f = -12422433;
                yueVar.g = -8304937;
                yueVar.h = -6340950;
                if (this.a.equals("Night")) {
                    yueVar.p = -0.57f;
                    yueVar.j = -9666650L;
                    yueVar.k = -13749173L;
                    yueVar.l = -8883033L;
                    yueVar.m = -13421992L;
                }
            }
            this.e0.put(yueVar.a, yueVar);
            this.f0.add(yueVar);
        }
        this.b0 = ((yue) this.e0.get(0)).c;
    }

    public final void u(int i) {
        this.c0 = i;
        yue i2 = i(false);
        if (i2 != null) {
            this.m0 = i2.y;
        }
    }

    public final void v(vue vueVar) {
        if (this.m0 != vueVar) {
            yue i = i(false);
            vue vueVar2 = this.m0;
            if (vueVar2 != null) {
                vueVar2.a();
            }
            if (vueVar != null) {
                vueVar.q = i;
                vueVar.p = this;
                vueVar.c();
            }
            this.m0 = vueVar;
            if (i != null) {
                i.y = vueVar;
            }
        }
    }

    public zue() {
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
