package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
public final class wv1 implements ule, yc7 {
    public final yv1 B;
    public SparseIntArray e;
    public y24 f;
    public m4d g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public boolean m;
    public boolean n;
    public db7 o;
    public db7 p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public Bitmap v;
    public int w;
    public boolean x;
    public boolean y;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final via c = new via();
    public SparseIntArray d = new SparseIntArray();
    public final Rect z = new Rect();
    public final Rect A = new Rect();
    public boolean j = yle.I.o();

    public wv1(yv1 yv1Var) {
        int i;
        int i2;
        fne fneVar;
        this.B = yv1Var;
        if (q(false)) {
            i = ((e) yv1Var).currentAccount;
            tg2 e = tg2.e(i);
            long j = yv1Var.q6;
            LongSparseArray longSparseArray = e.h;
            fne fneVar2 = (fne) longSparseArray.get(j);
            if (fneVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        fneVar = new fne(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        fneVar = new fne(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        fneVar = new fne(string, null);
                    }
                    fneVar2 = fneVar;
                    longSparseArray.put(j, fneVar2);
                }
                fneVar2 = null;
                longSparseArray.put(j, fneVar2);
            }
            this.f = e.g(fneVar2);
            i2 = ((e) yv1Var).currentAccount;
            m4d c = tg2.e(i2).c(yv1Var.q6);
            this.g = c;
            y24 y24Var = this.f;
            if (y24Var != null || c != null) {
                t(y24Var, c, false);
                nm.h3(new sd((byte) 18));
            }
        }
        u();
        if (ThemeEditorView.p == null) {
            yle.s1(true, true);
            return;
        }
        nm.h3(new sd((byte) 18));
    }

