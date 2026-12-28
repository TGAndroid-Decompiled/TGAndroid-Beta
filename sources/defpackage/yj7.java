package defpackage;

import android.net.Uri;
import android.text.SpannableStringBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class yj7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public yj7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        st7 st7Var = (st7) ((WeakReference) this.b).get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && st7Var != null) {
            ot7 ot7Var = st7Var.b[0];
            if (!st7Var.h) {
                boolean z = ot7Var.E;
                ArrayList arrayList = ot7Var.a;
                if (z) {
                    boolean z2 = ot7Var.t;
                    if (z2 && ot7Var.y) {
                        ot7Var.A = true;
                        ot7Var.x = true;
                    } else if (!ot7Var.u) {
                        ot7Var.B = z2;
                    } else {
                        st7Var.B1();
                        int size = arrayList.size() - 1;
                        while (size >= 0 && (!(arrayList.get(size) instanceof xa7) || !ot7Var.g.contains(st7.M1(((xa7) arrayList.get(size)).k)))) {
                            size--;
                        }
                        HashSet hashSet = new HashSet();
                        for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                            if (arrayList.get(size2) instanceof xa7) {
                                hashSet.add(st7.N1(ot7Var, size2));
                            } else {
                                arrayList.remove(size2);
                            }
                        }
                        ut7 o0 = st7Var.o0(0);
                        if (o0 != null) {
                            ArrayList arrayList2 = o0.d;
                            int i2 = 0;
                            int i3 = 0;
                            while (i2 < arrayList2.size()) {
                                tt7 tt7Var = (tt7) arrayList2.get(i2);
                                if (hashSet.contains(tt7Var.i)) {
                                    int i4 = i2 - 1;
                                    arrayList2.remove(i2);
                                    tt7Var.i = null;
                                    if (!tt7Var.k && !tt7Var.j) {
                                        o0.c.add(i3, tt7Var);
                                        i2 = i4;
                                        i3++;
                                    } else {
                                        i2 = i4;
                                    }
                                }
                                i2++;
                            }
                        }
                        ot7Var.v = false;
                        ot7Var.w = false;
                        ot7Var.A = false;
                        st7Var.z0(0);
                        st7Var.h2(true);
                        st7Var.Q1(0);
                        if (ot7Var.t) {
                            ot7Var.B = true;
                            st7Var.g2(ot7Var);
                            return;
                        }
                        st7Var.y1(0, false);
                    }
                }
            }
        }
    }

    private final void b() {
        ((st7) this.b).g1((nt7) this.c);
    }

    private final void c() {
        u41.b0((e) this.b).Q(2131624127, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void d() {
        ((gu7) this.b).a.presentFragment(yv1.ra(((qzc) this.c).id));
    }

    private final void e() {
        ((gc5) this.b).a((qzc) this.c);
    }

    private final void f() {
        ((gu7) this.b).a.presentFragment(ProfileActivity.m3(((qzc[]) this.c)[0].id));
    }

    private final void g() {
        e21.r(((gu7) this.b).a.getParentActivity(), Uri.parse(((eqb) this.c).url), true, false);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj7.run():void");
    }
}
