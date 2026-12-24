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
public final class xy4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public xy4() {
        this.b = new gj8();
        this.c = new gj8();
        this.d = new gj8();
        this.e = new gj8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.m88 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy4.a(long, m88):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((b64) this.d) != null) {
                b64 b64Var = (b64) this.f;
                b64 b64Var2 = b64Var;
                if (b64Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    b64Var2 = obj;
                }
                b64Var2.c = null;
                b64Var2.b = false;
                b64Var2.d = null;
                b64Var2.a = false;
                WeakHashMap weakHashMap = cvc.a;
                ColorStateList c = uuc.c(view);
                if (c != null) {
                    b64Var2.b = true;
                    b64Var2.c = c;
                }
                PorterDuff.Mode d = uuc.d(view);
                if (d != null) {
                    b64Var2.a = true;
                    b64Var2.d = d;
                }
                if (b64Var2.b || b64Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    po9.n(background, b64Var2, drawableState);
                    return;
                }
            }
            b64 b64Var3 = (b64) this.e;
            if (b64Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                po9.n(background, b64Var3, drawableState2);
                return;
            }
            b64 b64Var4 = (b64) this.d;
            if (b64Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = fq.b;
                po9.n(background, b64Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        gj8 gj8Var = (gj8) this.b;
        if (gj8Var.f == null) {
            gj8Var.a();
        }
        float[] fArr = gj8Var.f;
        gj8 gj8Var2 = (gj8) this.c;
        if (gj8Var2.f == null) {
            gj8Var2.a();
        }
        float[] fArr2 = gj8Var2.f;
        gj8 gj8Var3 = (gj8) this.d;
        if (gj8Var3.f == null) {
            gj8Var3.a();
        }
        float[] fArr3 = gj8Var3.f;
        gj8 gj8Var4 = (gj8) this.e;
        if (gj8Var4.f == null) {
            gj8Var4.a();
        }
        float[] fArr4 = gj8Var4.f;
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
            pl9 pl9Var = (pl9) priorityQueue.poll();
            String str = spc.a;
            int i2 = 0;
            while (true) {
                arrayList = pl9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ql9) this.b).x(pl9Var.b, (m88) arrayList.get(i2));
                ((ArrayDeque) this.c).push((m88) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            pl9 pl9Var2 = (pl9) this.f;
            if (pl9Var2 != null && pl9Var2.b == pl9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(pl9Var);
        }
    }

    public final pqc e(je4 je4Var) {
        ue3 b = ((u77) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.b;
        sx4[] sx4VarArr = (sx4[]) b.c;
        sx4[] l = l(sx4VarArr);
        sx4[] sx4VarArr2 = (sx4[]) b.d;
        sx4[] l2 = l(sx4VarArr2);
        t23 t23Var = sx4.k;
        Arrays.sort(l, t23Var);
        Arrays.sort(l2, t23Var);
        int length = sx4VarArr.length + sx4VarArr2.length;
        this.f = je4Var;
        sy4 sy4Var = (sy4) this.e;
        if (sy4Var != null && Arrays.equals(l, sy4Var.a) && Arrays.equals(l2, ((sy4) this.e).b) && hashMap.equals(((sy4) this.e).c) && ((ry4) this.c).equals(((sy4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        b64 b64Var = (b64) this.e;
        if (b64Var != null) {
            return (ColorStateList) b64Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        b64 b64Var = (b64) this.e;
        if (b64Var != null) {
            return (PorterDuff.Mode) b64Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = wc9.z;
        on9 G = on9.G(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) G.c;
        View view2 = (View) this.b;
        cvc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) G.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                fq fqVar = (fq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (fqVar) {
                    i2 = fqVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                uuc.f(view, G.s(1));
            }
            if (typedArray.hasValue(2)) {
                uuc.g(view, fu3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            G.M();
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
        fq fqVar = (fq) this.c;
        if (fqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (fqVar) {
                colorStateList = fqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final pqc k(sx4[] sx4VarArr, sx4[] sx4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (sx4 sx4Var : sx4VarArr) {
            hashMap2.put(Integer.valueOf(sx4Var.b), (String) hashMap.get(Integer.valueOf(sx4Var.b)));
        }
        for (sx4 sx4Var2 : sx4VarArr2) {
            hashMap2.put(Integer.valueOf(sx4Var2.b), (String) hashMap.get(Integer.valueOf(sx4Var2.b)));
        }
        this.a++;
        sy4 b = sy4.b(sx4VarArr, sx4VarArr2, hashMap2, (String) this.d, (ry4) this.c, (sy4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final sx4[] l(sx4[] sx4VarArr) {
        sx4[] sx4VarArr2 = (sx4[]) sx4VarArr.clone();
        if (((sy4) this.e) != null) {
            for (int i = 0; i < sx4VarArr2.length; i++) {
                sx4 sx4Var = sx4VarArr2[i];
                sx4 c = ((sy4) this.e).c(sx4Var.a, sx4Var.c);
                if (c != null && c.c(sx4VarArr2[i])) {
                    sx4VarArr2[i] = c;
                }
            }
        }
        return sx4VarArr2;
    }

    public final void m(Runnable runnable) {
        ktb ktbVar = (ktb) this.b;
        if (!ktbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        ktbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            b64 b64Var = (b64) this.d;
            b64 b64Var2 = b64Var;
            if (b64Var == null) {
                Object obj = new Object();
                this.d = obj;
                b64Var2 = obj;
            }
            b64Var2.c = colorStateList;
            b64Var2.b = true;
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
        vaf.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        b64 b64Var = (b64) this.e;
        b64 b64Var2 = b64Var;
        if (b64Var == null) {
            Object obj = new Object();
            this.e = obj;
            b64Var2 = obj;
        }
        b64Var2.c = colorStateList;
        b64Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        b64 b64Var = (b64) this.e;
        b64 b64Var2 = b64Var;
        if (b64Var == null) {
            Object obj = new Object();
            this.e = obj;
            b64Var2 = obj;
        }
        b64Var2.d = mode;
        b64Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((gj8) this.b).b() && ((gj8) this.c).b() && ((gj8) this.d).b() && ((gj8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.pqc s(int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy4.s(int):pqc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            o94 o94Var = ((f94) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            o94Var.y1();
            o94Var.l.h.b(40, intValue, 0).b();
            o94Var.m.e(21, new te(intValue, (byte) 5));
        }
    }

    public xy4(u77 u77Var, ry4 ry4Var, String str) {
        this.b = u77Var;
        this.c = ry4Var;
        this.d = str;
    }

    public xy4(ql9 ql9Var) {
        this.b = ql9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public xy4(Object obj, Looper looper, Looper looper2, itb itbVar, f94 f94Var) {
        this.b = itbVar.a(looper, null);
        this.c = itbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = f94Var;
    }

    public xy4(int[] iArr, tec[] tecVarArr, int[] iArr2, int[][][] iArr3, tec tecVar) {
        this.b = iArr;
        this.c = tecVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = tecVar;
        this.a = iArr.length;
    }

    public xy4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
