package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class yra extends zf9 {
    public final Context c;
    public final h2a d;
    public boolean h;
    public qpa s;
    public final nsa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final wea n = new wea(this, (byte) 11);
    public final tg9 r = new tg9();
    public final w06 w = new w06(new z20(this, (byte) 7));
    public final HashSet x = new HashSet();

    public yra(nsa nsaVar, Context context) {
        this.y = nsaVar;
        this.c = context;
        h2a F1 = nsaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (nsaVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        g2a g2aVar;
        boolean z;
        int i;
        if (view instanceof ji3) {
            ji3 ji3Var = (ji3) view;
            long dialogId = ji3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((g2a) arrayList.get(i3)).a == dialogId) {
                        g2aVar = (g2a) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    g2aVar = null;
                    break;
                }
            }
            if (g2aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(g2aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = g2aVar.a;
            nsa nsaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && nsaVar.F1) {
                    nsaVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !nsaVar.F1) {
                    nsaVar.p1(true);
                    t7 t7Var = nsaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = nsaVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            nsaVar.n1(hashSet.size(), true);
            if (hashSet.size() > 0) {
                z = true;
            } else {
                z = false;
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i4 = 0;
                while (true) {
                    if (i4 < arrayList.size()) {
                        g2a g2aVar2 = (g2a) arrayList.get(i4);
                        if (g2aVar2.a == longValue) {
                            if (g2aVar2.b) {
                                continue;
                            } else {
                                z = false;
                                continue;
                            }
                        } else {
                            i4++;
                        }
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = nsaVar.y0;
            if (t7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                t7Var3.setVisibility(i);
            }
            t7 t7Var4 = nsaVar.z0;
            if (t7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                t7Var4.setVisibility(i2);
            }
            ji3Var.c0(hashSet.contains(Long.valueOf(g2aVar.a)), true);
        }
    }

    public final void F(boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.addAll(this.d.j);
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        return this.f.size();
    }

    @Override
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((g2a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        View view = bh9Var.a;
        if (!(view instanceof ji3)) {
            return;
        }
        ji3 ji3Var = (ji3) view;
        ArrayList arrayList = this.f;
        g2a g2aVar = (g2a) arrayList.get(i);
        ji3Var.d0(g2aVar.a, g2aVar.d, g2aVar.c(), false, false);
        boolean z = true;
        ji3Var.s0 = true;
        ji3Var.c0(this.x.contains(Long.valueOf(g2aVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        ji3Var.s2 = z;
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.y;
        int currentAccount = nsaVar.y1.getCurrentAccount();
        rxb rxbVar = nsaVar.I1;
        xra xraVar = new xra(this, this.c, currentAccount, rxbVar);
        xraVar.setDialogCellDelegate(nsaVar);
        xraVar.r0 = true;
        xyb.h(vxb.X5, rxbVar, xraVar);
        return new bh9(xraVar);
    }
}
