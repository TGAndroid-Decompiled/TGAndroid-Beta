package defpackage;

import android.net.Uri;
import android.text.SpannableStringBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class wq7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public wq7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        o08 o08Var = (o08) ((WeakReference) this.b).get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && o08Var != null) {
            k08 k08Var = o08Var.b[0];
            if (!o08Var.h) {
                boolean z = k08Var.E;
                ArrayList arrayList = k08Var.a;
                if (z) {
                    boolean z2 = k08Var.t;
                    if (z2 && k08Var.y) {
                        k08Var.A = true;
                        k08Var.x = true;
                    } else if (!k08Var.u) {
                        k08Var.B = z2;
                    } else {
                        o08Var.B1();
                        int size = arrayList.size() - 1;
                        while (size >= 0 && (!(arrayList.get(size) instanceof qh7) || !k08Var.g.contains(o08.M1(((qh7) arrayList.get(size)).k)))) {
                            size--;
                        }
                        HashSet hashSet = new HashSet();
                        for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                            if (arrayList.get(size2) instanceof qh7) {
                                hashSet.add(o08.N1(k08Var, size2));
                            } else {
                                arrayList.remove(size2);
                            }
                        }
                        q08 n0 = o08Var.n0(0);
                        if (n0 != null) {
                            ArrayList arrayList2 = n0.d;
                            int i2 = 0;
                            int i3 = 0;
                            while (i2 < arrayList2.size()) {
                                p08 p08Var = (p08) arrayList2.get(i2);
                                if (hashSet.contains(p08Var.i)) {
                                    int i4 = i2 - 1;
                                    arrayList2.remove(i2);
                                    p08Var.i = null;
                                    if (!p08Var.k && !p08Var.j) {
                                        n0.c.add(i3, p08Var);
                                        i2 = i4;
                                        i3++;
                                    } else {
                                        i2 = i4;
                                    }
                                }
                                i2++;
                            }
                        }
                        k08Var.v = false;
                        k08Var.w = false;
                        k08Var.A = false;
                        o08Var.z0(0);
                        o08Var.h2(true);
                        o08Var.Q1(0);
                        if (k08Var.t) {
                            k08Var.B = true;
                            o08Var.g2(k08Var);
                            return;
                        }
                        o08Var.y1(0, false);
                    }
                }
            }
        }
    }

    private final void b() {
        ((o08) this.b).g1((j08) this.c);
    }

    private final void c() {
        b61.b0((e) this.b).Q(2131624127, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void d() {
        ((d18) this.b).a.presentFragment(wx1.oa(((TLRPC.User) this.c).id));
    }

    private final void e() {
        ((d18) this.b).a.presentFragment(ProfileActivity.m3(((TLRPC.User[]) this.c)[0].id));
    }

    private final void f() {
        k31.r(((d18) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
    }

    private final void g() {
        ((pg5) this.b).a((TLRPC.User) this.c);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq7.run():void");
    }
}
