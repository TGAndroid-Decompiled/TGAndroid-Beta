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
public class xp implements nj0, pv4, pja {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public xp(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = cl0.y;
                this.c = new bs5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.xp g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp.g(android.content.res.Resources, int, android.content.res.Resources$Theme):xp");
    }

    public final void A(int i, long j, k63 k63Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new tk(this, iArr, (byte) 25));
        ((ValueAnimator) this.c).addListener(new nc9(this, i, iArr));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(k63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        hx6 hx6Var = new hx6(1, i, null, 3, null, hic.i0(j), hic.i0(j2));
        t37 t37Var = (t37) this.c;
        t37Var.getClass();
        h(new cw2(this, t37Var, hx6Var, (byte) 18));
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
                c37.c("cannot store more than MAX_VALUE elements");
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
        xq7Var.e1(xq7Var.t0(this.b, (u87) this.c, "forward", "copy_link"));
        return false;
    }

    public final void a(int i, int i2) {
        boolean z;
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        if (this.b != i3) {
            z = true;
        } else {
            z = false;
        }
        this.b = i3;
        for (int i4 = 0; i4 < cl0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new f00(bitmap2, (byte) 10));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            bs5[] bs5VarArr = (bs5[]) this.c;
            if (bs5VarArr[i4] == null) {
                bs5VarArr[i4] = new bs5((i2 * i) << 1);
            }
        }
    }

    @Override
    public final mj0 b(cd3 cd3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = cd3Var.d;
                long j4 = j(cd3Var);
                long e = cd3Var.e();
                cd3Var.a(Math.max(6, ((zm4) this.c).c), false);
                long j5 = j(cd3Var);
                long e2 = cd3Var.e();
                if (j4 <= j && j5 > j) {
                    return new mj0(-9223372036854775807L, 0, e);
                }
                if (j5 <= j) {
                    return new mj0(j5, -2, e2);
                }
                return new mj0(j4, -1, j3);
            default:
                long j6 = cd3Var.d;
                int min = (int) Math.min(112800L, cd3Var.c - j6);
                d38 d38Var = (d38) this.d;
                d38Var.K(min);
                cd3Var.d(d38Var.a, 0, min, false);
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
                            long a = f8f.a(d38Var, i2, this.b);
                            if (a != j2) {
                                long b = ((ryb) this.c).b(a);
                                if (b > j) {
                                    if (j9 == j2) {
                                        return new mj0(b, -1, j6);
                                    }
                                    return new mj0(-9223372036854775807L, 0, j6 + j8);
                                }
                                j9 = b;
                                if (100000 + j9 > j) {
                                    return new mj0(-9223372036854775807L, 0, j6 + i2);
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
                    return new mj0(j9, -2, j6 + j7);
                }
                return mj0.d;
        }
    }

    public final void c() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            et3.a(drawable);
            g54 g54Var = (g54) this.d;
            if (g54Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = sp.b;
                gj9.n(drawable, g54Var, drawableState);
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
        ns5 ns5Var;
        ns5 ns5Var2;
        if (z && (ns5Var2 = (ns5) this.d) != null) {
            throw ns5Var2.a();
        }
        ye9 g = ye9.g(this.b, (Object[]) this.c, this);
        if (z && (ns5Var = (ns5) this.d) != null) {
            throw ns5Var.a();
        }
        return g;
    }

    public os5 f() {
        return e(false);
    }

    public final void h(lv2 lv2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            w37 w37Var = (w37) it.next();
            hic.X(w37Var.a, new nr6(lv2Var, w37Var.b, (byte) 14));
        }
    }

    public final void i(int i, er4 er4Var, int i2, Object obj, long j) {
        h(new rq6(this, new hx6(1, i, er4Var, i2, obj, hic.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long j(cd3 cd3Var) {
        long j;
        boolean a;
        int i;
        long j2 = cd3Var.c;
        u21 u21Var = (u21) this.d;
        zm4 zm4Var = (zm4) this.c;
        while (true) {
            if (cd3Var.e() < j2 - 6) {
                int i2 = this.b;
                long e = cd3Var.e();
                d38 d38Var = new d38(17);
                cd3Var.d(d38Var.a, 0, 2, false);
                if (d38Var.g(0, ByteOrder.BIG_ENDIAN) != i2) {
                    cd3Var.f = 0;
                    cd3Var.a((int) (e - cd3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = d38Var.a;
                    int i3 = 0;
                    j = 6;
                    while (i3 < 15 && (i = cd3Var.i(2 + i3, 15 - i3, bArr)) != -1) {
                        i3 += i;
                    }
                    d38Var.M(i3 + 2);
                    cd3Var.f = 0;
                    cd3Var.a((int) (e - cd3Var.d), false);
                    a = jse.a(d38Var, zm4Var, i2, u21Var);
                }
                if (a) {
                    break;
                }
                cd3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (cd3Var.e() >= j2 - j) {
            cd3Var.a((int) (j2 - cd3Var.e()), false);
            return zm4Var.j;
        }
        return u21Var.a;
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
                boolean a = qv5.a(beaVar.e(), qjb.c);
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

    public final void o(ke6 ke6Var, int i, int i2, er4 er4Var, int i3, Object obj, long j, long j2) {
        h(new v37(this, ke6Var, new hx6(i, i2, er4Var, i3, obj, hic.i0(j), hic.i0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        o27 o27Var = (o27) this.d;
        w17 w17Var = o27Var.j;
        u07 u07Var = (u07) this.c;
        int i = this.b;
        w17Var.getClass();
        w17 w17Var2 = o27Var.j;
        if (i == -1) {
            w17Var2.t();
            w17Var2.t.w0(list);
        } else {
            w17Var2.t();
            w17Var2.t.Z(i, list);
        }
        el8 el8Var = new el8();
        el8Var.a.b(20);
        el8Var.b();
        w17Var2.n(u07Var);
    }

    public final void p(ke6 ke6Var, int i) {
        q(ke6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(ke6 ke6Var, int i, int i2, er4 er4Var, int i3, Object obj, long j, long j2) {
        h(new v37(this, ke6Var, new hx6(i, i2, er4Var, i3, obj, hic.i0(j), hic.i0(j2)), (byte) 0));
    }

    public final void r(ke6 ke6Var, int i, int i2, er4 er4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new ag(this, ke6Var, new hx6(i, i2, er4Var, i3, obj, hic.i0(j), hic.i0(j2)), iOException, z));
    }

    public final void s(ke6 ke6Var, int i, IOException iOException, boolean z) {
        r(ke6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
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
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = vxd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                et3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.n(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(et3.b(typedArray.getInt(3, -1), null));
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

    public final void v(ke6 ke6Var, int i, int i2, er4 er4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new nn(this, ke6Var, new hx6(i, i2, er4Var, i3, obj, hic.i0(j), hic.i0(j2)), i4, (byte) 5));
    }

    public xp x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, ds5.b(objArr.length, i));
        }
        e3e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public xp y(Set set) {
        if (op8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, ds5.b(objArr.length, size));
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
        A(i, 200L, k63.f);
    }

    private final void w() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void k(Throwable th) {
    }

    public xp(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 18;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public xp(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public xp(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public xp(mc9 mc9Var) {
        this.a = (byte) 12;
        this.d = mc9Var;
    }

    public xp(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public xp(dx9 dx9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = dx9Var;
        this.b = -1;
    }

    public xp(zm4 zm4Var, int i) {
        this.a = (byte) 4;
        this.c = zm4Var;
        this.b = i;
        this.d = new Object();
    }

    public xp(int i, ryb rybVar) {
        this.a = (byte) 16;
        this.b = i;
        this.c = rybVar;
        this.d = new d38();
    }

    public xp(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public xp(byte b, boolean z) {
        this.a = b;
    }

    public xp(er4 er4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = er4Var;
        this.b = i;
        this.d = str;
    }

    public xp(o27 o27Var, u07 u07Var, int i) {
        this.a = (byte) 8;
        this.d = o27Var;
        this.c = u07Var;
        this.b = i;
    }
}
