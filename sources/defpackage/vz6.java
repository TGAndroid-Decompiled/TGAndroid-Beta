package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class vz6 {
    public final byte a;
    public int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public final Object j;
    public Object k;

    public vz6(t45 t45Var, xz6 xz6Var, pz6 pz6Var, int i, xz6 xz6Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(t45Var);
        this.g = xz6Var;
        this.e = pz6Var;
        this.b = i;
        this.f = t45Var.d;
        this.h = xz6Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        t45Var.a.postDelayed(new uz6(this, (byte) 1), 15000L);
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                pz6 pz6Var = (pz6) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (pz6Var != null) {
                        pz6Var.h(0);
                        pz6Var.d();
                        return;
                    }
                    return;
                }
                return;
            default:
                rb9 rb9Var = (rb9) obj;
                ValueAnimator valueAnimator = (ValueAnimator) this.g;
                if (valueAnimator == null) {
                    if (!rb9Var.Z1) {
                        return;
                    }
                } else {
                    valueAnimator.cancel();
                }
                rb9Var.setVerticalScrollBarEnabled(true);
                rb9Var.Z1 = false;
                vb9 adapter = rb9Var.getAdapter();
                if (adapter instanceof ua9) {
                    ((ua9) adapter).E();
                }
                this.g = null;
                int childCount = rb9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = rb9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof yn5) {
                        ((yn5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        xa1 xa1Var;
        xz6 xz6Var = (xz6) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        zz6.b();
        if (!this.c && !this.d) {
            t45 t45Var = (t45) weakReference.get();
            if (t45Var != null && t45Var.g == this && ((xa1Var = (xa1) this.k) == null || !xa1Var.isCancelled())) {
                this.c = true;
                t45Var.g = null;
                t45 t45Var2 = (t45) weakReference.get();
                if (t45Var2 != null) {
                    HashMap hashMap = t45Var2.b;
                    if (t45Var2.d == xz6Var) {
                        Message obtainMessage = t45Var2.a.obtainMessage(263, xz6Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        pz6 pz6Var = t45Var2.e;
                        if (pz6Var != null) {
                            pz6Var.h(i);
                            t45Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (pz6 pz6Var2 : hashMap.values()) {
                                pz6Var2.h(i);
                                pz6Var2.d();
                            }
                            hashMap.clear();
                        }
                        t45Var2.e = null;
                    }
                }
                t45 t45Var3 = (t45) weakReference.get();
                if (t45Var3 != null) {
                    xz6 xz6Var2 = (xz6) this.g;
                    t45Var3.d = xz6Var2;
                    t45Var3.e = (pz6) this.e;
                    xz6 xz6Var3 = (xz6) this.h;
                    q45 q45Var = t45Var3.a;
                    if (xz6Var3 == null) {
                        Message obtainMessage2 = q45Var.obtainMessage(262, new v38(xz6Var, xz6Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = q45Var.obtainMessage(264, new v38(xz6Var3, xz6Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    t45Var3.b.clear();
                    t45Var3.g();
                    t45Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        t45Var3.d.n(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            a();
        }
    }

    public final void c(int i, int i2, boolean z) {
        d(i, i2, z, false);
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        ua9 ua9Var;
        vb9 vb9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        l86 l86Var = (l86) this.f;
        rb9 rb9Var = (rb9) this.e;
        if (!rb9Var.Z1) {
            if (rb9Var.getItemAnimator() != null) {
                if (z2) {
                    ac9 itemAnimator = rb9Var.getItemAnimator();
                    sa9 sa9Var = new sa9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(sa9Var);
                        return;
                    }
                } else if (rb9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                l86Var.h1(i, i2, z);
                return;
            }
            int childCount = rb9Var.getChildCount();
            if (childCount != 0 && rb9Var.getVisibility() == 0 && gg7.g1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                rb9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                vb9 adapter = rb9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = rb9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    l86Var.getClass();
                    sparseArray.put(cc9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((dc9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                vb9Var = adapter;
                                i3++;
                                adapter = vb9Var;
                            } else {
                                vb9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            vb9Var = adapter;
                            j = ((dc9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        vb9Var = adapter;
                    }
                    if (childAt instanceof yn5) {
                        ((yn5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = vb9Var;
                }
                vb9 vb9Var2 = adapter;
                rb9Var.I0();
                rb9Var.u0();
                la laVar = rb9Var.d;
                laVar.l((ArrayList) laVar.d);
                laVar.l((ArrayList) laVar.e);
                laVar.b = 0;
                xh2 xh2Var = rb9Var.b;
                vb9 vb9Var3 = rb9Var.x;
                xh2Var.e(vb9Var3, vb9Var3);
                rb9Var.y0.f = true;
                rb9Var.e.g0();
                xh2Var.m();
                if (vb9Var2 instanceof ua9) {
                    ua9Var = (ua9) vb9Var2;
                } else {
                    ua9Var = null;
                }
                ua9 ua9Var2 = ua9Var;
                l86Var.h1(i, i2, z);
                if (vb9Var2 != null) {
                    vb9Var2.f();
                }
                rb9Var.I0();
                rb9Var.setVerticalScrollBarEnabled(false);
                s7i s7iVar = (s7i) this.i;
                if (s7iVar != null) {
                    s7iVar.c();
                }
                rb9Var.Z1 = true;
                if (ua9Var2 != null) {
                    ua9Var2.c = true;
                    ua9Var2.d = false;
                    ua9Var2.e.clear();
                    ua9Var2.f.clear();
                }
                rb9Var.addOnLayoutChangeListener(new ta9(this, vb9Var2, arrayList, z3, ua9Var2));
                return;
            }
            l86Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public vz6(rb9 rb9Var, l86 l86Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = rb9Var;
        this.f = l86Var;
    }
}
