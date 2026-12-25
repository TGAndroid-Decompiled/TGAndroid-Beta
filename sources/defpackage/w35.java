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
public final class w35 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public w35() {
        this.b = new to8();
        this.c = new to8();
        this.d = new to8();
        this.e = new to8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.yd8 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w35.a(long, yd8):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((ba4) this.d) != null) {
                ba4 ba4Var = (ba4) this.f;
                if (ba4Var == null) {
                    ba4Var = new ba4();
                    this.f = ba4Var;
                }
                ba4Var.d = null;
                ba4Var.c = false;
                ba4Var.e = null;
                ba4Var.b = false;
                WeakHashMap weakHashMap = b3d.a;
                ColorStateList c = t2d.c(view);
                if (c != null) {
                    ba4Var.c = true;
                    ba4Var.d = c;
                }
                PorterDuff.Mode d = t2d.d(view);
                if (d != null) {
                    ba4Var.b = true;
                    ba4Var.e = d;
                }
                if (ba4Var.c || ba4Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = gr.b;
                    hu9.n(background, ba4Var, drawableState);
                    return;
                }
            }
            ba4 ba4Var2 = (ba4) this.e;
            if (ba4Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = gr.b;
                hu9.n(background, ba4Var2, drawableState2);
                return;
            }
            ba4 ba4Var3 = (ba4) this.d;
            if (ba4Var3 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = gr.b;
                hu9.n(background, ba4Var3, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        to8 to8Var = (to8) this.b;
        if (to8Var.f == null) {
            to8Var.a();
        }
        float[] fArr = to8Var.f;
        to8 to8Var2 = (to8) this.c;
        if (to8Var2.f == null) {
            to8Var2.a();
        }
        float[] fArr2 = to8Var2.f;
        to8 to8Var3 = (to8) this.d;
        if (to8Var3.f == null) {
            to8Var3.a();
        }
        float[] fArr3 = to8Var3.f;
        to8 to8Var4 = (to8) this.e;
        if (to8Var4.f == null) {
            to8Var4.a();
        }
        float[] fArr4 = to8Var4.f;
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
            jr9 jr9Var = (jr9) priorityQueue.poll();
            String str = swc.a;
            int i2 = 0;
            while (true) {
                arrayList = jr9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((kr9) this.b).k(jr9Var.b, (yd8) arrayList.get(i2));
                ((ArrayDeque) this.c).push((yd8) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            jr9 jr9Var2 = (jr9) this.f;
            if (jr9Var2 != null && jr9Var2.b == jr9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(jr9Var);
        }
    }

    public final pxc e(bj4 bj4Var) {
        z63 b = ((fd7) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        s25[] s25VarArr = (s25[]) b.b;
        s25[] l = l(s25VarArr);
        s25[] s25VarArr2 = (s25[]) b.c;
        s25[] l2 = l(s25VarArr2);
        b53 b53Var = s25.k;
        Arrays.sort(l, b53Var);
        Arrays.sort(l2, b53Var);
        int length = s25VarArr.length + s25VarArr2.length;
        this.f = bj4Var;
        r35 r35Var = (r35) this.e;
        if (r35Var != null && Arrays.equals(l, r35Var.a) && Arrays.equals(l2, ((r35) this.e).b) && hashMap.equals(((r35) this.e).c) && ((q35) this.c).equals(((r35) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        ba4 ba4Var = (ba4) this.e;
        if (ba4Var != null) {
            return (ColorStateList) ba4Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        ba4 ba4Var = (ba4) this.e;
        if (ba4Var != null) {
            return (PorterDuff.Mode) ba4Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = qi9.z;
        xg8 R = xg8.R(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) R.c;
        View view2 = (View) this.b;
        b3d.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) R.c, i);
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
                t2d.f(view, R.D(1));
            }
            if (typedArray.hasValue(2)) {
                t2d.g(view, xx3.b(typedArray.getInt(2, -1), null));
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

    public final pxc k(s25[] s25VarArr, s25[] s25VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (s25 s25Var : s25VarArr) {
            hashMap2.put(Integer.valueOf(s25Var.b), (String) hashMap.get(Integer.valueOf(s25Var.b)));
        }
        for (s25 s25Var2 : s25VarArr2) {
            hashMap2.put(Integer.valueOf(s25Var2.b), (String) hashMap.get(Integer.valueOf(s25Var2.b)));
        }
        this.a++;
        r35 b = r35.b(s25VarArr, s25VarArr2, hashMap2, (String) this.d, (q35) this.c, (r35) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final s25[] l(s25[] s25VarArr) {
        s25[] s25VarArr2 = (s25[]) s25VarArr.clone();
        if (((r35) this.e) != null) {
            for (int i = 0; i < s25VarArr2.length; i++) {
                s25 s25Var = s25VarArr2[i];
                s25 c = ((r35) this.e).c(s25Var.a, s25Var.c);
                if (c != null && c.c(s25VarArr2[i])) {
                    s25VarArr2[i] = c;
                }
            }
        }
        return s25VarArr2;
    }

    public final void m(Runnable runnable) {
        a0c a0cVar = (a0c) this.b;
        if (!a0cVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        a0cVar.f(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            ba4 ba4Var = (ba4) this.d;
            if (ba4Var == null) {
                ba4Var = new ba4();
                this.d = ba4Var;
            }
            ba4Var.d = colorStateList;
            ba4Var.c = true;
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
        tjf.q(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        ba4 ba4Var = (ba4) this.e;
        if (ba4Var == null) {
            ba4Var = new ba4();
            this.e = ba4Var;
        }
        ba4Var.d = colorStateList;
        ba4Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        ba4 ba4Var = (ba4) this.e;
        if (ba4Var == null) {
            ba4Var = new ba4();
            this.e = ba4Var;
        }
        ba4Var.e = mode;
        ba4Var.b = true;
        b();
    }

    public final boolean r() {
        if (((to8) this.b).b() && ((to8) this.c).b() && ((to8) this.d).b() && ((to8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.pxc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w35.s(int):pxc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            yd4 yd4Var = ((od4) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            yd4Var.B1();
            yd4Var.l.h.b(40, intValue, 0).b();
            yd4Var.m.e(21, new vf(intValue, (byte) 5));
        }
    }

    public w35(fd7 fd7Var, q35 q35Var, String str) {
        this.b = fd7Var;
        this.c = q35Var;
        this.d = str;
    }

    public w35(kr9 kr9Var) {
        this.b = kr9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public w35(Object obj, Looper looper, Looper looper2, yzb yzbVar, od4 od4Var) {
        this.b = yzbVar.a(looper, null);
        this.c = yzbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = od4Var;
    }

    public w35(int[] iArr, ilc[] ilcVarArr, int[] iArr2, int[][][] iArr3, ilc ilcVar) {
        this.b = iArr;
        this.c = ilcVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = ilcVar;
        this.a = iArr.length;
    }

    public w35(View view) {
        this.a = -1;
        this.b = view;
        this.c = gr.a();
    }
}
