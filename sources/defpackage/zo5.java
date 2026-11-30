package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class zo5 {
    public final lp5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public g2a h;
    public mp5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public yo5 s;
    public gp5 t;
    public ap5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public zo5(lp5 lp5Var) {
        this.A = lp5Var;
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
                mp5 mp5Var = this.i;
                if (mp5Var.f != null) {
                    zc4.H(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (mp5Var.i != null) {
                    zc4.H(this.o).g(this.i.i);
                } else if (mp5Var.h != null) {
                    zc4.H(this.o).e(null, this.i.h, null, null, null, null);
                } else if (mp5Var.v != null) {
                    zc4.H(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            ap5 ap5Var = this.u;
            if (ap5Var != null) {
                lp5 lp5Var = this.A;
                if (i == 1) {
                    lp5Var.q.a(ap5Var);
                } else {
                    ((jp3) lp5Var.p.b).remove(ap5Var);
                    dx2 dx2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        dx2Var.getClass();
                    } else {
                        ((jp3) dx2Var.b).remove(runnable);
                    }
                }
                ap5 ap5Var2 = this.u;
                synchronized (ap5Var2.b) {
                    try {
                        ap5Var2.d = true;
                        Thread thread = ap5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            gp5 gp5Var = this.t;
            if (gp5Var != null) {
                this.A.n.remove(gp5Var);
                this.t.cancel(true);
                this.t = null;
            }
            yo5 yo5Var = this.s;
            if (yo5Var != null) {
                this.A.o.remove(yo5Var);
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
                this.A.j.remove(lp5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        zo5 zo5Var;
        lp5 lp5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            zo5Var = this;
            hl.d3(new ly4(zo5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 8));
        } else {
            zo5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            lp5Var = zo5Var.A;
            if (i >= size) {
                break;
            }
            lp5Var.k.remove(((ImageReceiver) arrayList2.get(i)).A(zo5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = zo5Var.e;
        if (str2 != null) {
            lp5Var.g.remove(str2);
        }
        String str3 = zo5Var.e;
        if (str3 != null) {
            lp5Var.h.remove(str3);
        }
        String str4 = zo5Var.d;
        if (str4 != null) {
            lp5Var.i.remove(str4);
            lp5Var.j.remove(lp5.j(zo5Var.d));
        }
    }
}
