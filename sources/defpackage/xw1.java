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
public final class xw1 implements f6c, rh7 {
    public SparseIntArray e;
    public a54 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public sf7 m;
    public sf7 n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Bitmap t;
    public int u;
    public boolean v;
    public boolean w;
    public final zw1 z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final vpa c = new vpa();
    public SparseIntArray d = new SparseIntArray();
    public final Rect x = new Rect();
    public final Rect y = new Rect();
    public boolean j = j6c.I.o();

    public xw1(zw1 zw1Var) {
        int i;
        int i2;
        r7c r7cVar;
        this.z = zw1Var;
        if (q(false)) {
            i = ((e) zw1Var).currentAccount;
            ki2 e = ki2.e(i);
            long j = zw1Var.o6;
            LongSparseArray longSparseArray = e.h;
            r7c r7cVar2 = (r7c) longSparseArray.get(j);
            if (r7cVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        r7cVar = new r7c(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        r7cVar = new r7c(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        r7cVar = new r7c(string, null);
                    }
                    r7cVar2 = r7cVar;
                    longSparseArray.put(j, r7cVar2);
                }
                r7cVar2 = null;
                longSparseArray.put(j, r7cVar2);
            }
            this.f = e.g(r7cVar2);
            i2 = ((e) zw1Var).currentAccount;
            TLRPC.WallPaper c = ki2.e(i2).c(zw1Var.o6);
            this.g = c;
            a54 a54Var = this.f;
            if (a54Var != null || c != null) {
                s(a54Var, c, false);
                cm.f3(new vc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            j6c.r1(true, true);
            return;
        }
        cm.f3(new vc((byte) 18));
    }

    @Override
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.j;
        }
        return j6c.I.o();
    }

    @Override
    public final ColorFilter b() {
        return j6c.p3;
    }

