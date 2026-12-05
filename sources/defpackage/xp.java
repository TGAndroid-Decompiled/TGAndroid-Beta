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
public class xp implements nj0, xv4, vka {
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
                this.c = new is5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.xp g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp.g(android.content.res.Resources, int, android.content.res.Resources$Theme):xp");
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
        ofInt.addUpdateListener(new tk(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new qc4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(j63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        rx6 rx6Var = new rx6(1, i, null, 3, null, wjc.i0(j), wjc.i0(j2));
        d47 d47Var = (d47) this.c;
        d47Var.getClass();
        h(new bw2(this, d47Var, rx6Var, (byte) 18));
    }

    public final void C(String str, ab4 ab4Var) {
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
                m37.b("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = ab4Var;
        this.b = i3 + 1;
    }

    @Override
    public final boolean E() {
        lr7 lr7Var = (lr7) this.d;
        lr7Var.B1(lr7Var.D0(this.b, (e97) this.c, "forward", "copy_link"));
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
            is5[] is5VarArr = (is5[]) this.c;
            if (is5VarArr[i4] == null) {
                is5VarArr[i4] = new is5((i2 * i) << 1);
            }
        }
    }

    @Override
    public final mj0 b(bd3 bd3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = bd3Var.d;
                long k = k(bd3Var);
                long e = bd3Var.e();
                bd3Var.a(Math.max(6, ((in4) this.c).c), false);
                long k2 = k(bd3Var);
                long e2 = bd3Var.e();
                if (k <= j && k2 > j) {
                    return new mj0(-9223372036854775807L, 0, e);
                }
                if (k2 <= j) {
                    return new mj0(k2, -2, e2);
                }
                return new mj0(k, -1, j3);
            default:
                long j4 = bd3Var.d;
                int min = (int) Math.min(112800L, bd3Var.c - j4);
                l48 l48Var = (l48) this.d;
                l48Var.K(min);
                bd3Var.d(l48Var.a, 0, min, false);
                int i = l48Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (l48Var.a() >= 188) {
                        byte[] bArr = l48Var.a;
                        int i2 = l48Var.b;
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
                            long a = aaf.a(l48Var, i2, this.b);
                            if (a != j2) {
                                long b = ((h0c) this.c).b(a);
                                if (b > j) {
                                    if (j7 == j2) {
                                        return new mj0(b, -1, j4);
                                    }
                                    return new mj0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new mj0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            l48Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j7 != j2) {
                    return new mj0(j7, -2, j4 + j5);
                }
                return mj0.d;
        }
    }

    public final void c() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            ft3.a(drawable);
            g54 g54Var = (g54) this.d;
            if (g54Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = sp.b;
                mk9.n(drawable, g54Var, drawableState);
            }
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 4:
                return;
            default:
                byte[] bArr = wjc.b;
                ((l48) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final dg9 e(boolean z) {
        us5 us5Var;
        us5 us5Var2;
        if (z && (us5Var2 = (us5) this.d) != null) {
            throw us5Var2.a();
        }
        dg9 g = dg9.g(this.b, (Object[]) this.c, this);
        if (z && (us5Var = (us5) this.d) != null) {
            throw us5Var.a();
        }
        return g;
    }

    public vs5 f() {
        return e(false);
    }

    public final void h(kv2 kv2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            g47 g47Var = (g47) it.next();
            wjc.X(g47Var.a, new kq6(kv2Var, g47Var.b, (byte) 16));
        }
    }

    public final void i(int i, mr4 mr4Var, int i2, Object obj, long j) {
        h(new cr6(this, new rx6(1, i, mr4Var, i2, obj, wjc.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long k(bd3 bd3Var) {
        long j;
        boolean a;
        int h;
        long j2 = bd3Var.c;
        u21 u21Var = (u21) this.d;
        in4 in4Var = (in4) this.c;
        while (true) {
            if (bd3Var.e() < j2 - 6) {
                int i = this.b;
                long e = bd3Var.e();
                l48 l48Var = new l48(17);
                bd3Var.d(l48Var.a, 0, 2, false);
                if (l48Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    bd3Var.f = 0;
                    bd3Var.a((int) (e - bd3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = l48Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (h = bd3Var.h(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += h;
                    }
                    l48Var.M(i2 + 2);
                    bd3Var.f = 0;
                    bd3Var.a((int) (e - bd3Var.d), false);
                    a = zte.a(l48Var, in4Var, i, u21Var);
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
            return in4Var.j;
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
            if (obj instanceof ifa) {
                ifa ifaVar = (ifa) obj;
                boolean a = yv5.a(ifaVar.e(), dlb.c);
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
                        sb.append(ifaVar.g(i3));
                    }
                }
            } else if (obj != il7.c) {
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
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        y27 y27Var = (y27) this.d;
        g27 g27Var = y27Var.j;
        f17 f17Var = (f17) this.c;
        int i = this.b;
        g27Var.getClass();
        g27 g27Var2 = y27Var.j;
        if (i == -1) {
            g27Var2.t();
            g27Var2.t.w0(list);
        } else {
            g27Var2.t();
            g27Var2.t.Z(i, list);
        }
        lm8 lm8Var = new lm8();
        lm8Var.a.b(20);
        lm8Var.b();
        g27Var2.n(f17Var);
    }

    public final void p(ue6 ue6Var, int i, int i2, mr4 mr4Var, int i3, Object obj, long j, long j2) {
        h(new f47(this, ue6Var, new rx6(i, i2, mr4Var, i3, obj, wjc.i0(j), wjc.i0(j2)), (byte) 1));
    }

    public final void q(ue6 ue6Var, int i) {
        r(ue6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void r(ue6 ue6Var, int i, int i2, mr4 mr4Var, int i3, Object obj, long j, long j2) {
        h(new f47(this, ue6Var, new rx6(i, i2, mr4Var, i3, obj, wjc.i0(j), wjc.i0(j2)), (byte) 0));
    }

    public final void s(ue6 ue6Var, int i, int i2, mr4 mr4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new ag(this, ue6Var, new rx6(i, i2, mr4Var, i3, obj, wjc.i0(j), wjc.i0(j2)), iOException, z));
    }

    public final void t(ue6 ue6Var, int i, IOException iOException, boolean z) {
        s(ue6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return m();
            default:
                return super.toString();
        }
    }

    public final void u(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = p89.f;
        du9 u = du9.u(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) u.c;
        zoc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) u.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = lzd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                ft3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(u.j(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(ft3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            u.x();
        }
    }

    public final void v(ue6 ue6Var, int i, int i2, mr4 mr4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new nn(this, ue6Var, new rx6(i, i2, mr4Var, i3, obj, wjc.i0(j), wjc.i0(j2)), i4, (byte) 5));
    }

    public xp x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, ks5.b(objArr.length, i));
        }
        u4e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public xp y(Set set) {
        if (xq8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, ks5.b(objArr.length, size));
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
    public final void o() {
    }

    @Override
    public final void j(Throwable th) {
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

    public xp(td9 td9Var) {
        this.a = (byte) 12;
        this.d = td9Var;
    }

    public xp(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public xp(zv9 zv9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = zv9Var;
        this.b = -1;
    }

    public xp(in4 in4Var, int i) {
        this.a = (byte) 4;
        this.c = in4Var;
        this.b = i;
        this.d = new Object();
    }

    public xp(int i, h0c h0cVar) {
        this.a = (byte) 16;
        this.b = i;
        this.c = h0cVar;
        this.d = new l48();
    }

    public xp(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public xp(byte b, boolean z) {
        this.a = b;
    }

    public xp(mr4 mr4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = mr4Var;
        this.b = i;
        this.d = str;
    }

    public xp(y27 y27Var, f17 f17Var, int i) {
        this.a = (byte) 8;
        this.d = y27Var;
        this.c = f17Var;
        this.b = i;
    }
}
