package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class xza extends an9 {
    public final Context c;
    public final caa d;
    public boolean h;
    public txa s;
    public final m0b y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final cla n = new cla(this, (byte) 16);
    public final un9 r = new un9();
    public final e66 w = new e66(new j30(this, (byte) 7));
    public final HashSet x = new HashSet();

    public xza(m0b m0bVar, Context context) {
        this.y = m0bVar;
        this.c = context;
        caa F1 = m0bVar.i1.getMessagesController().F1();
        this.d = F1;
        if (m0bVar.j0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        baa baaVar;
        boolean z;
        int i;
        if (view instanceof yk3) {
            yk3 yk3Var = (yk3) view;
            long dialogId = yk3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((baa) arrayList.get(i3)).a == dialogId) {
                        baaVar = (baa) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    baaVar = null;
                    break;
                }
            }
            if (baaVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(baaVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = baaVar.a;
            m0b m0bVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && m0bVar.p1) {
                    m0bVar.q1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !m0bVar.p1) {
                    m0bVar.q1(true);
                    t7 t7Var = m0bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = m0bVar.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            m0bVar.o1(hashSet.size(), true);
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
                        baa baaVar2 = (baa) arrayList.get(i4);
                        if (baaVar2.a == longValue) {
                            if (baaVar2.b) {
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
            t7 t7Var3 = m0bVar.m0;
            if (t7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                t7Var3.setVisibility(i);
            }
            t7 t7Var4 = m0bVar.n0;
            if (t7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                t7Var4.setVisibility(i2);
            }
            yk3Var.b0(hashSet.contains(Long.valueOf(baaVar.a)), true);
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
                return ((baa) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        View view = co9Var.a;
        if (!(view instanceof yk3)) {
            return;
        }
        yk3 yk3Var = (yk3) view;
        ArrayList arrayList = this.f;
        baa baaVar = (baa) arrayList.get(i);
        yk3Var.c0(baaVar.a, baaVar.d, baaVar.c(), false, false);
        boolean z = true;
        yk3Var.v0 = true;
        yk3Var.b0(this.x.contains(Long.valueOf(baaVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        yk3Var.v2 = z;
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        m0b m0bVar = this.y;
        int currentAccount = m0bVar.i1.getCurrentAccount();
        f6c f6cVar = m0bVar.s1;
        wza wzaVar = new wza(this, this.c, currentAccount, f6cVar);
        wzaVar.setDialogCellDelegate(m0bVar);
        wzaVar.u0 = true;
        m7c.h(j6c.X5, f6cVar, wzaVar);
        return new co9(wzaVar);
    }
}
