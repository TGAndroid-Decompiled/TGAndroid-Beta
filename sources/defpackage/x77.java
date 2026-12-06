package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class x77 extends ct2 {
    public static final tx6 s;
    public final uh0[] k;
    public final ArrayList l;
    public final uzb[] m;
    public final ArrayList n;
    public final ol7 o;
    public int p;
    public long[][] q;
    public rm2 r;

    static {
        gx6 gx6Var = new gx6();
        gx6Var.a = "MergingMediaSource";
        s = gx6Var.a();
    }

    public x77(uh0... uh0VarArr) {
        ol7 ol7Var = new ol7((byte) 17);
        this.k = uh0VarArr;
        this.o = ol7Var;
        this.n = new ArrayList(Arrays.asList(uh0VarArr));
        this.p = -1;
        this.l = new ArrayList(uh0VarArr.length);
        for (int i = 0; i < uh0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new uzb[uh0VarArr.length];
        this.q = new long[0];
        z4e.b(8, "expectedKeys");
        z4e.b(2, "expectedValuesPerKey");
        gr2 c = gr2.c(8);
        ?? obj = new Object();
        z4e.b(2, "expectedValuesPerKey");
        new yn7(c).h = obj;
    }

    @Override
    public final boolean a(tx6 tx6Var) {
        uh0[] uh0VarArr = this.k;
        if (uh0VarArr.length <= 0 || !uh0VarArr[0].a(tx6Var)) {
            return false;
        }
        return true;
    }

    @Override
    public final ly6 c(j47 j47Var, f27 f27Var, long j) {
        uh0[] uh0VarArr = this.k;
        int length = uh0VarArr.length;
        ly6[] ly6VarArr = new ly6[length];
        uzb[] uzbVarArr = this.m;
        int b = uzbVarArr[0].b(j47Var.a);
        for (int i = 0; i < length; i++) {
            j47 a = j47Var.a(uzbVarArr[i].l(b));
            ly6VarArr[i] = uh0VarArr[i].c(a, f27Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new w77(a, ly6VarArr[i]));
        }
        return new v77(this.o, this.q[b], ly6VarArr);
    }

    @Override
    public final tx6 i() {
        uh0[] uh0VarArr = this.k;
        if (uh0VarArr.length > 0) {
            return uh0VarArr[0].i();
        }
        return s;
    }

    @Override
    public final void k() {
        rm2 rm2Var = this.r;
        if (rm2Var == null) {
            super.k();
            return;
        }
        throw rm2Var;
    }

    @Override
    public final void m(nac nacVar) {
        this.j = dkc.q(null);
        int i = 0;
        while (true) {
            uh0[] uh0VarArr = this.k;
            if (i < uh0VarArr.length) {
                y(Integer.valueOf(i), uh0VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(ly6 ly6Var) {
        ly6 ly6Var2;
        ly6 ly6Var3;
        v77 v77Var = (v77) ly6Var;
        int i = 0;
        while (true) {
            uh0[] uh0VarArr = this.k;
            if (i < uh0VarArr.length) {
                List list = (List) this.l.get(i);
                boolean[] zArr = v77Var.b;
                ly6[] ly6VarArr = v77Var.a;
                if (zArr[i]) {
                    ly6Var2 = ((lzb) ly6VarArr[i]).a;
                } else {
                    ly6Var2 = ly6VarArr[i];
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    } else if (((w77) list.get(i2)).b.equals(ly6Var2)) {
                        list.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                uh0 uh0Var = uh0VarArr[i];
                if (v77Var.b[i]) {
                    ly6Var3 = ((lzb) ly6VarArr[i]).a;
                } else {
                    ly6Var3 = ly6VarArr[i];
                }
                uh0Var.o(ly6Var3);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override
    public final void t(tx6 tx6Var) {
        this.k[0].t(tx6Var);
    }

    @Override
    public final j47 u(Integer num, j47 j47Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((w77) list.get(i)).a.equals(j47Var)) {
                return ((w77) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override
    public final void x(Integer num, uh0 uh0Var, uzb uzbVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = uzbVar.h();
                this.p = i;
            } else {
                int h = uzbVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new IOException();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            uzb[] uzbVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance(Long.TYPE, i, uzbVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(uh0Var);
            uzbVarArr[num.intValue()] = uzbVar;
            if (arrayList.isEmpty()) {
                n(uzbVarArr[0]);
            }
        }
    }
}
