package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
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
import org.telegram.messenger.Utilities;
public class wp implements mj0, ov4, pja {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public wp(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = bl0.y;
                this.c = new as5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.wp g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp.g(android.content.res.Resources, int, android.content.res.Resources$Theme):wp");
    }

    public final void A(int i, long j, j63 j63Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new sk(this, iArr, (byte) 25));
        ((ValueAnimator) this.c).addListener(new nc9(this, i, iArr));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(j63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        gx6 gx6Var = new gx6(1, i, null, 3, null, hic.i0(j), hic.i0(j2));
        s37 s37Var = (s37) this.c;
        s37Var.getClass();
        h(new bw2(this, s37Var, gx6Var, (byte) 18));
    }

    public final void C(String str, bb4 bb4Var) {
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
                b37.c("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = bb4Var;
        this.b = i3 + 1;
    }

    @Override
    public final boolean D() {
        xq7 xq7Var = (xq7) this.d;
        xq7Var.e1(xq7Var.t0(this.b, (t87) this.c, "forward", "copy_link"));
        return false;
    }

    public final void a(int i, int i2) {
        boolean z;
        int i3 = (i2 << 16) + i;
        if (this.b != i3) {
            z = true;
        } else {
            z = false;
        }
        this.b = i3;
        for (int i4 = 0; i4 < bl0.y; i4++) {
            if (z || ((Bitmap[]) this.d)[i4] == null) {
                Bitmap bitmap = ((Bitmap[]) this.d)[i4];
                if (bitmap != null) {
                    Utilities.e.c(new e00(bitmap, (byte) 10));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            as5[] as5VarArr = (as5[]) this.c;
            if (as5VarArr[i4] == null) {
                as5VarArr[i4] = new as5((i2 * i) << 1);
            }
        }
    }

    @Override
    public final lj0 b(bd3 bd3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = bd3Var.d;
                long j4 = j(bd3Var);
                long e = bd3Var.e();
                bd3Var.a(Math.max(6, ((zm4) this.c).c), false);
                long j5 = j(bd3Var);
                long e2 = bd3Var.e();
                if (j4 <= j && j5 > j) {
                    return new lj0(-9223372036854775807L, 0, e);
                }
                if (j5 <= j) {
                    return new lj0(j5, -2, e2);
                }
                return new lj0(j4, -1, j3);
            default:
                long j6 = bd3Var.d;
                int min = (int) Math.min(112800L, bd3Var.c - j6);
                d38 d38Var = (d38) this.d;
                d38Var.K(min);
                bd3Var.d(d38Var.a, 0, min, false);
                int i = d38Var.c;
                long j7 = -1;
                long j8 = -1;
                long j9 = -9223372036854775807L;
                while (true) {
                    if (d38Var.a() >= 188) {
                        byte[] bArr = d38Var.a;
                        int i2 = d38Var.b;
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
                            long a = g8f.a(d38Var, i2, this.b);
                            if (a != j2) {
                                long b = ((syb) this.c).b(a);
                                if (b > j) {
                                    if (j9 == j2) {
                                        return new lj0(b, -1, j6);
                                    }
                                    return new lj0(-9223372036854775807L, 0, j6 + j8);
                                }
                                j9 = b;
                                if (100000 + j9 > j) {
                                    return new lj0(-9223372036854775807L, 0, j6 + i2);
                                }
                                j8 = i2;
                            }
                            d38Var.N(i3);
                            j7 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j9 != j2) {
                    return new lj0(j9, -2, j6 + j7);
                }
                return lj0.d;
        }
    }

    public final void c() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            dt3.a(drawable);
            f54 f54Var = (f54) this.d;
            if (f54Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = rp.b;
                gj9.n(drawable, f54Var, drawableState);
            }
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 4:
                return;
            default:
                byte[] bArr = hic.b;
                ((d38) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final ye9 e(boolean z) {
        ms5 ms5Var;
        ms5 ms5Var2;
        if (z && (ms5Var2 = (ms5) this.d) != null) {
            throw ms5Var2.a();
        }
        ye9 g = ye9.g(this.b, (Object[]) this.c, this);
        if (z && (ms5Var = (ms5) this.d) != null) {
            throw ms5Var.a();
        }
        return g;
    }

    public ns5 f() {
        return e(false);
    }

    public final void h(kv2 kv2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            v37 v37Var = (v37) it.next();
            hic.X(v37Var.a, new mr6(kv2Var, v37Var.b, (byte) 14));
        }
    }

    public final void i(int i, dr4 dr4Var, int i2, Object obj, long j) {
        h(new qq6(this, new gx6(1, i, dr4Var, i2, obj, hic.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long j(bd3 bd3Var) {
        long j;
        boolean a;
        int i;
        long j2 = bd3Var.c;
        t21 t21Var = (t21) this.d;
        zm4 zm4Var = (zm4) this.c;
        while (true) {
            if (bd3Var.e() < j2 - 6) {
                int i2 = this.b;
                long e = bd3Var.e();
                d38 d38Var = new d38(17);
                bd3Var.d(d38Var.a, 0, 2, false);
                if (d38Var.g(0, ByteOrder.BIG_ENDIAN) != i2) {
                    bd3Var.f = 0;
                    bd3Var.a((int) (e - bd3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = d38Var.a;
                    int i3 = 0;
                    j = 6;
                    while (i3 < 15 && (i = bd3Var.i(2 + i3, 15 - i3, bArr)) != -1) {
                        i3 += i;
                    }
                    d38Var.M(i3 + 2);
                    bd3Var.f = 0;
                    bd3Var.a((int) (e - bd3Var.d), false);
                    a = kse.a(d38Var, zm4Var, i2, t21Var);
                }
                if (a) {
                    break;
                }
                bd3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (bd3Var.e() >= j2 - j) {
            bd3Var.a((int) (j2 - bd3Var.e()), false);
            return zm4Var.j;
        }
        return t21Var.a;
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
            if (obj instanceof bea) {
                bea beaVar = (bea) obj;
                boolean a = pv5.a(beaVar.e(), qjb.c);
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
                        sb.append(beaVar.g(i3));
                    }
                }
            } else if (obj != xk7.c) {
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

    public final void o(je6 je6Var, int i, int i2, dr4 dr4Var, int i3, Object obj, long j, long j2) {
        h(new u37(this, je6Var, new gx6(i, i2, dr4Var, i3, obj, hic.i0(j), hic.i0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        n27 n27Var = (n27) this.d;
        v17 v17Var = n27Var.j;
        u07 u07Var = (u07) this.c;
        int i = this.b;
        v17Var.getClass();
        v17 v17Var2 = n27Var.j;
        if (i == -1) {
            v17Var2.t();
            v17Var2.t.w0(list);
        } else {
            v17Var2.t();
            v17Var2.t.Z(i, list);
        }
        el8 el8Var = new el8();
        el8Var.a.b(20);
        el8Var.b();
        v17Var2.n(u07Var);
    }

    public final void p(je6 je6Var, int i) {
        q(je6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(je6 je6Var, int i, int i2, dr4 dr4Var, int i3, Object obj, long j, long j2) {
        h(new u37(this, je6Var, new gx6(i, i2, dr4Var, i3, obj, hic.i0(j), hic.i0(j2)), (byte) 0));
    }

    public final void r(je6 je6Var, int i, int i2, dr4 dr4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new zf(this, je6Var, new gx6(i, i2, dr4Var, i3, obj, hic.i0(j), hic.i0(j2)), iOException, z));
    }

    public final void s(je6 je6Var, int i, IOException iOException, boolean z) {
        r(je6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = g79.f;
        ys9 v = ys9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        knc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = wxd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                dt3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.n(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(dt3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            v.y();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return m();
            default:
                return super.toString();
        }
    }

    public final void v(je6 je6Var, int i, int i2, dr4 dr4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new mn(this, je6Var, new gx6(i, i2, dr4Var, i3, obj, hic.i0(j), hic.i0(j2)), i4, (byte) 5));
    }

    public wp x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, cs5.b(objArr.length, i));
        }
        f3e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public wp y(Set set) {
        if (op8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, cs5.b(objArr.length, size));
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
        A(i, 200L, j63.f);
    }

    private final void w() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void k(Throwable th) {
    }

    public wp(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 18;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public wp(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public wp(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public wp(mc9 mc9Var) {
        this.a = (byte) 12;
        this.d = mc9Var;
    }

    public wp(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public wp(dx9 dx9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = dx9Var;
        this.b = -1;
    }

    public wp(zm4 zm4Var, int i) {
        this.a = (byte) 4;
        this.c = zm4Var;
        this.b = i;
        this.d = new Object();
    }

    public wp(int i, syb sybVar) {
        this.a = (byte) 16;
        this.b = i;
        this.c = sybVar;
        this.d = new d38();
    }

    public wp(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public wp(byte b, boolean z) {
        this.a = b;
    }

    public wp(dr4 dr4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = dr4Var;
        this.b = i;
        this.d = str;
    }

    public wp(n27 n27Var, u07 u07Var, int i) {
        this.a = (byte) 8;
        this.d = n27Var;
        this.c = u07Var;
        this.b = i;
    }
}
