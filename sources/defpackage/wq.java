package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.widget.ImageView;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public class wq implements mk0, yx4, hma {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public wq(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = fm0.y;
                this.c = new vu5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.wq f(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq.f(android.content.res.Resources, int, android.content.res.Resources$Theme):wq");
    }

    public static void j(Canvas canvas, cn cnVar, zz3 zz3Var, float f) {
        if (cnVar != null) {
            cnVar.setAlpha((int) (f * 255.0f));
            cnVar.draw(canvas);
        } else if (zz3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = zz3Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), zz3Var.f.w());
            zz3Var.f.setAlpha(f);
            zz3Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final void A(int i, long j, h63 h63Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new rl(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new fe4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(h63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        rz6 rz6Var = new rz6(1, i, null, 3, null, t7f.n0(j), t7f.n0(j2));
        a67 a67Var = (a67) this.c;
        a67Var.getClass();
        g(new ew2(this, a67Var, rz6Var, (byte) 18));
    }

    public final void C(String str, sc4 sc4Var) {
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i = (this.b + 1) << 1;
        if (i > length) {
            if (i >= 0) {
                int i2 = length + (length >> 1) + 1;
                if (i2 < i) {
                    i2 = Integer.highestOneBit(i - 1) << 1;
                }
                if (i2 < 0) {
                    i2 = Integer.MAX_VALUE;
                }
                objArr = Arrays.copyOf(objArr, i2);
                this.c = objArr;
            } else {
                yl7.j("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = sc4Var;
        this.b = i3 + 1;
    }

    @Override
    public final lk0 a(sd3 sd3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = sd3Var.d;
                long k = k(sd3Var);
                long l = sd3Var.l();
                sd3Var.a(Math.max(6, ((yo4) this.c).c), false);
                long k2 = k(sd3Var);
                long l2 = sd3Var.l();
                if (k <= j && k2 > j) {
                    return new lk0(-9223372036854775807L, 0, l);
                }
                if (k2 <= j) {
                    return new lk0(k2, -2, l2);
                }
                return new lk0(k, -1, j3);
            default:
                long j4 = sd3Var.d;
                int min = (int) Math.min(112800L, sd3Var.c - j4);
                z68 z68Var = (z68) this.d;
                z68Var.K(min);
                sd3Var.i(z68Var.a, 0, min, false);
                int i = z68Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (z68Var.a() >= 188) {
                        byte[] bArr = z68Var.a;
                        int i2 = z68Var.b;
                        while (true) {
                            if (i2 < i) {
                                j2 = -9223372036854775807L;
                                if (bArr[i2] != 71) {
                                    i2++;
                                }
                            } else {
                                j2 = -9223372036854775807L;
                            }
                        }
                        int i3 = i2 + 188;
                        if (i3 <= i) {
                            long a = w0i.a(z68Var, i2, this.b);
                            if (a != j2) {
                                long b = ((aoe) this.c).b(a);
                                if (b > j) {
                                    if (j7 == j2) {
                                        return new lk0(b, -1, j4);
                                    }
                                    return new lk0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new lk0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            z68Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j7 != j2) {
                    return new lk0(j7, -2, j4 + j5);
                }
                return lk0.d;
        }
    }

    public final void b(int i, int i2) {
        boolean z;
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        if (this.b != i3) {
            z = true;
        } else {
            z = false;
        }
        this.b = i3;
        for (int i4 = 0; i4 < fm0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new bm0(bitmap2, (byte) 0));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            vu5[] vu5VarArr = (vu5[]) this.c;
            if (vu5VarArr[i4] == null) {
                vu5VarArr[i4] = new vu5((i2 * i) << 1);
            }
        }
    }

    public final void c() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            su3.a(drawable);
            h64 h64Var = (h64) this.d;
            if (h64Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = rq.b;
                wl9.n(drawable, h64Var, drawableState);
            }
        }
    }

    public final th9 d(boolean z) {
        gv5 gv5Var;
        gv5 gv5Var2;
        if (z && (gv5Var2 = (gv5) this.d) != null) {
            throw gv5Var2.a();
        }
        th9 j = th9.j(this.b, (Object[]) this.c, this);
        if (z && (gv5Var = (gv5) this.d) != null) {
            throw gv5Var.a();
        }
        return j;
    }

    public hv5 e() {
        return d(false);
    }

    public final void g(nv2 nv2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            d67 d67Var = (d67) it.next();
            t7f.c0(d67Var.a, new vm6(nv2Var, d67Var.b, (byte) 28));
        }
    }

    public final void i(int i, dt4 dt4Var, int i2, Object obj, long j) {
        g(new ln6(this, new rz6(1, i, dt4Var, i2, obj, t7f.n0(j), -9223372036854775807L), (byte) 11));
    }

    public final long k(sd3 sd3Var) {
        long j;
        boolean a;
        int c;
        long j2 = sd3Var.c;
        o31 o31Var = (o31) this.d;
        yo4 yo4Var = (yo4) this.c;
        while (true) {
            if (sd3Var.l() < j2 - 6) {
                int i = this.b;
                long l = sd3Var.l();
                z68 z68Var = new z68(17);
                sd3Var.i(z68Var.a, 0, 2, false);
                if (z68Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    sd3Var.f = 0;
                    sd3Var.a((int) (l - sd3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = z68Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (c = sd3Var.c(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += c;
                    }
                    z68Var.M(i2 + 2);
                    sd3Var.f = 0;
                    sd3Var.a((int) (l - sd3Var.d), false);
                    a = blh.a(z68Var, yo4Var, i, o31Var);
                }
                if (a) {
                    break;
                }
                sd3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (sd3Var.l() >= j2 - j) {
            sd3Var.a((int) (j2 - sd3Var.l()), false);
            return yo4Var.j;
        }
        return o31Var.a;
    }

    public final Object l(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        if (this.b == -1) {
            this.b = 0;
        }
        while (true) {
            int i2 = this.b;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.b--;
        }
        while (this.b < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.b + 1)) {
            this.b++;
        }
        return sparseArray.valueAt(this.b);
    }

    public final String m() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof uga) {
                uga ugaVar = (uga) obj;
                boolean a = uy5.a(ugaVar.e(), ylb.c);
                int[] iArr = (int[]) this.d;
                if (a) {
                    if (iArr[i2] != -1) {
                        sb.append("[");
                        sb.append(((int[]) this.d)[i2]);
                        sb.append("]");
                    }
                } else {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(ugaVar.g(i3));
                    }
                }
            } else if (obj != g8h.b) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public final boolean n() {
        ColorStateList colorStateList;
        if (((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean n0() {
        st7 st7Var = (st7) this.d;
        st7Var.O1(st7Var.M0(this.b, (xa7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void o(eh6 eh6Var, int i, int i2, dt4 dt4Var, int i3, Object obj, long j, long j2) {
        g(new c67(this, eh6Var, new rz6(i, i2, dt4Var, i3, obj, t7f.n0(j), t7f.n0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        v47 v47Var = (v47) this.d;
        d47 d47Var = v47Var.j;
        c37 c37Var = (c37) this.c;
        int i = this.b;
        d47Var.getClass();
        d47 d47Var2 = v47Var.j;
        if (i == -1) {
            d47Var2.t();
            d47Var2.t.w0(list);
        } else {
            d47Var2.t();
            d47Var2.t.Z(i, list);
        }
        ko8 ko8Var = new ko8();
        ko8Var.a.c(20);
        ko8Var.b();
        d47Var2.n(c37Var);
    }

    @Override
    public final void p() {
        switch (this.a) {
            case 5:
                return;
            default:
                byte[] bArr = t7f.b;
                ((z68) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final void q(eh6 eh6Var, int i) {
        r(eh6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void r(eh6 eh6Var, int i, int i2, dt4 dt4Var, int i3, Object obj, long j, long j2) {
        g(new c67(this, eh6Var, new rz6(i, i2, dt4Var, i3, obj, t7f.n0(j), t7f.n0(j2)), (byte) 0));
    }

    public final void s(eh6 eh6Var, int i, int i2, dt4 dt4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        g(new kh(this, eh6Var, new rz6(i, i2, dt4Var, i3, obj, t7f.n0(j), t7f.n0(j2)), iOException, z));
    }

    public final void t(eh6 eh6Var, int i, IOException iOException, boolean z) {
        s(eh6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return m();
            default:
                return super.toString();
        }
    }

    public final void u(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = ka9.f;
        wa7 L = wa7.L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) L.c;
        fef.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) L.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = ypg.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                su3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(L.x(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(su3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            L.Q();
        }
    }

    public final void v(eh6 eh6Var, int i, int i2, dt4 dt4Var, int i3, Object obj, long j, long j2, int i4) {
        g(new no(this, eh6Var, new rz6(i, i2, dt4Var, i3, obj, t7f.n0(j), t7f.n0(j2)), i4, (byte) 5));
    }

    public wq x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, xu5.b(objArr.length, i));
        }
        ebh.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public wq y(Set set) {
        if (vs8.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, xu5.b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            x(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final void z(int i) {
        A(i, 200L, h63.f);
    }

    private final void w() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void h(Throwable th) {
    }

    public wq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 20;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public wq(kf9 kf9Var, byte b) {
        this.a = b;
        this.d = kf9Var;
    }

    public wq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public wq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public wq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public wq(dm9 dm9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = dm9Var;
        this.b = -1;
    }

    public wq(yo4 yo4Var, int i) {
        this.a = (byte) 5;
        this.c = yo4Var;
        this.b = i;
        this.d = new Object();
    }

    public wq(int i, aoe aoeVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = aoeVar;
        this.d = new z68();
    }

    public wq(int i, sfb sfbVar, bl2 bl2Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = sfbVar;
        this.d = bl2Var;
    }

    public wq(int i) {
        this.a = (byte) 6;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public wq(byte b, boolean z) {
        this.a = b;
    }

    public wq(dt4 dt4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = dt4Var;
        this.b = i;
        this.d = str;
    }

    public wq(v47 v47Var, c37 c37Var, int i) {
        this.a = (byte) 9;
        this.d = v47Var;
        this.c = c37Var;
        this.b = i;
    }
}
