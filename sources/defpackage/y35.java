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
public final class y35 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public y35() {
        this.b = new tp8();
        this.c = new tp8();
        this.d = new tp8();
        this.e = new tp8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.ye8 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y35.a(long, ye8):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((da4) this.d) != null) {
                da4 da4Var = (da4) this.f;
                if (da4Var == null) {
                    da4Var = new da4();
                    this.f = da4Var;
                }
                da4Var.d = null;
                da4Var.c = false;
                da4Var.e = null;
                da4Var.b = false;
                WeakHashMap weakHashMap = m4d.a;
                ColorStateList c = e4d.c(view);
                if (c != null) {
                    da4Var.c = true;
                    da4Var.d = c;
                }
                PorterDuff.Mode d = e4d.d(view);
                if (d != null) {
                    da4Var.b = true;
                    da4Var.e = d;
                }
                if (da4Var.c || da4Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = gr.b;
                    hv9.n(background, da4Var, drawableState);
                    return;
                }
            }
            da4 da4Var2 = (da4) this.e;
            if (da4Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = gr.b;
                hv9.n(background, da4Var2, drawableState2);
                return;
            }
            da4 da4Var3 = (da4) this.d;
            if (da4Var3 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = gr.b;
                hv9.n(background, da4Var3, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        tp8 tp8Var = (tp8) this.b;
        if (tp8Var.f == null) {
            tp8Var.a();
        }
        float[] fArr = tp8Var.f;
        tp8 tp8Var2 = (tp8) this.c;
        if (tp8Var2.f == null) {
            tp8Var2.a();
        }
        float[] fArr2 = tp8Var2.f;
        tp8 tp8Var3 = (tp8) this.d;
        if (tp8Var3.f == null) {
            tp8Var3.a();
        }
        float[] fArr3 = tp8Var3.f;
        tp8 tp8Var4 = (tp8) this.e;
        if (tp8Var4.f == null) {
            tp8Var4.a();
        }
        float[] fArr4 = tp8Var4.f;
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
            js9 js9Var = (js9) priorityQueue.poll();
            String str = ayc.a;
            int i2 = 0;
            while (true) {
                arrayList = js9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ks9) this.b).k(js9Var.b, (ye8) arrayList.get(i2));
                ((ArrayDeque) this.c).push((ye8) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            js9 js9Var2 = (js9) this.f;
            if (js9Var2 != null && js9Var2.b == js9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(js9Var);
        }
    }

    public final xyc e(dj4 dj4Var) {
        b73 b = ((ud7) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        u25[] u25VarArr = (u25[]) b.b;
        u25[] l = l(u25VarArr);
        u25[] u25VarArr2 = (u25[]) b.c;
        u25[] l2 = l(u25VarArr2);
        d53 d53Var = u25.k;
        Arrays.sort(l, d53Var);
        Arrays.sort(l2, d53Var);
        int length = u25VarArr.length + u25VarArr2.length;
        this.f = dj4Var;
        t35 t35Var = (t35) this.e;
        if (t35Var != null && Arrays.equals(l, t35Var.a) && Arrays.equals(l2, ((t35) this.e).b) && hashMap.equals(((t35) this.e).c) && ((s35) this.c).equals(((t35) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        da4 da4Var = (da4) this.e;
        if (da4Var != null) {
            return (ColorStateList) da4Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        da4 da4Var = (da4) this.e;
        if (da4Var != null) {
            return (PorterDuff.Mode) da4Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = qj9.z;
        xh8 R = xh8.R(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) R.c;
        View view2 = (View) this.b;
        m4d.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) R.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                gr grVar = (gr) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (grVar) {
                    i2 = grVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                e4d.f(view, R.D(1));
            }
            if (typedArray.hasValue(2)) {
                e4d.g(view, zx3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            R.X();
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
        gr grVar = (gr) this.c;
        if (grVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (grVar) {
                colorStateList = grVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final xyc k(u25[] u25VarArr, u25[] u25VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (u25 u25Var : u25VarArr) {
            hashMap2.put(Integer.valueOf(u25Var.b), (String) hashMap.get(Integer.valueOf(u25Var.b)));
        }
        for (u25 u25Var2 : u25VarArr2) {
            hashMap2.put(Integer.valueOf(u25Var2.b), (String) hashMap.get(Integer.valueOf(u25Var2.b)));
        }
        this.a++;
        t35 b = t35.b(u25VarArr, u25VarArr2, hashMap2, (String) this.d, (s35) this.c, (t35) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final u25[] l(u25[] u25VarArr) {
        u25[] u25VarArr2 = (u25[]) u25VarArr.clone();
        if (((t35) this.e) != null) {
            for (int i = 0; i < u25VarArr2.length; i++) {
                u25 u25Var = u25VarArr2[i];
                u25 c = ((t35) this.e).c(u25Var.a, u25Var.c);
                if (c != null && c.c(u25VarArr2[i])) {
                    u25VarArr2[i] = c;
                }
            }
        }
        return u25VarArr2;
    }

    public final void m(Runnable runnable) {
        h1c h1cVar = (h1c) this.b;
        if (!h1cVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        h1cVar.f(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            da4 da4Var = (da4) this.d;
            if (da4Var == null) {
                da4Var = new da4();
                this.d = da4Var;
            }
            da4Var.d = colorStateList;
            da4Var.c = true;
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
        alf.q(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        da4 da4Var = (da4) this.e;
        if (da4Var == null) {
            da4Var = new da4();
            this.e = da4Var;
        }
        da4Var.d = colorStateList;
        da4Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        da4 da4Var = (da4) this.e;
        if (da4Var == null) {
            da4Var = new da4();
            this.e = da4Var;
        }
        da4Var.e = mode;
        da4Var.b = true;
        b();
    }

    public final boolean r() {
        if (((tp8) this.b).b() && ((tp8) this.c).b() && ((tp8) this.d).b() && ((tp8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.xyc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y35.s(int):xyc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            ae4 ae4Var = ((qd4) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            ae4Var.B1();
            ae4Var.l.h.b(40, intValue, 0).b();
            ae4Var.m.e(21, new vf(intValue, (byte) 5));
        }
    }

    public y35(ud7 ud7Var, s35 s35Var, String str) {
        this.b = ud7Var;
        this.c = s35Var;
        this.d = str;
    }

    public y35(ks9 ks9Var) {
        this.b = ks9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public y35(Object obj, Looper looper, Looper looper2, f1c f1cVar, qd4 qd4Var) {
        this.b = f1cVar.a(looper, null);
        this.c = f1cVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = qd4Var;
    }

    public y35(int[] iArr, smc[] smcVarArr, int[] iArr2, int[][][] iArr3, smc smcVar) {
        this.b = iArr;
        this.c = smcVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = smcVar;
        this.a = iArr.length;
    }

    public y35(View view) {
        this.a = -1;
        this.b = view;
        this.c = gr.a();
    }
}