    @Override
    public final Paint c(String str) {
        if (this.f == null && this.h == null && !this.l) {
            return null;
        }
        int i = j6c.a;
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
    public final vpa d() {
        if (this.f == null && this.h == null && !this.l) {
            return j6c.X;
        }
        return this.c;
    }

    @Override
    public final boolean e() {
        return this.z.X7();
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        if (this.h == null && !this.l) {
            return j6c.X.e();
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
    public final int i(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = j6c.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return j6c.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = j6c.am.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return j6c.v0(null, i, false);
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
        return l(i, false);
    }

    public final int l(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return j6c.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return j6c.v0(null, i, false);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable;
        }
        return j6c.q0();
    }

    public final void n() {
        Drawable sf7Var;
        for (Map.Entry entry : j6c.Vl.entrySet()) {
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
                    sf7Var = new sf7(0, false, false, this);
                    break;
                case 1:
                    sf7Var = new sf7(1, false, false, this);
                    break;
                case 2:
                    sf7Var = new sf7(1, false, true, this);
                    break;
                case 3:
                    sf7Var = new sf7(1, true, false, this);
                    break;
                case 4:
                    sf7Var = new sf7(0, true, true, this);
                    break;
                case 5:
                    sf7Var = new sf7(1, true, true, this);
                    break;
                case 6:
                    sf7Var = new sf7(0, false, true, this);
                    break;
                case 7:
                    sf7Var = new sf7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        sf7Var = constantState.newDrawable().mutate();
                    } else {
                        sf7Var = null;
                    }
                    if (sf7Var != null) {
                        int intValue = ((Integer) j6c.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            j6c.A1(i(intValue), sf7Var);
                            break;
                        }
                    }
                    break;
            }
            if (sf7Var != null) {
                this.a.put((String) entry.getKey(), sf7Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : j6c.Xl.entrySet()) {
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
            int intValue = ((Integer) j6c.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(i(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(android.graphics.drawable.Drawable r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw1.p(android.graphics.drawable.Drawable):void");
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        zw1 zw1Var = this.z;
        if (zw1Var.h == null) {
            if (z) {
                if (zw1Var.e == null && (user = zw1Var.f) != null && !user.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void r(defpackage.a54 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw1.r(a54, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void s(a54 a54Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        rt7 rt7Var;
        int i;
        int indexOfKey;
        int i2;
        int i3;
        ArrayList arrayList;
        h6c h6cVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        i6c i6cVar;
        boolean z2;
        Drawable drawable2;
        int i4;
        char c;
        i6c O0;
        int i5;
        i6c O02;
        a54 a54Var2 = a54Var;
        zw1 zw1Var = this.z;
        if (zw1Var.Ia != null) {
            return;
        }
        this.f = a54Var2;
        this.g = wallPaper;
        if (zw1Var.fragmentView != null) {
            drawable = zw1Var.p1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof rt7) {
            rt7Var = (rt7) drawable;
        } else {
            rt7Var = null;
        }
        if (rt7Var != null) {
            i = rt7Var.g;
        } else {
            i = 0;
        }
        if ((a54Var2 == null || a54Var2.a) && wallPaper == null && (indexOfKey = j6c.dm.indexOfKey(j6c.Wc)) >= 0) {
            j6c.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (a54Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable q0 = j6c.q0();
            if (q0 instanceof rt7) {
                ((rt7) q0).x(i);
            }
            this.h = null;
            if (j6c.I.o() == this.j) {
                O02 = j6c.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (j6c.O0(string) != null && !j6c.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (j6c.O0(string2) != null && j6c.O0(string2).o()) {
                    str = string2;
                }
                if (this.j) {
                    O02 = j6c.O0(str);
                } else {
                    O02 = j6c.O0(str2);
                }
            }
            j6c.q(O02, false, this.j);
            p(this.h);
            this.l = false;
            t();
            return;
        }
        this.l = false;
        if (a.b != null) {
            j6c.G(a.b, false);
        }
        if (a54Var2 != null) {
            i2 = ((e) this.z).currentAccount;
            boolean z3 = this.j;
            ArrayList arrayList2 = a54Var2.f;
            i6c i6 = a54Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((z44) a54Var2.f.get(z3 ? 1 : 0)).d;
                i3 = 0;
                z44 z44Var = (z44) ((lw5) a54Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = z44Var.b(i7);
                TLRPC.TL_theme tL_theme = ((z44) a54Var2.f.get(z3 ? 1 : 0)).b;
                i6c i6cVar2 = new i6c(j6c.O0(j6c.o0(b)));
                arrayList = arrayList2;
                h6cVar = i6cVar2.c(z44Var.a(), b, tL_theme, i2, true);
                i6cVar2.u(h6cVar.a);
                i6 = i6cVar2;
            } else {
                i3 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.e0;
                if (sparseArray != null) {
                    h6cVar = (h6c) sparseArray.get(((z44) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    h6cVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                sparseIntArray = j6c.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                if (str3 != null) {
                    sparseIntArray = j6c.R0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((z44) arrayList.get(z3 ? 1 : 0)).g = strArr[i3];
            if (h6cVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                h6cVar.d(sparseIntArray, clone);
                r7c r7cVar = a54Var2.c;
                if (r7cVar != null && !TextUtils.isEmpty(r7cVar.b) && (i6cVar = h6cVar.b) != null && i6cVar.b == null && !i6cVar.o()) {
                    h6c.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = j6c.am;
            for (int i8 = i3; i8 < sparseIntArray2.size(); i8++) {
                int keyAt = sparseIntArray2.keyAt(i8);
                int valueAt = sparseIntArray2.valueAt(i8);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = j6c.Zl;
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
        if (!TextUtils.isEmpty(ki2.h(this.g))) {
            Drawable drawable3 = this.h;
            i5 = ((e) this.z).currentAccount;
            this.h = f29.e(drawable3, i5, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = eb2.d(this.h, wallPaper, this.j);
        } else {
            if (a54Var2.a) {
                i6c d = a54.d(this.j);
                i4 = ((e) this.z).currentAccount;
                j6c.F(d, a54Var2.g(i4, this.j ? 1 : 0), ((z44) a54Var2.f.get(this.j ? 1 : 0)).g, i, i3);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int i10 = i(j6c.ye);
                int i11 = i(j6c.ze);
                int i12 = i(j6c.Ae);
                int i13 = i(j6c.Be);
                rt7 rt7Var2 = new rt7();
                rt7Var2.v(a54Var2.j(this.j ? 1 : 0).settings.intensity, rt7Var2.t);
                TLRPC.Document e = a54Var2.e();
                if (rt7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    rt7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    rt7Var2.L.o0(rt7Var2.M);
                    if (rt7Var2.N) {
                        rt7Var2.L.H();
                    }
                }
                rt7Var2.L.c0(qy5.b(e), "80_80", null, null, null, 0);
                rt7Var2.L.M(1);
                rt7Var2.L.L(1);
                rt7Var2.i();
                rt7Var2.q(true, i10, i11, i12, i13);
                rt7Var2.x(i);
                int f = rt7Var2.f();
                boolean z4 = this.j;
                g21 g21Var = new g21(this, rt7Var2, (byte) 19);
                z44 z44Var2 = (z44) a54Var2.f.get(z4 ? 1 : 0);
                if (z44Var2 != null && z44Var2.c != null) {
                    long h = a54Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = z44Var2.c.gift;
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
                    qy5 b2 = qy5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.c0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new o22(g21Var, h, (byte) 4);
                    py5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                a54Var2 = a54Var;
                a54Var2.n(this.j ? 1 : 0, new tw1(this, a54Var2, z2, rt7Var2, f));
                drawable2 = rt7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (rt7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new sw1(rt7Var, (byte) 0));
                ofFloat.addListener(new vw1(rt7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable4 = this.h;
            if (drawable4 instanceof rt7) {
                rt7 rt7Var3 = (rt7) drawable4;
                rt7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new sw1(rt7Var3, (byte) 1));
                ofFloat2.addListener(new ww1(rt7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (a54Var2 == null && this.z.o6 >= 0) {
            if (j6c.I.o() == this.j) {
                O0 = j6c.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (j6c.O0(string3) != null && !j6c.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (j6c.O0(string4) != null && j6c.O0(string4).o()) {
                    str = string4;
                }
                if (this.j) {
                    O0 = j6c.O0(str);
                } else {
                    O0 = j6c.O0(str2);
                }
            }
            c = 0;
            j6c.q(O0, false, this.j);
        } else {
            c = 0;
        }
        int i17 = cm.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        boolean z;
        zw1 zw1Var = this.z;
        if (zw1Var.Ia == null && this.f == null && this.g == null) {
            if (zw1Var.X7() && !hwa.C0) {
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
                        j6c.G(a.b, false);
                    }
                    n();
                    o();
                }
                p(j6c.q0());
                u(1.0f);
            }
        }
    }

    public final void u(float f) {
        int i;
        int l;
        int i2;
        int l2;
        int i3;
        int l3;
        Bitmap bitmap;
        int i4;
        if (!this.b.isEmpty()) {
            int i5 = this.u;
            boolean X7 = this.z.X7();
            int i6 = -1;
            if (this.v) {
                l = -1;
            } else {
                if (X7) {
                    i = j6c.za;
                } else {
                    i = j6c.Tc;
                }
                l = l(i, true);
            }
            if (this.v) {
                l2 = -1;
            } else {
                if (X7) {
                    i2 = j6c.za;
                } else {
                    i2 = j6c.Uc;
                }
                l2 = l(i2, true);
            }
            if (this.v) {
                l3 = -1;
            } else {
                if (X7) {
                    i3 = j6c.Ba;
                } else {
                    i3 = j6c.Uc;
                }
                l3 = l(i3, true);
            }
            if (!this.v) {
                if (X7) {
                    i4 = j6c.Aa;
                } else {
                    i4 = j6c.Vc;
                }
                i6 = l(i4, true);
            }
            int i7 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i7 != 0) {
                i5 = lq2.f(f, this.s, i5);
                l = lq2.f(f, this.o, l);
                l2 = lq2.f(f, this.p, l2);
                l3 = lq2.f(f, this.q, l3);
                i6 = lq2.f(f, this.r, i6);
            }
            boolean z = this.v;
            vpa vpaVar = this.c;
            if (!z) {
                vpaVar.i(1).c.a(i5);
                vpaVar.i(2).c.a(i5);
            }
            Paint c = c("paintChatActionText");
            if (c != null) {
                ((TextPaint) c).linkColor = l2;
                c("paintChatActionText").setColor(l);
                c("paintChatBotButton").setColor(l3);
            }
            j6c.A1(l, getDrawable("drawableMsgStickerCheck"));
            j6c.A1(l, getDrawable("drawableMsgStickerClock"));
            j6c.A1(l, getDrawable("drawableMsgStickerHalfCheck"));
            j6c.A1(l, getDrawable("drawableMsgStickerPinned"));
            j6c.A1(l, getDrawable("drawableMsgStickerReplies"));
            j6c.A1(l, getDrawable("drawableMsgStickerViews"));
            j6c.A1(i6, getDrawable("drawableBotInline"));
            j6c.A1(i6, getDrawable("drawableBotLink"));
            j6c.A1(i6, getDrawable("drawableBotLock"));
            j6c.A1(i6, getDrawable("drawable_botInvite"));
            j6c.A1(i6, getDrawable("drawableCommentSticker"));
            j6c.A1(i6, getDrawable("drawableGoIcon"));
            j6c.A1(i6, getDrawable("drawableReplyIcon"));
            j6c.A1(i6, getDrawable("drawableShareIcon"));
            Bitmap bitmap2 = null;
            if (i7 != 0) {
                bitmap = this.t;
            } else {
                bitmap = null;
            }
            vpaVar.getClass();
            if (i7 < 0) {
                bitmap2 = bitmap;
            }
            if (vpaVar.h == bitmap2 && (bitmap2 == null || vpaVar.i == f)) {
                return;
            }
            vpaVar.h = bitmap2;
            vpaVar.i = f;
            vpaVar.j++;
        }
    }

    @Override
    public final f6c h() {
        return this;
    }
}
