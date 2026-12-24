package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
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
public final class xv1 implements k0c, dd7 {
    public SparseIntArray e;
    public e24 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public eb7 m;
    public eb7 n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Bitmap t;
    public int u;
    public boolean v;
    public boolean w;
    public final zv1 z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final uja c = new uja();
    public SparseIntArray d = new SparseIntArray();
    public final Rect x = new Rect();
    public final Rect y = new Rect();
    public boolean j = p0c.I.o();

    public xv1(zv1 zv1Var) {
        int i;
        int i2;
        w1c w1cVar;
        this.z = zv1Var;
        if (p(false)) {
            i = ((e) zv1Var).currentAccount;
            hh2 e = hh2.e(i);
            long j = zv1Var.m6;
            LongSparseArray longSparseArray = e.h;
            w1c w1cVar2 = (w1c) longSparseArray.get(j);
            if (w1cVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        w1cVar = new w1c(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        w1cVar = new w1c(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        w1cVar = new w1c(string, null);
                    }
                    w1cVar2 = w1cVar;
                    longSparseArray.put(j, w1cVar2);
                }
                w1cVar2 = null;
                longSparseArray.put(j, w1cVar2);
            }
            this.f = e.g(w1cVar2);
            i2 = ((e) zv1Var).currentAccount;
            TLRPC.WallPaper c = hh2.e(i2).c(zv1Var.m6);
            this.g = c;
            e24 e24Var = this.f;
            if (e24Var != null || c != null) {
                r(e24Var, c, false);
                bm.g3(new vc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            p0c.r1(true, true);
            return;
        }
        bm.g3(new vc((byte) 18));
    }

    @Override
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.j;
        }
        return p0c.I.o();
    }

    @Override
    public final ColorFilter b() {
        return p0c.p3;
    }

