package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class zra extends bh9 {
    public final Context c;
    public final n3a d;
    public boolean h;
    public kqa s;
    public final nsa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final l8a n = new l8a(this, (byte) 25);
    public final uh9 r = new uh9();
    public final n16 w = new n16(new t30(this, (byte) 7));
    public final HashSet x = new HashSet();

    public zra(nsa nsaVar, Context context) {
        this.y = nsaVar;
        this.c = context;
        n3a J1 = nsaVar.k1.getMessagesController().J1();
        this.d = J1;
        if (nsaVar.l0()) {
            J1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        m3a m3aVar;
        boolean z;
        int i;
        if (view instanceof yi3) {
            yi3 yi3Var = (yi3) view;
            long dialogId = yi3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((m3a) arrayList.get(i3)).a == dialogId) {
                        m3aVar = (m3a) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    m3aVar = null;
                    break;
                }
            }
            if (m3aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(m3aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = m3aVar.a;
            nsa nsaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && nsaVar.r1) {
                    nsaVar.s1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !nsaVar.r1) {
                    nsaVar.s1(true);
                    r7 r7Var = nsaVar.l0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = nsaVar.k0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            nsaVar.q1(hashSet.size(), true);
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
                        m3a m3aVar2 = (m3a) arrayList.get(i4);
                        if (m3aVar2.a == longValue) {
                            if (m3aVar2.b) {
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
            r7 r7Var3 = nsaVar.m0;
            if (r7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                r7Var3.setVisibility(i);
            }
            r7 r7Var4 = nsaVar.n0;
            if (r7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                r7Var4.setVisibility(i2);
            }
            yi3Var.c0(hashSet.contains(Long.valueOf(m3aVar.a)), true);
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
                return ((m3a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        View view = ci9Var.a;
        if (!(view instanceof yi3)) {
            return;
        }
        yi3 yi3Var = (yi3) view;
        ArrayList arrayList = this.f;
        m3a m3aVar = (m3a) arrayList.get(i);
        yi3Var.d0(m3aVar.a, m3aVar.d, m3aVar.c(), false, false);
        boolean z = true;
        yi3Var.v0 = true;
        yi3Var.c0(this.x.contains(Long.valueOf(m3aVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        yi3Var.w2 = z;
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.y;
        int currentAccount = nsaVar.k1.getCurrentAccount();
        ule uleVar = nsaVar.u1;
        yra yraVar = new yra(this, this.c, currentAccount, uleVar);
        yraVar.setDialogCellDelegate(nsaVar);
        yraVar.u0 = true;
        ane.h(yle.X5, uleVar, yraVar);
        return new ci9(yraVar);
    }
}
