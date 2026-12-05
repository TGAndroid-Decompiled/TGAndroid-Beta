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
public final class zv1 implements hvb, ca7 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final bw1 G;
    public SparseIntArray e;
    public i14 f;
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
    public d87 t;
    public d87 u;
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
    public boolean q = lvb.I.o();

    public zv1(bw1 bw1Var) {
        int i;
        int i2;
        owb owbVar;
        this.G = bw1Var;
        if (p(false)) {
            i = ((e) bw1Var).currentAccount;
            qg2 e = qg2.e(i);
            long j = bw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            owb owbVar2 = (owb) longSparseArray.get(j);
            if (owbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        owbVar = new owb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        owbVar = new owb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        owbVar = new owb(string, null);
                    }
                    owbVar2 = owbVar;
                    longSparseArray.put(j, owbVar2);
                }
                owbVar2 = null;
                longSparseArray.put(j, owbVar2);
            }
            this.f = e.g(owbVar2);
            i2 = ((e) bw1Var).currentAccount;
            TLRPC.WallPaper c = qg2.e(i2).c(bw1Var.l6);
            this.g = c;
            i14 i14Var = this.f;
            if (i14Var != null || c != null) {
                r(i14Var, c, false);
                pl.e3(new sc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            lvb.r1(true, true);
            return;
        }
        pl.e3(new sc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return lvb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return lvb.w0(null, i, false);
    }

    @Override
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.q;
        }
        return lvb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h != null && (bitmap = this.j) != null && (bitmapShader = this.n) != null) {
            boolean z = this.p;
            Matrix matrix = this.c;
            if (z) {
                lvb.r(this.k, this.o, matrix, i, i2, f, f2);
                return;
            } else {
                lvb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
                return;
            }
        }
        lvb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return lvb.v3;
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
            return lvb.b1();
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
        if (this.s && (y0 = lvb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return lvb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = lvb.im.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return lvb.w0(null, i, false);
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
        return lvb.s0();
    }

    public final void m() {
        Drawable d87Var;
        for (Map.Entry entry : lvb.dm.entrySet()) {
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
                    d87Var = new d87(0, false, false, this);
                    break;
                case 1:
                    d87Var = new d87(1, false, false, this);
                    break;
                case 2:
                    d87Var = new d87(1, false, true, this);
                    break;
                case 3:
                    d87Var = new d87(1, true, false, this);
                    break;
                case 4:
                    d87Var = new d87(0, true, true, this);
                    break;
                case 5:
                    d87Var = new d87(1, true, true, this);
                    break;
                case 6:
                    d87Var = new d87(0, false, true, this);
                    break;
                case 7:
                    d87Var = new d87(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        d87Var = constantState.newDrawable().mutate();
                    } else {
                        d87Var = null;
                    }
                    if (d87Var != null) {
                        int intValue = ((Integer) lvb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            lvb.A1(i(intValue), d87Var);
                            break;
                        }
                    }
                    break;
            }
            if (d87Var != null) {
                this.a.put((String) entry.getKey(), d87Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : lvb.fm.entrySet()) {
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
            int intValue = ((Integer) lvb.gm.get((String) entry.getKey())).intValue();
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

    public final void q(defpackage.i14 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.q(i14, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void r(i14 i14Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        yl7 yl7Var;
        int i;
        int indexOfKey;
        int i2;
        int i3;
        ArrayList arrayList;
        jvb jvbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        kvb kvbVar;
        boolean z2;
        Drawable drawable2;
        int i4;
        char c;
        kvb O0;
        int i5;
        kvb O02;
        i14 i14Var2 = i14Var;
        bw1 bw1Var = this.G;
        if (bw1Var.Ba != null) {
            return;
        }
        this.f = i14Var2;
        this.g = wallPaper;
        if (bw1Var.fragmentView != null) {
            drawable = bw1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof yl7) {
            yl7Var = (yl7) drawable;
        } else {
            yl7Var = null;
        }
        if (yl7Var != null) {
            i = yl7Var.g;
        } else {
            i = 0;
        }
        if ((i14Var2 == null || i14Var2.a) && wallPaper == null && (indexOfKey = lvb.lm.indexOfKey(lvb.cd)) >= 0) {
            lvb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (i14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = lvb.s0();
            if (s0 instanceof yl7) {
                ((yl7) s0).w(i);
            }
            this.h = null;
            if (lvb.I.o() == this.q) {
                O02 = lvb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (lvb.O0(string) != null && !lvb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (lvb.O0(string2) != null && lvb.O0(string2).o()) {
                    str = string2;
                }
                if (this.q) {
                    O02 = lvb.O0(str);
                } else {
                    O02 = lvb.O0(str2);
                }
            }
            lvb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            lvb.J(a.b, false);
        }
        if (i14Var2 != null) {
            i2 = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = i14Var2.f;
            kvb i6 = i14Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((h14) i14Var2.f.get(z3 ? 1 : 0)).d;
                i3 = 0;
                h14 h14Var = (h14) ((kp5) i14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = h14Var.b(i7);
                TLRPC.TL_theme tL_theme = ((h14) i14Var2.f.get(z3 ? 1 : 0)).b;
                kvb kvbVar2 = new kvb(lvb.O0(lvb.q0(b)));
                arrayList = arrayList2;
                jvbVar = kvbVar2.c(h14Var.a(), b, tL_theme, i2, true);
                kvbVar2.u(jvbVar.a);
                i6 = kvbVar2;
            } else {
                i3 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                if (sparseArray != null) {
                    jvbVar = (jvb) sparseArray.get(((h14) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    jvbVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                sparseIntArray = lvb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                if (str3 != null) {
                    sparseIntArray = lvb.R0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((h14) arrayList.get(z3 ? 1 : 0)).g = strArr[i3];
            if (jvbVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                jvbVar.d(sparseIntArray, clone);
                owb owbVar = i14Var2.c;
                if (owbVar != null && !TextUtils.isEmpty(owbVar.b) && (kvbVar = jvbVar.b) != null && kvbVar.b == null && !kvbVar.o()) {
                    jvb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = lvb.im;
            for (int i8 = i3; i8 < sparseIntArray2.size(); i8++) {
                int keyAt = sparseIntArray2.keyAt(i8);
                int valueAt = sparseIntArray2.valueAt(i8);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = lvb.hm;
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
            this.h = dt8.e(drawable3, i5, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = u92.d(this.h, wallPaper, this.q);
        } else {
            if (i14Var2.a) {
                kvb d = i14.d(this.q);
                i4 = ((e) this.G).currentAccount;
                lvb.I(d, i14Var2.g(i4, this.q ? 1 : 0), ((h14) i14Var2.f.get(this.q ? 1 : 0)).g, i, i3);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int i10 = i(lvb.Ee);
                int i11 = i(lvb.Fe);
                int i12 = i(lvb.Ge);
                int i13 = i(lvb.He);
                yl7 yl7Var2 = new yl7();
                yl7Var2.u(i14Var2.j(this.q ? 1 : 0).settings.intensity, yl7Var2.t);
                TLRPC.Document e = i14Var2.e();
                if (yl7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    yl7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    yl7Var2.L.p0(yl7Var2.M);
                    if (yl7Var2.N) {
                        yl7Var2.L.I();
                    }
                }
                yl7Var2.L.d0(lr5.b(e), "80_80", null, null, null, 0);
                yl7Var2.L.N(1);
                yl7Var2.L.M(1);
                yl7Var2.h();
                yl7Var2.p(true, i10, i11, i12, i13);
                yl7Var2.w(i);
                int e2 = yl7Var2.e();
                boolean z4 = this.q;
                g11 g11Var = new g11(this, yl7Var2, (byte) 19);
                h14 h14Var2 = (h14) i14Var2.f.get(z4 ? 1 : 0);
                if (h14Var2 != null && h14Var2.c != null) {
                    long h = i14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = h14Var2.c.gift;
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
                    lr5 b2 = lr5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new h12(g11Var, h, (byte) 4);
                    kr5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                i14Var2 = i14Var;
                i14Var2.n(this.q ? 1 : 0, new vv1(this, i14Var2, z2, yl7Var2, e2));
                drawable2 = yl7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (yl7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new uv1(yl7Var, (byte) 0));
                ofFloat.addListener(new xv1(yl7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable4 = this.h;
            if (drawable4 instanceof yl7) {
                yl7 yl7Var3 = (yl7) drawable4;
                yl7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new uv1(yl7Var3, (byte) 1));
                ofFloat2.addListener(new yv1(yl7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (i14Var2 == null && this.G.l6 >= 0) {
            if (lvb.I.o() == this.q) {
                O0 = lvb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (lvb.O0(string3) != null && !lvb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (lvb.O0(string4) != null && lvb.O0(string4).o()) {
                    str = string4;
                }
                if (this.q) {
                    O0 = lvb.O0(str);
                } else {
                    O0 = lvb.O0(str2);
                }
            }
            c = 0;
            lvb.t(O0, false, this.q);
        } else {
            c = 0;
        }
        int i17 = pl.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        boolean z;
        bw1 bw1Var = this.G;
        if (bw1Var.Ba == null && this.f == null && this.g == null) {
            if (bw1Var.T7() && !tla.C0) {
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
                        lvb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(lvb.s0());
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
                    i = lvb.Fa;
                } else {
                    i = lvb.Zc;
                }
                a = a(i, true);
            }
            if (this.C) {
                a2 = -1;
            } else {
                if (T7) {
                    i2 = lvb.Fa;
                } else {
                    i2 = lvb.ad;
                }
                a2 = a(i2, true);
            }
            if (this.C) {
                a3 = -1;
            } else {
                if (T7) {
                    i3 = lvb.Ha;
                } else {
                    i3 = lvb.ad;
                }
                a3 = a(i3, true);
            }
            if (!this.C) {
                if (T7) {
                    i4 = lvb.Ga;
                } else {
                    i4 = lvb.bd;
                }
                i6 = a(i4, true);
            }
            int i7 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i7 != 0) {
                i5 = mo2.f(f, this.z, i5);
                a = mo2.f(f, this.v, a);
                a2 = mo2.f(f, this.w, a2);
                a3 = mo2.f(f, this.x, a3);
                i6 = mo2.f(f, this.y, i6);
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
            lvb.A1(a, getDrawable("drawableMsgStickerCheck"));
            lvb.A1(a, getDrawable("drawableMsgStickerClock"));
            lvb.A1(a, getDrawable("drawableMsgStickerHalfCheck"));
            lvb.A1(a, getDrawable("drawableMsgStickerPinned"));
            lvb.A1(a, getDrawable("drawableMsgStickerReplies"));
            lvb.A1(a, getDrawable("drawableMsgStickerViews"));
            lvb.A1(i6, getDrawable("drawableBotInline"));
            lvb.A1(i6, getDrawable("drawableBotLink"));
            lvb.A1(i6, getDrawable("drawableBotLock"));
            lvb.A1(i6, getDrawable("drawable_botInvite"));
            lvb.A1(i6, getDrawable("drawableCommentSticker"));
            lvb.A1(i6, getDrawable("drawableGoIcon"));
            lvb.A1(i6, getDrawable("drawableReplyIcon"));
            lvb.A1(i6, getDrawable("drawableShareIcon"));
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