    @Override
    public final Paint c(String str) {
        if (this.f == null && this.h == null && !this.l) {
            return null;
        }
        int i = p0c.a;
        int i2 = 0;
        if (str != null) {
            char c = 65535;
            switch (str.hashCode()) {
                case -2115747302:
                    if (str.equals("paintChatMessageBackgroundSelected")) {
                        c = 0;
                        break;
                    }
                    break;
                case 561929466:
                    if (str.equals("paintChatActionBackground")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1897339317:
                    if (str.equals("paintChatActionBackgroundSelected")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    i2 = 3;
                    break;
                case 1:
                    i2 = 1;
                    break;
                case 2:
                    i2 = 2;
                    break;
            }
        }
        if (i2 != 0) {
            return this.c.c(i2);
        }
        return (Paint) this.b.get(str);
    }

    @Override
    public final uja d() {
        if (this.f == null && this.h == null && !this.l) {
            return p0c.X;
        }
        return this.c;
    }

    @Override
    public final boolean e() {
        return this.z.R7();
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        if (this.h == null && !this.l) {
            return p0c.X.e();
        }
        return this.c.e();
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
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = p0c.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return p0c.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = p0c.am.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return p0c.v0(null, i, false);
    }

    @Override
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return p0c.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return p0c.v0(null, i, false);
    }

    public final Drawable l() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable;
        }
        return p0c.r0();
    }

    public final void m() {
        Drawable eb7Var;
        for (Map.Entry entry : p0c.Vl.entrySet()) {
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
                    eb7Var = new eb7(0, false, false, this);
                    break;
                case 1:
                    eb7Var = new eb7(1, false, false, this);
                    break;
                case 2:
                    eb7Var = new eb7(1, false, true, this);
                    break;
                case 3:
                    eb7Var = new eb7(1, true, false, this);
                    break;
                case 4:
                    eb7Var = new eb7(0, true, true, this);
                    break;
                case 5:
                    eb7Var = new eb7(1, true, true, this);
                    break;
                case 6:
                    eb7Var = new eb7(0, false, true, this);
                    break;
                case 7:
                    eb7Var = new eb7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        eb7Var = constantState.newDrawable().mutate();
                    } else {
                        eb7Var = null;
                    }
                    if (eb7Var != null) {
                        int intValue = ((Integer) p0c.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            p0c.A1(h(intValue), eb7Var);
                            break;
                        }
                    }
                    break;
            }
            if (eb7Var != null) {
                this.a.put((String) entry.getKey(), eb7Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : p0c.Xl.entrySet()) {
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
            int intValue = ((Integer) p0c.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(h(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void o(android.graphics.drawable.Drawable r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv1.o(android.graphics.drawable.Drawable):void");
    }

    public final boolean p(boolean z) {
        TLRPC.User user;
        zv1 zv1Var = this.z;
        if (zv1Var.h == null) {
            if (z) {
                if (zv1Var.e == null && (user = zv1Var.f) != null && !user.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void q(defpackage.e24 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv1.q(e24, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void r(e24 e24Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        cp7 cp7Var;
        int i;
        int indexOfKey;
        int i2;
        int i3;
        ArrayList arrayList;
        n0c n0cVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        o0c o0cVar;
        boolean z2;
        Drawable drawable2;
        int i4;
        char c;
        o0c P0;
        int i5;
        o0c P02;
        e24 e24Var2 = e24Var;
        zv1 zv1Var = this.z;
        if (zv1Var.Ga != null) {
            return;
        }
        this.f = e24Var2;
        this.g = wallPaper;
        if (zv1Var.fragmentView != null) {
            drawable = zv1Var.n1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof cp7) {
            cp7Var = (cp7) drawable;
        } else {
            cp7Var = null;
        }
        if (cp7Var != null) {
            i = cp7Var.g;
        } else {
            i = 0;
        }
        if ((e24Var2 == null || e24Var2.a) && wallPaper == null && (indexOfKey = p0c.dm.indexOfKey(p0c.Wc)) >= 0) {
            p0c.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (e24Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = p0c.r0();
            if (r0 instanceof cp7) {
                ((cp7) r0).x(i);
            }
            this.h = null;
            if (p0c.I.o() == this.j) {
                P02 = p0c.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (p0c.P0(string) != null && !p0c.P0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (p0c.P0(string2) != null && p0c.P0(string2).o()) {
                    str = string2;
                }
                if (this.j) {
                    P02 = p0c.P0(str);
                } else {
                    P02 = p0c.P0(str2);
                }
            }
            p0c.q(P02, false, this.j);
            o(this.h);
            this.l = false;
            s();
            return;
        }
        this.l = false;
        if (a.b != null) {
            p0c.H(a.b, false);
        }
        if (e24Var2 != null) {
            i2 = ((e) this.z).currentAccount;
            boolean z3 = this.j;
            ArrayList arrayList2 = e24Var2.f;
            o0c i6 = e24Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((d24) e24Var2.f.get(z3 ? 1 : 0)).d;
                i3 = 0;
                d24 d24Var = (d24) ((es5) e24Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = d24Var.b(i7);
                TLRPC.TL_theme tL_theme = ((d24) e24Var2.f.get(z3 ? 1 : 0)).b;
                o0c o0cVar2 = new o0c(p0c.P0(p0c.p0(b)));
                arrayList = arrayList2;
                n0cVar = o0cVar2.c(d24Var.a(), b, tL_theme, i2, true);
                o0cVar2.u(n0cVar.a);
                i6 = o0cVar2;
            } else {
                i3 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                if (sparseArray != null) {
                    n0cVar = (n0c) sparseArray.get(((d24) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    n0cVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                sparseIntArray = p0c.S0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                if (str3 != null) {
                    sparseIntArray = p0c.S0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((d24) arrayList.get(z3 ? 1 : 0)).g = strArr[i3];
            if (n0cVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                n0cVar.d(sparseIntArray, clone);
                w1c w1cVar = e24Var2.c;
                if (w1cVar != null && !TextUtils.isEmpty(w1cVar.b) && (o0cVar = n0cVar.b) != null && o0cVar.b == null && !o0cVar.o()) {
                    n0c.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = p0c.am;
            for (int i8 = i3; i8 < sparseIntArray2.size(); i8++) {
                int keyAt = sparseIntArray2.keyAt(i8);
                int valueAt = sparseIntArray2.valueAt(i8);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = p0c.Zl;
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
        if (!TextUtils.isEmpty(hh2.h(this.g))) {
            Drawable drawable3 = this.h;
            i5 = ((e) this.z).currentAccount;
            this.h = cx8.e(drawable3, i5, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = aa2.d(this.h, wallPaper, this.j);
        } else {
            if (e24Var2.a) {
                o0c d = e24.d(this.j);
                i4 = ((e) this.z).currentAccount;
                p0c.G(d, e24Var2.g(i4, this.j ? 1 : 0), ((d24) e24Var2.f.get(this.j ? 1 : 0)).g, i, i3);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int h = h(p0c.ye);
                int h2 = h(p0c.ze);
                int h3 = h(p0c.Ae);
                int h4 = h(p0c.Be);
                cp7 cp7Var2 = new cp7();
                cp7Var2.v(e24Var2.j(this.j ? 1 : 0).settings.intensity, cp7Var2.t);
                TLRPC.Document e = e24Var2.e();
                if (cp7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    cp7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    cp7Var2.L.n0(cp7Var2.M);
                    if (cp7Var2.N) {
                        cp7Var2.L.H();
                    }
                }
                cp7Var2.L.b0(gu5.b(e), "80_80", null, null, null, 0);
                cp7Var2.L.M(1);
                cp7Var2.L.L(1);
                cp7Var2.i();
                cp7Var2.q(true, h, h2, h3, h4);
                cp7Var2.x(i);
                int f = cp7Var2.f();
                boolean z4 = this.j;
                n11 n11Var = new n11(this, cp7Var2, (byte) 19);
                d24 d24Var2 = (d24) e24Var2.f.get(z4 ? 1 : 0);
                if (d24Var2 != null && d24Var2.c != null) {
                    long h5 = e24Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = d24Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i10);
                            int i11 = i10 + 1;
                            int i12 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i12;
                                i10 = i11;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    gu5 b2 = gu5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.z1 = false;
                    imageReceiver2.b0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new f12(n11Var, h5, (byte) 4);
                    fu5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                e24Var2 = e24Var;
                e24Var2.n(this.j ? 1 : 0, new tv1(this, e24Var2, z2, cp7Var2, f));
                drawable2 = cp7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (cp7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new sv1(cp7Var, (byte) 0));
                ofFloat.addListener(new vv1(cp7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable4 = this.h;
            if (drawable4 instanceof cp7) {
                cp7 cp7Var3 = (cp7) drawable4;
                cp7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new sv1(cp7Var3, (byte) 1));
                ofFloat2.addListener(new wv1(cp7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (e24Var2 == null && this.z.m6 >= 0) {
            if (p0c.I.o() == this.j) {
                P0 = p0c.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (p0c.P0(string3) != null && !p0c.P0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (p0c.P0(string4) != null && p0c.P0(string4).o()) {
                    str = string4;
                }
                if (this.j) {
                    P0 = p0c.P0(str);
                } else {
                    P0 = p0c.P0(str2);
                }
            }
            c = 0;
            p0c.q(P0, false, this.j);
        } else {
            c = 0;
        }
        int i13 = bm.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        boolean z;
        zv1 zv1Var = this.z;
        if (zv1Var.Ga == null && this.f == null && this.g == null) {
            if (zv1Var.R7() && !hqa.B0) {
                z = true;
            } else {
                z = false;
            }
            if (z || this.l) {
                this.l = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        p0c.H(a.b, false);
                    }
                    m();
                    n();
                }
                o(p0c.r0());
                t(1.0f);
            }
        }
    }

    public final void t(float f) {
        int i;
        int k;
        int i2;
        int k2;
        int i3;
        int k3;
        Bitmap bitmap;
        int i4;
        if (!this.b.isEmpty()) {
            int i5 = this.u;
            boolean R7 = this.z.R7();
            int i6 = -1;
            if (this.v) {
                k = -1;
            } else {
                if (R7) {
                    i = p0c.za;
                } else {
                    i = p0c.Tc;
                }
                k = k(i, true);
            }
            if (this.v) {
                k2 = -1;
            } else {
                if (R7) {
                    i2 = p0c.za;
                } else {
                    i2 = p0c.Uc;
                }
                k2 = k(i2, true);
            }
            if (this.v) {
                k3 = -1;
            } else {
                if (R7) {
                    i3 = p0c.Ba;
                } else {
                    i3 = p0c.Uc;
                }
                k3 = k(i3, true);
            }
            if (!this.v) {
                if (R7) {
                    i4 = p0c.Aa;
                } else {
                    i4 = p0c.Vc;
                }
                i6 = k(i4, true);
            }
            int i7 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i7 != 0) {
                i5 = fp2.f(f, this.s, i5);
                k = fp2.f(f, this.o, k);
                k2 = fp2.f(f, this.p, k2);
                k3 = fp2.f(f, this.q, k3);
                i6 = fp2.f(f, this.r, i6);
            }
            boolean z = this.v;
            uja ujaVar = this.c;
            if (!z) {
                ujaVar.i(1).c.a(i5);
                ujaVar.i(2).c.a(i5);
            }
            Paint c = c("paintChatActionText");
            if (c != null) {
                ((TextPaint) c).linkColor = k2;
                c("paintChatActionText").setColor(k);
                c("paintChatBotButton").setColor(k3);
            }
            p0c.A1(k, getDrawable("drawableMsgStickerCheck"));
            p0c.A1(k, getDrawable("drawableMsgStickerClock"));
            p0c.A1(k, getDrawable("drawableMsgStickerHalfCheck"));
            p0c.A1(k, getDrawable("drawableMsgStickerPinned"));
            p0c.A1(k, getDrawable("drawableMsgStickerReplies"));
            p0c.A1(k, getDrawable("drawableMsgStickerViews"));
            p0c.A1(i6, getDrawable("drawableBotInline"));
            p0c.A1(i6, getDrawable("drawableBotLink"));
            p0c.A1(i6, getDrawable("drawableBotLock"));
            p0c.A1(i6, getDrawable("drawable_botInvite"));
            p0c.A1(i6, getDrawable("drawableCommentSticker"));
            p0c.A1(i6, getDrawable("drawableGoIcon"));
            p0c.A1(i6, getDrawable("drawableReplyIcon"));
            p0c.A1(i6, getDrawable("drawableShareIcon"));
            Bitmap bitmap2 = null;
            if (i7 != 0) {
                bitmap = this.t;
            } else {
                bitmap = null;
            }
            ujaVar.getClass();
            if (i7 < 0) {
                bitmap2 = bitmap;
            }
            if (ujaVar.h == bitmap2 && (bitmap2 == null || ujaVar.i == f)) {
                return;
            }
            ujaVar.h = bitmap2;
            ujaVar.i = f;
            ujaVar.j++;
        }
    }
}
