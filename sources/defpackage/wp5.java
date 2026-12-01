package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class wp5 {
    public final iq5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public i3a h;
    public jq5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public vp5 s;
    public dq5 t;
    public xp5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public wp5(iq5 iq5Var) {
        this.A = iq5Var;
    }

    public final void a(ImageReceiver imageReceiver, String str, String str2, int i, int i2) {
        ArrayList arrayList = this.v;
        int indexOf = arrayList.indexOf(imageReceiver);
        ArrayList arrayList2 = this.w;
        if (indexOf >= 0 && Objects.equals(((ImageReceiver) arrayList.get(indexOf)).R, str)) {
            arrayList2.set(indexOf, Integer.valueOf(i2));
            return;
        }
        arrayList.add(imageReceiver);
        arrayList2.add(Integer.valueOf(i2));
        this.x.add(str);
        this.y.add(str2);
        this.z.add(Integer.valueOf(i));
        this.A.k.put(imageReceiver.A(i), this);
    }

    public final void b(ImageReceiver imageReceiver) {
        ArrayList arrayList;
        int i = this.m;
        int i2 = 0;
        while (true) {
            int size = this.v.size();
            arrayList = this.v;
            if (i2 >= size) {
                break;
            }
            ImageReceiver imageReceiver2 = (ImageReceiver) arrayList.get(i2);
            if (imageReceiver2 == null || imageReceiver2 == imageReceiver) {
                this.v.remove(i2);
                this.w.remove(i2);
                this.x.remove(i2);
                this.y.remove(i2);
                i = ((Integer) this.z.remove(i2)).intValue();
                if (imageReceiver2 != null) {
                    this.A.k.remove(imageReceiver2.A(i));
                }
                i2--;
            }
            i2++;
        }
        if (arrayList.isEmpty()) {
            if (this.i != null && !this.A.w.containsKey(this.d)) {
                jq5 jq5Var = this.i;
                if (jq5Var.f != null) {
                    vd4.H(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (jq5Var.i != null) {
                    vd4.H(this.o).g(this.i.i);
                } else if (jq5Var.h != null) {
                    vd4.H(this.o).e(null, this.i.h, null, null, null, null);
                } else if (jq5Var.v != null) {
                    vd4.H(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            xp5 xp5Var = this.u;
            if (xp5Var != null) {
                iq5 iq5Var = this.A;
                if (i == 1) {
                    iq5Var.q.a(xp5Var);
                } else {
                    ((dq3) iq5Var.p.b).remove(xp5Var);
                    wx2 wx2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        wx2Var.getClass();
                    } else {
                        ((dq3) wx2Var.b).remove(runnable);
                    }
                }
                xp5 xp5Var2 = this.u;
                synchronized (xp5Var2.b) {
                    try {
                        xp5Var2.d = true;
                        Thread thread = xp5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            dq5 dq5Var = this.t;
            if (dq5Var != null) {
                this.A.n.remove(dq5Var);
                this.t.cancel(true);
                this.t = null;
            }
            vp5 vp5Var = this.s;
            if (vp5Var != null) {
                this.A.o.remove(vp5Var);
                this.s.cancel(true);
                this.s = null;
            }
            String str = this.e;
            if (str != null) {
                this.A.g.remove(str);
            }
            String str2 = this.e;
            if (str2 != null) {
                this.A.h.remove(str2);
            }
            String str3 = this.d;
            if (str3 != null) {
                this.A.i.remove(str3);
                this.A.j.remove(iq5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        wp5 wp5Var;
        iq5 iq5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            wp5Var = this;
            gl.d3(new iz4(wp5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 8));
        } else {
            wp5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            iq5Var = wp5Var.A;
            if (i >= size) {
                break;
            }
            iq5Var.k.remove(((ImageReceiver) arrayList2.get(i)).A(wp5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = wp5Var.e;
        if (str2 != null) {
            iq5Var.g.remove(str2);
        }
        String str3 = wp5Var.e;
        if (str3 != null) {
            iq5Var.h.remove(str3);
        }
        String str4 = wp5Var.d;
        if (str4 != null) {
            iq5Var.i.remove(str4);
            iq5Var.j.remove(iq5.j(wp5Var.d));
        }
    }
}