    @Override
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.j;
        }
        return yle.I.o();
    }

    @Override
    public final ColorFilter b() {
        return yle.p3;
    }

    @Override
    public final Paint c(String str) {
        y24 y24Var = this.f;
        HashMap hashMap = this.b;
        if (y24Var == null && this.h == null && !this.l) {
            if (this.n && yle.N0(str) == 0) {
                return (Paint) hashMap.get(str);
            }
            return null;
        }
        int N0 = yle.N0(str);
        if (N0 != 0) {
            return this.c.c(N0);
        }
        return (Paint) hashMap.get(str);
    }

    @Override
    public final via d() {
        if (this.f == null && this.h == null && !this.l) {
            return yle.X;
        }
        return this.c;
    }

    @Override
    public final boolean e() {
        return apa.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        if (this.h == null && !this.l) {
            return yle.X.e();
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
        if (this.l && (x0 = yle.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return yle.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = yle.am.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return yle.v0(null, i, false);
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
            return yle.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return yle.v0(null, i, false);
    }

    public final int l(int i, int i2) {
        if (this.x) {
            return -1;
        }
        if (!apa.B0) {
            i = i2;
        }
        return k(i, true);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable;
        }
        return yle.r0();
    }

    public final void n() {
        Drawable db7Var;
        this.m = apa.B0;
        for (Map.Entry entry : yle.Vl.entrySet()) {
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
                    db7Var = new db7(0, false, false, this);
                    break;
                case 1:
                    db7Var = new db7(1, false, false, this);
                    break;
                case 2:
                    db7Var = new db7(1, false, true, this);
                    break;
                case 3:
                    db7Var = new db7(1, true, false, this);
                    break;
                case 4:
                    db7Var = new db7(0, true, true, this);
                    break;
                case 5:
                    db7Var = new db7(1, true, true, this);
                    break;
                case 6:
                    db7Var = new db7(0, false, true, this);
                    break;
                case 7:
                    db7Var = new db7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        db7Var = constantState.newDrawable().mutate();
                    } else {
                        db7Var = null;
                    }
                    if (db7Var != null) {
                        int intValue = ((Integer) yle.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            yle.B1(yle.u0(intValue, this), db7Var);
                            break;
                        }
                    }
                    break;
            }
            if (db7Var != null) {
                this.a.put((String) entry.getKey(), db7Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : yle.Xl.entrySet()) {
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
            int intValue = ((Integer) yle.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(yle.u0(intValue, this));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(Drawable drawable) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        v87 v87Var;
        Bitmap bitmap;
        int i;
        float f3;
        float f4;
        float f5;
        float f6;
        int i2;
        Drawable drawable2 = drawable;
        if (this.B.La != null) {
            return;
        }
        int i3 = nm.q(drawable2)[0];
        int k = k(yle.Wc, false);
        int i4 = yle.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean z3 = apa.B0;
        if (z3) {
            i3 = so2.l(k(yle.ya, false), k(yle.oa, false));
        }
        this.w = i3;
        if (drawable2 instanceof w92) {
            w92 w92Var = (w92) drawable2;
            if (w92Var.f == null) {
                f = w92Var.d;
            } else {
                f = 0.0f;
            }
            drawable2 = w92Var.c(false);
        } else {
            f = 0.0f;
        }
        if (!z3 && ((drawable2 instanceof bp7) || (drawable2 instanceof BitmapDrawable))) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        y24 y24Var = this.f;
        if (y24Var != null && y24Var.h() != null && this.j) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = this.x;
        this.y = z4;
        if (z4) {
            if (drawable2 instanceof BitmapDrawable) {
                Bitmap bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                int i5 = 40;
                if (bitmap2.getWidth() > bitmap2.getHeight()) {
                    i2 = (int) ((40.0f / bitmap2.getWidth()) * bitmap2.getHeight());
                } else {
                    i5 = (int) ((40.0f / bitmap2.getHeight()) * bitmap2.getWidth());
                    i2 = 40;
                }
                bitmap = Bitmap.createBitmap(i5, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmap);
                f2 = 0.0f;
                int width = bitmap2.getWidth();
                int height = bitmap2.getHeight();
                Rect rect = this.z;
                rect.set(0, 0, width, height);
                Rect rect2 = this.A;
                rect2.set(0, 0, i5, i2);
                canvas.drawBitmap(bitmap2, rect, rect2, (Paint) null);
                Utilities.blurBitmap(bitmap, 3);
                canvas.drawColor(so2.p(-16777216, (int) (f * 255.0f)));
                v87Var = null;
            } else {
                f2 = 0.0f;
                bp7 bp7Var = (bp7) drawable2;
                bitmap = bp7Var.h;
                int i6 = uwa.W;
                v87Var = new v87(bp7Var, (byte) 28);
                if (z2) {
                    bitmap = Bitmap.createBitmap(bitmap);
                    new Canvas(bitmap).drawColor(-870178270);
                }
            }
        } else {
            f2 = 0.0f;
            v87Var = null;
            bitmap = null;
        }
        via viaVar = this.c;
        viaVar.h(bitmap, v87Var);
        viaVar.i(1).c.a(i3);
        viaVar.i(2).c.a(i3);
        if (this.x) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (drawable2 instanceof bp7) {
                float f7 = -0.06f;
                if (((bp7) drawable2).s >= f2) {
                    colorMatrix.setSaturation(1.6f);
                    if (this.j) {
                        f6 = 0.97f;
                    } else {
                        f6 = 0.92f;
                    }
                    nm.p2(colorMatrix, f6);
                    if (this.j) {
                        f7 = 0.12f;
                    }
                    nm.h(colorMatrix, f7);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (this.j) {
                        f5 = 0.4f;
                    } else {
                        f5 = 0.8f;
                    }
                    nm.p2(colorMatrix, f5);
                    if (this.j) {
                        f7 = 0.08f;
                    }
                    nm.h(colorMatrix, f7);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (this.j) {
                    f3 = 0.9f;
                } else {
                    f3 = 0.84f;
                }
                nm.p2(colorMatrix, f3);
                if (this.j) {
                    f4 = 0.04f;
                } else {
                    f4 = 0.06f;
                }
                nm.h(colorMatrix, f4);
            }
            viaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            nm.i(colorMatrix2, 0.26f);
            nm.p2(colorMatrix2, 0.92f);
            viaVar.f(2, colorMatrix2, 255);
        } else {
            viaVar.f(1, null, 255);
            viaVar.f(2, null, 255);
        }
        if (this.y) {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            nm.i(colorMatrix3, 2.5f);
            nm.p2(colorMatrix3, 0.75f);
            i = 3;
            viaVar.f(3, colorMatrix3, 64);
        } else {
            i = 3;
            viaVar.f(3, null, 255);
        }
        if (k2 == 0) {
            k2 = h(i4);
        }
        viaVar.i(i).c.a(k2);
    }

    public final boolean q(boolean z) {
        k2d k2dVar;
        yv1 yv1Var = this.B;
        if (yv1Var.h == null) {
            if (z) {
                if (yv1Var.e == null && (k2dVar = yv1Var.f) != null && !k2dVar.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void r() {
        for (Map.Entry entry : this.a.entrySet()) {
            int intValue = ((Integer) yle.Wl.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !(entry.getValue() instanceof db7)) {
                String str = (String) entry.getKey();
                str.getClass();
                char c = 65535;
                switch (str.hashCode()) {
                    case -2139541533:
                        if (str.equals("drawableBotLink")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -2139536108:
                        if (str.equals("drawableBotLock")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1942023314:
                        if (str.equals("drawableMsgStickerCheck")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -1941894540:
                        if (str.equals("drawableMsgStickerClock")) {
                            c = 3;
                            break;
                        }
                        break;
                    case -1924445996:
                        if (str.equals("drawableMsgStickerViews")) {
                            c = 4;
                            break;
                        }
                        break;
                    case -1916404242:
                        if (str.equals("drawableMsgStickerReplies")) {
                            c = 5;
                            break;
                        }
                        break;
                    case -1681364486:
                        if (str.equals("drawableShareIcon")) {
                            c = 6;
                            break;
                        }
                        break;
                    case -1048398513:
                        if (str.equals("drawable_botInvite")) {
                            c = 7;
                            break;
                        }
                        break;
                    case -820086244:
                        if (str.equals("drawableCommentSticker")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case -533024891:
                        if (str.equals("drawableReplyIcon")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case -366942213:
                        if (str.equals("drawableMsgStickerHalfCheck")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 300200498:
                        if (str.equals("drawableMsgStickerPinned")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 349964223:
                        if (str.equals("drawableGoIcon")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 1108593730:
                        if (str.equals("drawableBotInline")) {
                            c = '\r';
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case '\b':
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        yle.B1(yle.u0(intValue, this), (Drawable) entry.getValue());
                        continue;
                }
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue2 = ((Integer) yle.Yl.get((String) entry2.getKey())).intValue();
            if (intValue2 >= 0) {
                String str2 = (String) entry2.getKey();
                if (!"paintChatActionText".equals(str2) && !"paintChatBotButton".equals(str2)) {
                    ((Paint) entry2.getValue()).setColor(yle.u0(intValue2, this));
                }
            }
        }
    }

    public final void s(defpackage.y24 r14, defpackage.m4d r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wv1.s(y24, m4d, boolean, java.lang.Boolean, boolean):void");
    }

    public final void t(y24 y24Var, m4d m4dVar, boolean z) {
        Drawable drawable;
        bp7 bp7Var;
        int i;
        int indexOfKey;
        int i2;
        int i3;
        int i4;
        int i5;
        wle wleVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        xle xleVar;
        jsc jscVar;
        boolean z2;
        Drawable drawable2;
        int i6;
        char c;
        xle Q0;
        int i7;
        xle Q02;
        y24 y24Var2 = y24Var;
        yv1 yv1Var = this.B;
        if (yv1Var.La != null) {
            return;
        }
        this.f = y24Var2;
        this.g = m4dVar;
        if (yv1Var.fragmentView != null) {
            drawable = yv1Var.q1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof bp7) {
            bp7Var = (bp7) drawable;
        } else {
            bp7Var = null;
        }
        if (bp7Var != null) {
            i = bp7Var.g;
        } else {
            i = 0;
        }
        if ((y24Var2 == null || y24Var2.a) && m4dVar == null && (indexOfKey = yle.dm.indexOfKey(yle.Wc)) >= 0) {
            yle.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (y24Var2 == null && m4dVar == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = yle.r0();
            if (r0 instanceof bp7) {
                ((bp7) r0).x(i);
            }
            this.h = null;
            if (yle.I.o() == this.j) {
                Q02 = yle.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (yle.Q0(string) != null && !yle.Q0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (yle.Q0(string2) != null && yle.Q0(string2).o()) {
                    str = string2;
                }
                if (this.j) {
                    Q02 = yle.Q0(str);
                } else {
                    Q02 = yle.Q0(str2);
                }
            }
            yle.q(Q02, false, this.j);
            p(this.h);
            this.l = false;
            u();
            return;
        }
        this.l = false;
        if (a.b != null) {
            yle.H(a.b, false);
        }
        if (y24Var2 != null) {
            i2 = ((e) this.B).currentAccount;
            boolean z3 = this.j;
            i3 = 2;
            ArrayList arrayList = y24Var2.f;
            i4 = -16777216;
            xle j = y24Var2.j(z3 ? 1 : 0);
            if (j == null) {
                int i8 = ((x24) y24Var2.f.get(z3 ? 1 : 0)).d;
                i5 = 0;
                x24 x24Var = (x24) ((wr5) y24Var2.f.get(z3 ? 1 : 0));
                avc b = x24Var.b(i8);
                TLRPC.TL_theme tL_theme = ((x24) y24Var2.f.get(z3 ? 1 : 0)).b;
                xle xleVar2 = new xle(yle.Q0(yle.p0(b)));
                wle c2 = xleVar2.c(x24Var.a(), b, tL_theme, i2, true);
                xleVar2.u(c2.a);
                wleVar = c2;
                j = xleVar2;
            } else {
                i5 = 0;
                SparseArray sparseArray = j.e0;
                if (sparseArray != null) {
                    wleVar = (wle) sparseArray.get(((x24) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    wleVar = null;
                }
            }
            String[] strArr = new String[1];
            if (j.b != null) {
                sparseIntArray = yle.T0(new File(j.b), null, strArr);
            } else {
                String str3 = j.d;
                if (str3 != null) {
                    sparseIntArray = yle.T0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((x24) arrayList.get(z3 ? 1 : 0)).g = strArr[i5];
            if (wleVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                wleVar.d(sparseIntArray, clone);
                fne fneVar = y24Var2.c;
                if (fneVar != null && !TextUtils.isEmpty(fneVar.b) && (xleVar = wleVar.b) != null && xleVar.b == null && !xleVar.o()) {
                    wle.g(clone);
                    int i9 = yle.Fa;
                    int i10 = wleVar.c;
                    TL_stars.TL_starGiftUnique h = y24Var2.h();
                    if (h == null) {
                        jscVar = null;
                    } else {
                        jscVar = (jsc) h7b.i(h.attributes, jsc.class);
                    }
                    float[] fArr = new float[3];
                    if (jscVar != null) {
                        i10 = jscVar.center_color;
                    }
                    so2.j(i10 | (-16777216), fArr);
                    float f = fArr[1];
                    if (f > 0.06f) {
                        fArr[1] = Utilities.i(f * 1.6f, 0.7f, 0.4f);
                    }
                    fArr[2] = 0.945f;
                    clone.put(i9, so2.a(fArr));
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = yle.am;
            for (int i11 = i5; i11 < sparseIntArray2.size(); i11++) {
                int keyAt = sparseIntArray2.keyAt(i11);
                int valueAt = sparseIntArray2.valueAt(i11);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = yle.Zl;
            for (int i12 = i5; i12 < iArr.length; i12++) {
                if (sparseIntArray.indexOfKey(i12) < 0) {
                    sparseIntArray.put(i12, iArr[i12]);
                }
            }
            this.d = sparseIntArray;
        } else {
            this.d = new SparseIntArray();
            i5 = 0;
            i3 = 2;
            i4 = -16777216;
        }
        if (!TextUtils.isEmpty(tg2.h(this.g))) {
            Drawable drawable3 = this.h;
            i7 = ((e) this.B).currentAccount;
            this.h = tw8.e(drawable3, i7, this.g, this.j);
        } else if (m4dVar != null) {
            this.h = w92.d(this.h, m4dVar, this.j);
        } else {
            if (y24Var2.a) {
                xle d = y24.d(this.j);
                i6 = ((e) this.B).currentAccount;
                yle.G(d, y24Var2.g(i6, this.j ? 1 : 0), ((x24) y24Var2.f.get(this.j ? 1 : 0)).g, i, i5);
                drawable2 = new ColorDrawable(i4);
            } else {
                int h2 = h(yle.ye);
                int h3 = h(yle.ze);
                int h4 = h(yle.Ae);
                int h5 = h(yle.Be);
                bp7 bp7Var2 = new bp7();
                bp7Var2.v(y24Var2.k(this.j ? 1 : 0).settings.intensity, bp7Var2.t);
                TLRPC.Document e = y24Var2.e();
                if (bp7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    bp7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    bp7Var2.L.n0(bp7Var2.M);
                    if (bp7Var2.N) {
                        bp7Var2.L.H();
                    }
                }
                bp7Var2.L.b0(au5.b(e), "80_80", null, null, null, 0);
                bp7Var2.L.M(1);
                bp7Var2.L.L(1);
                bp7Var2.i();
                bp7Var2.q(true, h2, h3, h4, h5);
                bp7Var2.x(i);
                int f2 = bp7Var2.f();
                boolean z4 = this.j;
                z11 z11Var = new z11(this, bp7Var2, (byte) 19);
                x24 x24Var2 = (x24) y24Var2.f.get(z4 ? 1 : 0);
                if (x24Var2 != null && x24Var2.c != null) {
                    long i13 = y24Var2.i(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = x24Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<xrc> arrayList2 = starGift.attributes;
                    if (arrayList2 != null && document == null) {
                        int size = arrayList2.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            xrc xrcVar = arrayList2.get(i14);
                            int i15 = i14 + 1;
                            int i16 = size;
                            xrc xrcVar2 = xrcVar;
                            if (xrcVar2 instanceof psc) {
                                document = ((psc) xrcVar2).document;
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
                    au5 b2 = au5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.b0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new k12(z11Var, i13, (byte) 4);
                    zt5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                y24Var2 = y24Var;
                y24Var2.o(this.j ? 1 : 0, new uv1(this, y24Var2, z2, bp7Var2, f2));
                drawable2 = bp7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (bp7Var != null) {
                float[] fArr2 = new float[i3];
                
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr2);
                ofFloat.addUpdateListener(new sv1(bp7Var, (byte) 0));
                ofFloat.addListener(new vv1(bp7Var, (byte) 0));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable4 = this.h;
            if (drawable4 instanceof bp7) {
                bp7 bp7Var3 = (bp7) drawable4;
                bp7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new sv1(bp7Var3, (byte) 1));
                ofFloat2.addListener(new vv1(bp7Var3, (byte) 1));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (y24Var2 == null && this.B.q6 >= 0) {
            if (yle.I.o() == this.j) {
                Q0 = yle.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (yle.Q0(string3) != null && !yle.Q0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (yle.Q0(string4) != null && yle.Q0(string4).o()) {
                    str = string4;
                }
                if (this.j) {
                    Q0 = yle.Q0(str);
                } else {
                    Q0 = yle.Q0(str2);
                }
            }
            c = 0;
            yle.q(Q0, false, this.j);
        } else {
            c = 0;
        }
        int i17 = nm.q(this.h)[c];
        n();
        o();
        p(this.h);
        v(1.0f);
    }

    public final void u() {
        boolean z;
        if (this.B.La == null) {
            if (this.f == null && this.g == null) {
                boolean z2 = apa.B0;
                if (z2 && !z2) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z3 = this.l;
                if (!z) {
                    if (!z3) {
                        if (this.n) {
                            r();
                            return;
                        }
                        return;
                    }
                } else if (z3 && !this.a.isEmpty()) {
                    r();
                    if (this.e == null) {
                        p(yle.r0());
                        v(1.0f);
                        return;
                    }
                    return;
                }
                this.l = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        yle.H(a.b, false);
                    }
                    n();
                    o();
                }
                p(yle.r0());
                v(1.0f);
            } else if (this.a.isEmpty()) {
            } else {
                if (this.m == apa.B0) {
                    r();
                    return;
                }
                n();
                o();
                p(this.h);
                v(1.0f);
            }
        }
    }

    public final void v(float f) {
        Bitmap bitmap;
        if (!this.b.isEmpty()) {
            int i = this.w;
            int i2 = yle.za;
            int l = l(i2, yle.Tc);
            int i3 = yle.Uc;
            int l2 = l(i2, i3);
            int l3 = l(yle.Ba, i3);
            int l4 = l(yle.Aa, yle.Vc);
            int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i4 != 0) {
                i = so2.f(f, this.u, i);
                l = so2.f(f, this.q, l);
                l2 = so2.f(f, this.r, l2);
                l3 = so2.f(f, this.s, l3);
                l4 = so2.f(f, this.t, l4);
            }
            boolean z = this.x;
            via viaVar = this.c;
            if (!z) {
                viaVar.i(1).c.a(i);
                viaVar.i(2).c.a(i);
            }
            Paint c = c("paintChatActionText");
            if (c != null) {
                ((TextPaint) c).linkColor = l2;
                c("paintChatActionText").setColor(l);
                c("paintChatBotButton").setColor(l3);
            }
            yle.B1(l, getDrawable("drawableMsgStickerCheck"));
            yle.B1(l, getDrawable("drawableMsgStickerClock"));
            yle.B1(l, getDrawable("drawableMsgStickerHalfCheck"));
            yle.B1(l, getDrawable("drawableMsgStickerPinned"));
            yle.B1(l, getDrawable("drawableMsgStickerReplies"));
            yle.B1(l, getDrawable("drawableMsgStickerViews"));
            yle.B1(l4, getDrawable("drawableBotInline"));
            yle.B1(l4, getDrawable("drawableBotLink"));
            yle.B1(l4, getDrawable("drawableBotLock"));
            yle.B1(l4, getDrawable("drawable_botInvite"));
            yle.B1(l4, getDrawable("drawableCommentSticker"));
            yle.B1(l4, getDrawable("drawableGoIcon"));
            yle.B1(l4, getDrawable("drawableReplyIcon"));
            yle.B1(l4, getDrawable("drawableShareIcon"));
            Bitmap bitmap2 = null;
            if (i4 != 0) {
                bitmap = this.v;
            } else {
                bitmap = null;
            }
            viaVar.getClass();
            if (i4 < 0) {
                bitmap2 = bitmap;
            }
            if (viaVar.h == bitmap2 && (bitmap2 == null || viaVar.i == f)) {
                return;
            }
            viaVar.h = bitmap2;
            viaVar.i = f;
            viaVar.j++;
        }
    }
}
