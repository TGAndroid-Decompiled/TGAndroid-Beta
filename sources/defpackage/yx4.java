package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.WeakHashMap;
public final class yx4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public yx4() {
        this.b = new of8();
        this.c = new of8();
        this.d = new of8();
        this.e = new of8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.r48 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx4.a(long, r48):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((k54) this.d) != null) {
                k54 k54Var = (k54) this.f;
                k54 k54Var2 = k54Var;
                if (k54Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    k54Var2 = obj;
                }
                k54Var2.c = null;
                k54Var2.b = false;
                k54Var2.d = null;
                k54Var2.a = false;
                WeakHashMap weakHashMap = gpc.a;
                ColorStateList c = yoc.c(view);
                if (c != null) {
                    k54Var2.b = true;
                    k54Var2.c = c;
                }
                PorterDuff.Mode d = yoc.d(view);
                if (d != null) {
                    k54Var2.a = true;
                    k54Var2.d = d;
                }
                if (k54Var2.b || k54Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = xp.b;
                    xk9.n(background, k54Var2, drawableState);
                    return;
                }
            }
            k54 k54Var3 = (k54) this.e;
            if (k54Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = xp.b;
                xk9.n(background, k54Var3, drawableState2);
                return;
            }
            k54 k54Var4 = (k54) this.d;
            if (k54Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = xp.b;
                xk9.n(background, k54Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        of8 of8Var = (of8) this.b;
        if (of8Var.f == null) {
            of8Var.a();
        }
        float[] fArr = of8Var.f;
        of8 of8Var2 = (of8) this.c;
        if (of8Var2.f == null) {
            of8Var2.a();
        }
        float[] fArr2 = of8Var2.f;
        of8 of8Var3 = (of8) this.d;
        if (of8Var3.f == null) {
            of8Var3.a();
        }
        float[] fArr3 = of8Var3.f;
        of8 of8Var4 = (of8) this.e;
        if (of8Var4.f == null) {
            of8Var4.a();
        }
        float[] fArr4 = of8Var4.f;
        for (int i = 0; i < 200; i++) {
            byteBuffer.put((byte) (fArr2[i] * 255.0f));
            byteBuffer.put((byte) (fArr3[i] * 255.0f));
            byteBuffer.put((byte) (fArr4[i] * 255.0f));
            byteBuffer.put((byte) (fArr[i] * 255.0f));
        }
        byteBuffer.position(0);
    }

    public final void d(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i) {
            sh9 sh9Var = (sh9) priorityQueue.poll();
            String str = dkc.a;
            int i2 = 0;
            while (true) {
                arrayList = sh9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((th9) this.b).m(sh9Var.b, (r48) arrayList.get(i2));
                ((ArrayDeque) this.c).push((r48) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            sh9 sh9Var2 = (sh9) this.f;
            if (sh9Var2 != null && sh9Var2.b == sh9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(sh9Var);
        }
    }

    public final zkc e(sd4 sd4Var) {
        uo3 b = ((y47) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        sw4[] sw4VarArr = (sw4[]) b.b;
        sw4[] l = l(sw4VarArr);
        sw4[] sw4VarArr2 = (sw4[]) b.c;
        sw4[] l2 = l(sw4VarArr2);
        g23 g23Var = sw4.k;
        Arrays.sort(l, g23Var);
        Arrays.sort(l2, g23Var);
        int length = sw4VarArr.length + sw4VarArr2.length;
        this.f = sd4Var;
        tx4 tx4Var = (tx4) this.e;
        if (tx4Var != null && Arrays.equals(l, tx4Var.a) && Arrays.equals(l2, ((tx4) this.e).b) && hashMap.equals(((tx4) this.e).c) && ((sx4) this.c).equals(((tx4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        k54 k54Var = (k54) this.e;
        if (k54Var != null) {
            return (ColorStateList) k54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        k54 k54Var = (k54) this.e;
        if (k54Var != null) {
            return (PorterDuff.Mode) k54Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = y89.z;
        ou9 v = ou9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        gpc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                xp xpVar = (xp) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (xpVar) {
                    i2 = xpVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                yoc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                yoc.g(view, jt3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            v.y();
        }
    }

    public final void i() {
        this.a = -1;
        n(null);
        b();
    }

    public final void j(int i) {
        ColorStateList colorStateList;
        this.a = i;
        xp xpVar = (xp) this.c;
        if (xpVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (xpVar) {
                colorStateList = xpVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final zkc k(sw4[] sw4VarArr, sw4[] sw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (sw4 sw4Var : sw4VarArr) {
            hashMap2.put(Integer.valueOf(sw4Var.b), (String) hashMap.get(Integer.valueOf(sw4Var.b)));
        }
        for (sw4 sw4Var2 : sw4VarArr2) {
            hashMap2.put(Integer.valueOf(sw4Var2.b), (String) hashMap.get(Integer.valueOf(sw4Var2.b)));
        }
        this.a++;
        tx4 b = tx4.b(sw4VarArr, sw4VarArr2, hashMap2, (String) this.d, (sx4) this.c, (tx4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final sw4[] l(sw4[] sw4VarArr) {
        sw4[] sw4VarArr2 = (sw4[]) sw4VarArr.clone();
        if (((tx4) this.e) != null) {
            for (int i = 0; i < sw4VarArr2.length; i++) {
                sw4 sw4Var = sw4VarArr2[i];
                sw4 c = ((tx4) this.e).c(sw4Var.a, sw4Var.c);
                if (c != null && c.c(sw4VarArr2[i])) {
                    sw4VarArr2[i] = c;
                }
            }
        }
        return sw4VarArr2;
    }

    public final void m(Runnable runnable) {
        oob oobVar = (oob) this.b;
        if (!oobVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        oobVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            k54 k54Var = (k54) this.d;
            k54 k54Var2 = k54Var;
            if (k54Var == null) {
                Object obj = new Object();
                this.d = obj;
                k54Var2 = obj;
            }
            k54Var2.c = colorStateList;
            k54Var2.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        k54 k54Var = (k54) this.e;
        k54 k54Var2 = k54Var;
        if (k54Var == null) {
            Object obj = new Object();
            this.e = obj;
            k54Var2 = obj;
        }
        k54Var2.c = colorStateList;
        k54Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        k54 k54Var = (k54) this.e;
        k54 k54Var2 = k54Var;
        if (k54Var == null) {
            Object obj = new Object();
            this.e = obj;
            k54Var2 = obj;
        }
        k54Var2.d = mode;
        k54Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((of8) this.b).b() && ((of8) this.c).b() && ((of8) this.d).b() && ((of8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.zkc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx4.s(int):zkc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            x84 x84Var = ((o84) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            x84Var.y1();
            x84Var.l.h.b(40, intValue, 0).b();
            x84Var.m.e(21, new me(intValue, (byte) 4));
        }
    }

    public yx4(y47 y47Var, sx4 sx4Var, String str) {
        this.b = y47Var;
        this.c = sx4Var;
        this.d = str;
    }

    public yx4(th9 th9Var) {
        this.b = th9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public yx4(Object obj, Looper looper, Looper looper2, mob mobVar, o84 o84Var) {
        this.b = mobVar.a(looper, null);
        this.c = mobVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = o84Var;
    }

    public yx4(int[] iArr, m9c[] m9cVarArr, int[] iArr2, int[][][] iArr3, m9c m9cVar) {
        this.b = iArr;
        this.c = m9cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = m9cVar;
        this.a = iArr.length;
    }

    public yx4(View view) {
        this.a = -1;
        this.b = view;
        this.c = xp.a();
    }
}
