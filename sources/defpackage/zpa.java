package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class zpa extends be9 {
    public final Context c;
    public final p0a d;
    public boolean h;
    public tna s;
    public final oqa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final kna n = new kna(this, (byte) 4);
    public final we9 r = new we9();
    public final yy5 w = new yy5(new v20(this, (byte) 7));
    public final HashSet x = new HashSet();

    public zpa(oqa oqaVar, Context context) {
        this.y = oqaVar;
        this.c = context;
        p0a F1 = oqaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (oqaVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        o0a o0aVar;
        boolean z;
        int i;
        if (view instanceof sh3) {
            sh3 sh3Var = (sh3) view;
            long dialogId = sh3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((o0a) arrayList.get(i3)).a == dialogId) {
                        o0aVar = (o0a) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    o0aVar = null;
                    break;
                }
            }
            if (o0aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(o0aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = o0aVar.a;
            oqa oqaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && oqaVar.F1) {
                    oqaVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !oqaVar.F1) {
                    oqaVar.p1(true);
                    t7 t7Var = oqaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = oqaVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            oqaVar.n1(hashSet.size(), true);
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
                        o0a o0aVar2 = (o0a) arrayList.get(i4);
                        if (o0aVar2.a == longValue) {
                            if (o0aVar2.b) {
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
            t7 t7Var3 = oqaVar.y0;
            if (t7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                t7Var3.setVisibility(i);
            }
            t7 t7Var4 = oqaVar.z0;
            if (t7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                t7Var4.setVisibility(i2);
            }
            sh3Var.d0(hashSet.contains(Long.valueOf(o0aVar.a)), true);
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
                return ((o0a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        View view = ef9Var.a;
        if (!(view instanceof sh3)) {
            return;
        }
        sh3 sh3Var = (sh3) view;
        ArrayList arrayList = this.f;
        o0a o0aVar = (o0a) arrayList.get(i);
        sh3Var.e0(o0aVar.a, o0aVar.d, o0aVar.c(), false, false);
        boolean z = true;
        sh3Var.s0 = true;
        sh3Var.d0(this.x.contains(Long.valueOf(o0aVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        sh3Var.s2 = z;
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        oqa oqaVar = this.y;
        int currentAccount = oqaVar.y1.getCurrentAccount();
        nvb nvbVar = oqaVar.I1;
        ypa ypaVar = new ypa(this, this.c, currentAccount, nvbVar);
        ypaVar.setDialogCellDelegate(oqaVar);
        ypaVar.r0 = true;
        qwb.h(svb.d6, nvbVar, ypaVar);
        return new ef9(ypaVar);
    }
}
