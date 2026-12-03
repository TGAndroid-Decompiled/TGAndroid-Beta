package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
public final class zv1 implements rtb, q97 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final bw1 G;
    public SparseIntArray e;
    public h14 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public Bitmap j;
    public Bitmap k;
    public Canvas m;
    public BitmapShader n;
    public BitmapShader o;
    public boolean p;
    public AnimatorSet r;
    public boolean s;
    public r77 t;
    public r77 u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final Matrix c = new Matrix();
    public SparseIntArray d = new SparseIntArray();
    public final Paint l = new Paint();
    public final Rect E = new Rect();
    public final Rect F = new Rect();
    public boolean q = wtb.I.o();

    public zv1(bw1 bw1Var) {
        int i;
        int i2;
        zub zubVar;
        this.G = bw1Var;
        if (p(false)) {
            i = ((e) bw1Var).currentAccount;
            qg2 e = qg2.e(i);
            long j = bw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            zub zubVar2 = (zub) longSparseArray.get(j);
            if (zubVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        zubVar = new zub(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        zubVar = new zub(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        zubVar = new zub(string, null);
                    }
                    zubVar2 = zubVar;
                    longSparseArray.put(j, zubVar2);
                }
                zubVar2 = null;
                longSparseArray.put(j, zubVar2);
            }
            this.f = e.g(zubVar2);
            i2 = ((e) bw1Var).currentAccount;
            TLRPC.WallPaper c = qg2.e(i2).c(bw1Var.l6);
            this.g = c;
            h14 h14Var = this.f;
            if (h14Var != null || c != null) {
                r(h14Var, c, false);
                ol.d3(new rc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            wtb.r1(true, true);
            return;
        }
        ol.d3(new rc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return wtb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return wtb.w0(null, i, false);
    }

    @Override
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.q;
        }
        return wtb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h != null && (bitmap = this.j) != null && (bitmapShader = this.n) != null) {
            boolean z = this.p;
            Matrix matrix = this.c;
            if (z) {
                wtb.r(this.k, this.o, matrix, i, i2, f, f2);
                return;
            } else {
                wtb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
                return;
            }
        }
        wtb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return wtb.v3;
    }

    @Override
    public final Paint e(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override
    public final boolean f() {
        return this.G.T7();
    }

    @Override
    public final int g(int i) {
        return i(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (!hashMap.isEmpty()) {
            return (Drawable) hashMap.get(str);
        }
        return null;
    }

    @Override
    public final boolean h() {
        if (this.h == null && !this.s) {
            return wtb.b1();
        }
        if (this.n != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int i(int i) {
        int indexOfKey;
        Integer y0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (y0 = wtb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return wtb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = wtb.im.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return wtb.w0(null, i, false);
    }

    @Override
    public final void j(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override
    public final int k(int i) {
        return a(i, false);
    }

    public final Drawable l() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable;
        }
        return wtb.s0();
    }

    public final void m() {
        Drawable r77Var;
        for (Map.Entry entry : wtb.dm.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -2061232504:
                    if (str.equals("drawableMsgIn")) {
                        c = 0;
                        break;
                    }
                    break;
                case -2005320132:
                    if (str.equals("drawableMsgInMedia")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1656383241:
                    if (str.equals("drawableMsgInMediaSelected")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1451465639:
                    if (str.equals("drawableMsgOutMedia")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1084641786:
                    if (str.equals("drawableMsgOutSelected")) {
                        c = 4;
                        break;
                    }
                    break;
                case -8170988:
                    if (str.equals("drawableMsgOutMediaSelected")) {
                        c = 5;
                        break;
                    }
                    break;
                case 300508483:
                    if (str.equals("drawableMsgInSelected")) {
                        c = 6;
                        break;
                    }
                    break;
                case 526307915:
                    if (str.equals("drawableMsgOut")) {
                        c = 7;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    r77Var = new r77(0, false, false, this);
                    break;
                case 1:
                    r77Var = new r77(1, false, false, this);
                    break;
                case 2:
                    r77Var = new r77(1, false, true, this);
                    break;
                case 3:
                    r77Var = new r77(1, true, false, this);
                    break;
                case 4:
                    r77Var = new r77(0, true, true, this);
                    break;
                case 5:
                    r77Var = new r77(1, true, true, this);
                    break;
                case 6:
                    r77Var = new r77(0, false, true, this);
                    break;
                case 7:
                    r77Var = new r77(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        r77Var = constantState.newDrawable().mutate();
                    } else {
                        r77Var = null;
                    }
                    if (r77Var != null) {
                        int intValue = ((Integer) wtb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            wtb.A1(i(intValue), r77Var);
                            break;
                        }
                    }
                    break;
            }
            if (r77Var != null) {
                this.a.put((String) entry.getKey(), r77Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : wtb.fm.entrySet()) {
            Paint paint2 = (Paint) entry.getValue();
            if (paint2 instanceof TextPaint) {
                paint = new TextPaint();
                paint.setTextSize(paint2.getTextSize());
                paint.setTypeface(paint2.getTypeface());
            } else {
                paint = new Paint();
            }
            if ((paint2.getFlags() & 1) != 0) {
                paint.setFlags(1);
            }
            int intValue = ((Integer) wtb.gm.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(i(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void o(android.graphics.drawable.Drawable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.o(android.graphics.drawable.Drawable):void");
    }

    public final boolean p(boolean z) {
        TLRPC.User user;
        bw1 bw1Var = this.G;
        if (bw1Var.h == null) {
            if (z) {
                if (bw1Var.e == null && (user = bw1Var.f) != null && !user.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void q(defpackage.h14 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.q(h14, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void r(h14 h14Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        ml7 ml7Var;
        int i;
        int indexOfKey;
        int i2;
        int i3;
        ArrayList arrayList;
        utb utbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        vtb vtbVar;
        boolean z2;
        Drawable drawable2;
        int i4;
        char c;
        vtb O0;
        int i5;
        vtb O02;
        h14 h14Var2 = h14Var;
        bw1 bw1Var = this.G;
        if (bw1Var.Ba != null) {
            return;
        }
        this.f = h14Var2;
        this.g = wallPaper;
        if (bw1Var.fragmentView != null) {
            drawable = bw1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof ml7) {
            ml7Var = (ml7) drawable;
        } else {
            ml7Var = null;
        }
        if (ml7Var != null) {
            i = ml7Var.g;
        } else {
            i = 0;
        }
        if ((h14Var2 == null || h14Var2.a) && wallPaper == null && (indexOfKey = wtb.lm.indexOfKey(wtb.cd)) >= 0) {
            wtb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (h14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = wtb.s0();
            if (s0 instanceof ml7) {
                ((ml7) s0).w(i);
            }
            this.h = null;
            if (wtb.I.o() == this.q) {
                O02 = wtb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (wtb.O0(string) != null && !wtb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (wtb.O0(string2) != null && wtb.O0(string2).o()) {
                    str = string2;
                }
                if (this.q) {
                    O02 = wtb.O0(str);
                } else {
                    O02 = wtb.O0(str2);
                }
            }
            wtb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            wtb.J(a.b, false);
        }
        if (h14Var2 != null) {
            i2 = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = h14Var2.f;
            vtb i6 = h14Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((g14) h14Var2.f.get(z3 ? 1 : 0)).d;
                i3 = 0;
                g14 g14Var = (g14) ((bp5) h14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = g14Var.b(i7);
                TLRPC.TL_theme tL_theme = ((g14) h14Var2.f.get(z3 ? 1 : 0)).b;
                vtb vtbVar2 = new vtb(wtb.O0(wtb.q0(b)));
                arrayList = arrayList2;
                utbVar = vtbVar2.c(g14Var.a(), b, tL_theme, i2, true);
                vtbVar2.u(utbVar.a);
                i6 = vtbVar2;
            } else {
                i3 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                if (sparseArray != null) {
                    utbVar = (utb) sparseArray.get(((g14) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    utbVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                sparseIntArray = wtb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                if (str3 != null) {
                    sparseIntArray = wtb.R0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((g14) arrayList.get(z3 ? 1 : 0)).g = strArr[i3];
            if (utbVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                utbVar.d(sparseIntArray, clone);
                zub zubVar = h14Var2.c;
                if (zubVar != null && !TextUtils.isEmpty(zubVar.b) && (vtbVar = utbVar.b) != null && vtbVar.b == null && !vtbVar.o()) {
                    utb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = wtb.im;
            for (int i8 = i3; i8 < sparseIntArray2.size(); i8++) {
                int keyAt = sparseIntArray2.keyAt(i8);
                int valueAt = sparseIntArray2.valueAt(i8);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = wtb.hm;
            for (int i9 = i3; i9 < iArr.length; i9++) {
                if (sparseIntArray.indexOfKey(i9) < 0) {
                    sparseIntArray.put(i9, iArr[i9]);
                }
            }
            this.d = sparseIntArray;
        } else {
            this.d = new SparseIntArray();
            i3 = 0;
        }
        if (!TextUtils.isEmpty(qg2.h(this.g))) {
            Drawable drawable3 = this.h;
            i5 = ((e) this.G).currentAccount;
            this.h = sr8.e(drawable3, i5, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = u92.d(this.h, wallPaper, this.q);
        } else {
            if (h14Var2.a) {
                vtb d = h14.d(this.q);
                i4 = ((e) this.G).currentAccount;
                wtb.I(d, h14Var2.g(i4, this.q ? 1 : 0), ((g14) h14Var2.f.get(this.q ? 1 : 0)).g, i, i3);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int i10 = i(wtb.Ee);
                int i11 = i(wtb.Fe);
                int i12 = i(wtb.Ge);
                int i13 = i(wtb.He);
                ml7 ml7Var2 = new ml7();
                ml7Var2.u(h14Var2.j(this.q ? 1 : 0).settings.intensity, ml7Var2.p);
                TLRPC.Document e = h14Var2.e();
                if (ml7Var2.H == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    ml7Var2.H = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    ml7Var2.H.p0(ml7Var2.I);
                    if (ml7Var2.J) {
                        ml7Var2.H.I();
                    }
                }
                ml7Var2.H.d0(cr5.b(e), "80_80", null, null, null, 0);
                ml7Var2.H.N(1);
                ml7Var2.H.M(1);
                ml7Var2.h();
                ml7Var2.p(true, i10, i11, i12, i13);
                ml7Var2.w(i);
                int e2 = ml7Var2.e();
                boolean z4 = this.q;
                f11 f11Var = new f11(this, ml7Var2, (byte) 19);
                g14 g14Var2 = (g14) h14Var2.f.get(z4 ? 1 : 0);
                if (g14Var2 != null && g14Var2.c != null) {
                    long h = h14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = g14Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i14);
                            int i15 = i14 + 1;
                            int i16 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i16;
                                i14 = i15;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    cr5 b2 = cr5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new h12(f11Var, h, (byte) 4);
                    br5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                h14Var2 = h14Var;
                h14Var2.n(this.q ? 1 : 0, new vv1(this, h14Var2, z2, ml7Var2, e2));
                drawable2 = ml7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (ml7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new uv1(ml7Var, (byte) 0));
                ofFloat.addListener(new xv1(ml7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable4 = this.h;
            if (drawable4 instanceof ml7) {
                ml7 ml7Var3 = (ml7) drawable4;
                ml7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new uv1(ml7Var3, (byte) 1));
                ofFloat2.addListener(new yv1(ml7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (h14Var2 == null && this.G.l6 >= 0) {
            if (wtb.I.o() == this.q) {
                O0 = wtb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (wtb.O0(string3) != null && !wtb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (wtb.O0(string4) != null && wtb.O0(string4).o()) {
                    str = string4;
                }
                if (this.q) {
                    O0 = wtb.O0(str);
                } else {
                    O0 = wtb.O0(str2);
                }
            }
            c = 0;
            wtb.t(O0, false, this.q);
        } else {
            c = 0;
        }
        int i17 = ol.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        boolean z;
        bw1 bw1Var = this.G;
        if (bw1Var.Ba == null && this.f == null && this.g == null) {
            if (bw1Var.T7() && !lka.C0) {
                z = true;
            } else {
                z = false;
            }
            if (z || this.s) {
                this.s = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        wtb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(wtb.s0());
                t(1.0f);
            }
        }
    }

    public final void t(float f) {
        int i;
        int a;
        int i2;
        int a2;
        int i3;
        int a3;
        Bitmap bitmap;
        Bitmap bitmap2;
        int i4;
        if (!this.b.isEmpty()) {
            Paint e = e("paintChatActionBackground");
            Paint e2 = e("paintChatActionBackgroundSelected");
            Paint e3 = e("paintChatMessageBackgroundSelected");
            int i5 = this.B;
            boolean T7 = this.G.T7();
            int i6 = -1;
            if (this.C) {
                a = -1;
            } else {
                if (T7) {
                    i = wtb.Fa;
                } else {
                    i = wtb.Zc;
                }
                a = a(i, true);
            }
            if (this.C) {
                a2 = -1;
            } else {
                if (T7) {
                    i2 = wtb.Fa;
                } else {
                    i2 = wtb.ad;
                }
                a2 = a(i2, true);
            }
            if (this.C) {
                a3 = -1;
            } else {
                if (T7) {
                    i3 = wtb.Ha;
                } else {
                    i3 = wtb.ad;
                }
                a3 = a(i3, true);
            }
            if (!this.C) {
                if (T7) {
                    i4 = wtb.Ga;
                } else {
                    i4 = wtb.bd;
                }
                i6 = a(i4, true);
            }
            int i7 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i7 != 0) {
                i5 = lo2.f(f, this.z, i5);
                a = lo2.f(f, this.v, a);
                a2 = lo2.f(f, this.w, a2);
                a3 = lo2.f(f, this.x, a3);
                i6 = lo2.f(f, this.y, i6);
            }
            if (e != null && !this.C) {
                e.setColor(i5);
                e2.setColor(i5);
            }
            Paint e4 = e("paintChatActionText");
            if (e4 != null) {
                ((TextPaint) e4).linkColor = a2;
                e("paintChatActionText").setColor(a);
                e("paintChatBotButton").setColor(a3);
            }
            wtb.A1(a, getDrawable("drawableMsgStickerCheck"));
            wtb.A1(a, getDrawable("drawableMsgStickerClock"));
            wtb.A1(a, getDrawable("drawableMsgStickerHalfCheck"));
            wtb.A1(a, getDrawable("drawableMsgStickerPinned"));
            wtb.A1(a, getDrawable("drawableMsgStickerReplies"));
            wtb.A1(a, getDrawable("drawableMsgStickerViews"));
            wtb.A1(i6, getDrawable("drawableBotInline"));
            wtb.A1(i6, getDrawable("drawableBotLink"));
            wtb.A1(i6, getDrawable("drawableBotLock"));
            wtb.A1(i6, getDrawable("drawable_botInvite"));
            wtb.A1(i6, getDrawable("drawableCommentSticker"));
            wtb.A1(i6, getDrawable("drawableGoIcon"));
            wtb.A1(i6, getDrawable("drawableReplyIcon"));
            wtb.A1(i6, getDrawable("drawableShareIcon"));
            if (this.m != null && (bitmap = this.k) != null) {
                Rect rect = this.F;
                Rect rect2 = this.E;
                if (i7 != 0 && (bitmap2 = this.A) != null) {
                    this.p = false;
                    rect2.set(0, 0, bitmap2.getWidth(), this.A.getHeight());
                    rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                    this.m.drawBitmap(this.A, rect2, rect, (Paint) null);
                    Paint paint = this.l;
                    paint.setAlpha((int) (f * 255.0f));
                    rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
                    rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                    this.m.drawBitmap(this.k, rect2, rect, paint);
                    if (e != null) {
                        e.setShader(this.n);
                        e2.setShader(this.n);
                    }
                    if (e3 != null) {
                        e3.setShader(this.n);
                        return;
                    }
                    return;
                }
                this.p = true;
                rect2.set(0, 0, bitmap.getWidth(), this.k.getHeight());
                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
                if (e != null) {
                    e.setShader(this.o);
                    e2.setShader(this.o);
                }
                if (e3 != null) {
                    e3.setShader(this.o);
                }
            }
        }
    }
}
