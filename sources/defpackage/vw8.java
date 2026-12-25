package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class vw8 implements fqa, za1 {
    public final String a;
    public final g45 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final jf6 i;
    public final jf6 j;
    public final jf6 k;

    public vw8(String str, g45 g45Var, int i) {
        this.a = str;
        this.b = g45Var;
        this.c = i;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = x94.a;
        this.i = hff.a(new y05(this) {
            public final vw8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                boolean z;
                boolean z2;
                int i4;
                byte b = r2;
                vw8 vw8Var = this.b;
                switch (b) {
                    case 0:
                        return vw8Var.b.a();
                    default:
                        fqa[] fqaVarArr = (fqa[]) vw8Var.j.getValue();
                        fqaVarArr.getClass();
                        int hashCode = (vw8Var.a().hashCode() * 31) + Arrays.hashCode(fqaVarArr);
                        int f = vw8Var.f();
                        int i5 = 1;
                        while (true) {
                            int i6 = 0;
                            if (f > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                int i7 = f - 1;
                                int i8 = i5 * 31;
                                String a = vw8Var.i(vw8Var.f() - f).a();
                                if (a != null) {
                                    i6 = a.hashCode();
                                }
                                i5 = i8 + i6;
                                f = i7;
                            } else {
                                int f2 = vw8Var.f();
                                int i9 = 1;
                                while (true) {
                                    if (f2 > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        int i10 = f2 - 1;
                                        int i11 = i9 * 31;
                                        xlf e = vw8Var.i(vw8Var.f() - f2).e();
                                        if (e != null) {
                                            i4 = e.hashCode();
                                        } else {
                                            i4 = 0;
                                        }
                                        i9 = i11 + i4;
                                        f2 = i10;
                                    } else {
                                        return Integer.valueOf((((hashCode * 31) + i5) * 31) + i9);
                                    }
                                }
                            }
                        }
                }
            }
        });
        this.j = hff.a(new uw8(this));
        this.k = hff.a(new y05(this) {
            public final vw8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                boolean z;
                boolean z2;
                int i4;
                byte b = r2;
                vw8 vw8Var = this.b;
                switch (b) {
                    case 0:
                        return vw8Var.b.a();
                    default:
                        fqa[] fqaVarArr = (fqa[]) vw8Var.j.getValue();
                        fqaVarArr.getClass();
                        int hashCode = (vw8Var.a().hashCode() * 31) + Arrays.hashCode(fqaVarArr);
                        int f = vw8Var.f();
                        int i5 = 1;
                        while (true) {
                            int i6 = 0;
                            if (f > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                int i7 = f - 1;
                                int i8 = i5 * 31;
                                String a = vw8Var.i(vw8Var.f() - f).a();
                                if (a != null) {
                                    i6 = a.hashCode();
                                }
                                i5 = i8 + i6;
                                f = i7;
                            } else {
                                int f2 = vw8Var.f();
                                int i9 = 1;
                                while (true) {
                                    if (f2 > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        int i10 = f2 - 1;
                                        int i11 = i9 * 31;
                                        xlf e = vw8Var.i(vw8Var.f() - f2).e();
                                        if (e != null) {
                                            i4 = e.hashCode();
                                        } else {
                                            i4 = 0;
                                        }
                                        i9 = i11 + i4;
                                        f2 = i10;
                                    } else {
                                        return Integer.valueOf((((hashCode * 31) + i5) * 31) + i9);
                                    }
                                }
                            }
                        }
                }
            }
        });
    }

    @Override
    public final String a() {
        return this.a;
    }

    @Override
    public final Set b() {
        return this.h.keySet();
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override
    public final xlf e() {
        return vwb.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof vw8) {
                fqa fqaVar = (fqa) obj;
                if (this.a.equals(fqaVar.a()) && Arrays.equals((fqa[]) this.j.getValue(), (fqa[]) ((vw8) obj).j.getValue())) {
                    int f = fqaVar.f();
                    byte b = this.c;
                    if (b == f) {
                        for (int i = 0; i < b; i++) {
                            if (n46.a(i(i).a(), fqaVar.i(i).a()) && n46.a(i(i).e(), fqaVar.i(i).e())) {
                            }
                        }
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final int f() {
        return this.c;
    }

    @Override
    public final String g(int i) {
        return this.e[i];
    }

    @Override
    public final List getAnnotations() {
        return w94.a;
    }

    @Override
    public final List h(int i) {
        List list = this.f[i];
        if (list == null) {
            return w94.a;
        }
        return list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override
    public final fqa i(int i) {
        return ((fa6[]) this.i.getValue())[i].d();
    }

    @Override
    public final boolean isInline() {
        return false;
    }

    public final void j(String str, boolean z) {
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                hashMap.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = hashMap;
        }
    }

    public final String toString() {
        return hq2.f(skf.a(0, this.c), ", ", this.a.concat("("), ")", new z1(this, (byte) 7), 24);
    }
}
