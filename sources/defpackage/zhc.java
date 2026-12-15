package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class zhc extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public qmc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public qmc G;
    public Object H;
    public Object I;
    public boolean J;
    public View c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public boolean j;
    public int k;
    public lp2 l;
    public CharSequence m;
    public CharSequence n;
    public CharSequence o;
    public CharSequence p;
    public String[] q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public boolean x;
    public long y;
    public int z;

    public zhc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static zhc A(int i, CharSequence charSequence) {
        zhc zhcVar = new zhc(35);
        zhcVar.d = i;
        zhcVar.m = charSequence;
        return zhcVar;
    }

    public static zhc B(String str, CharSequence charSequence, int i) {
        zhc zhcVar = new zhc(41);
        zhcVar.d = i;
        zhcVar.m = charSequence;
        zhcVar.p = str;
        return zhcVar;
    }

    public static zhc C(int i, int i2, String str, String str2) {
        zhc zhcVar = new zhc(43);
        zhcVar.d = i;
        zhcVar.k = i2;
        zhcVar.m = str;
        zhcVar.n = str2;
        return zhcVar;
    }

    public static zhc D(int i, CharSequence charSequence) {
        zhc zhcVar = new zhc(7);
        zhcVar.d = i;
        zhcVar.m = charSequence;
        return zhcVar;
    }

    public static zhc E(CharSequence charSequence) {
        zhc zhcVar = new zhc(7);
        zhcVar.m = charSequence;
        return zhcVar;
    }

    public static zhc F(int i) {
        zhc zhcVar = new zhc(28);
        zhcVar.A = i;
        return zhcVar;
    }

    public static zhc G(int i, int i2) {
        zhc zhcVar = new zhc(28);
        zhcVar.d = i;
        zhcVar.A = i2;
        return zhcVar;
    }

    public static zhc H(int i, String str) {
        zhc zhcVar = new zhc(39);
        zhcVar.d = i;
        zhcVar.m = str;
        zhcVar.A = 1;
        return zhcVar;
    }

    public static yhc I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (yhc) longSparseArray.get(i);
    }

    public static zhc M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        yhc yhcVar = (yhc) M.get(cls);
        if (yhcVar != null) {
            return new zhc(yhcVar.a);
        }
        gfc.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static zhc b(String str) {
        zhc zhcVar = new zhc(1);
        zhcVar.m = str;
        return zhcVar;
    }

    public static zhc c(int i, int i2, String str) {
        zhc zhcVar = new zhc(3);
        zhcVar.d = i;
        zhcVar.k = i2;
        zhcVar.m = str;
        return zhcVar;
    }

    public static zhc d(int i, int i2, String str, String str2) {
        zhc zhcVar = new zhc(3);
        zhcVar.d = i;
        zhcVar.k = i2;
        zhcVar.m = str;
        zhcVar.o = str2;
        return zhcVar;
    }

    public static zhc e(int i, String str) {
        zhc zhcVar = new zhc(3);
        zhcVar.d = i;
        zhcVar.m = str;
        return zhcVar;
    }

    public static zhc f(String str, CharSequence charSequence, int i) {
        zhc zhcVar = new zhc(3);
        zhcVar.d = i;
        zhcVar.m = str;
        zhcVar.o = charSequence;
        return zhcVar;
    }

    public static zhc g(CharSequence charSequence) {
        zhc zhcVar = new zhc(7);
        zhcVar.m = charSequence;
        zhcVar.r = true;
        return zhcVar;
    }

    public static zhc h(int i, int i2, bbb bbbVar) {
        zhc zhcVar = new zhc(i + 18);
        zhcVar.A = i2;
        zhcVar.H = bbbVar;
        return zhcVar;
    }

    public static zhc i(int i, CharSequence charSequence) {
        zhc zhcVar = new zhc(4);
        zhcVar.d = i;
        zhcVar.m = charSequence;
        return zhcVar;
    }

    public static zhc j(int i, View view) {
        zhc zhcVar = new zhc(-1);
        zhcVar.d = i;
        zhcVar.c = view;
        zhcVar.A = -1;
        return zhcVar;
    }

    public static zhc k(View view) {
        zhc zhcVar = new zhc(-1);
        zhcVar.c = view;
        zhcVar.A = -1;
        return zhcVar;
    }

    public static zhc l(int i, View view) {
        zhc zhcVar = new zhc(-4);
        zhcVar.d = i;
        zhcVar.c = view;
        zhcVar.A = -1;
        return zhcVar;
    }

    public static zhc m(View view) {
        zhc zhcVar = new zhc(-4);
        zhcVar.c = view;
        zhcVar.A = -1;
        return zhcVar;
    }

    public static zhc n(View view, int i) {
        zhc zhcVar = new zhc(-4);
        zhcVar.c = view;
        zhcVar.A = i;
        return zhcVar;
    }

    public static zhc o(int i, String str, String str2) {
        zhc zhcVar = new zhc(40);
        zhcVar.d = i;
        zhcVar.m = str;
        zhcVar.p = str2;
        return zhcVar;
    }

    public static zhc p(int i) {
        zhc zhcVar = new zhc(34);
        zhcVar.A = i;
        return zhcVar;
    }

    public static zhc q(int i, int i2) {
        zhc zhcVar = new zhc(34);
        zhcVar.d = i;
        zhcVar.A = i2;
        return zhcVar;
    }

    public static zhc r(View view, boolean z) {
        zhc zhcVar = new zhc(-3);
        zhcVar.c = view;
        zhcVar.A = 0;
        zhcVar.z = z ? 1 : 0;
        return zhcVar;
    }

    public static zhc s(String str) {
        zhc zhcVar = new zhc(31);
        zhcVar.m = str;
        return zhcVar;
    }

    public static zhc t(String str, String str2, View.OnClickListener onClickListener) {
        zhc zhcVar = new zhc(31);
        zhcVar.m = str;
        zhcVar.n = str2;
        zhcVar.E = onClickListener;
        return zhcVar;
    }

    public static zhc u(int i, String str) {
        zhc zhcVar = new zhc(0);
        zhcVar.d = i;
        zhcVar.m = str;
        return zhcVar;
    }

    public static zhc v(String str) {
        zhc zhcVar = new zhc(0);
        zhcVar.m = str;
        return zhcVar;
    }

    public static zhc w(sk1 sk1Var) {
        zhc zhcVar = new zhc(24);
        zhcVar.H = sk1Var;
        return zhcVar;
    }

    public static zhc x(TLObject tLObject) {
        zhc zhcVar = new zhc(32);
        zhcVar.H = tLObject;
        return zhcVar;
    }

    public static zhc y(int i, CharSequence charSequence) {
        zhc zhcVar = new zhc(10);
        zhcVar.d = i;
        zhcVar.m = charSequence;
        return zhcVar;
    }

    public static zhc z(int i, String str, String str2) {
        zhc zhcVar = new zhc(44);
        zhcVar.d = i;
        zhcVar.m = str;
        zhcVar.o = str2;
        return zhcVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        yhc yhcVar;
        if (this.a >= 10000 && (hashMap = M) != null && (yhcVar = (yhc) hashMap.get(cls)) != null && yhcVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean K(defpackage.zhc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zhc.K(zhc):boolean");
    }

    public final boolean L(zhc zhcVar) {
        if (this.d == zhcVar.d && this.i == zhcVar.i && this.y == zhcVar.y && this.k == zhcVar.k && this.j == zhcVar.j && this.t == zhcVar.t && this.s == zhcVar.s && this.u == zhcVar.u && this.r == zhcVar.r && this.c == zhcVar.c && TextUtils.equals(this.m, zhcVar.m) && TextUtils.equals(this.n, zhcVar.n) && TextUtils.equals(this.o, zhcVar.o) && this.c == zhcVar.c && this.A == zhcVar.A && Math.abs(this.B - zhcVar.B) < 0.01f && this.C == zhcVar.C && this.l == zhcVar.l && Objects.equals(this.H, zhcVar.H) && Objects.equals(this.I, zhcVar.I)) {
            return true;
        }
        return false;
    }

    public final void N(boolean z) {
        this.e = z;
        if (this.a == 11) {
            this.a = 12;
        }
    }

    @Override
    public final boolean a(na naVar) {
        yhc I;
        if (this != naVar) {
            if (zhc.class == naVar.getClass()) {
                zhc zhcVar = (zhc) naVar;
                int i = this.a;
                if (i == zhcVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, zhcVar.m) && TextUtils.equals(this.n, zhcVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == zhcVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (I = I(i)) != null) {
                            return I.c(this, zhcVar);
                        }
                        return K(zhcVar);
                    } else if (this.d == zhcVar.d && TextUtils.equals(this.m, zhcVar.m) && this.e == zhcVar.e) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        yhc I;
        if (this != obj) {
            if (obj != null && zhc.class == obj.getClass()) {
                zhc zhcVar = (zhc) obj;
                int i = this.a;
                if (i == zhcVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == zhcVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, zhcVar.m);
                        } else {
                            if (i >= 10000 && (I = I(i)) != null) {
                                return I.e(this, zhcVar);
                            }
                            return L(zhcVar);
                        }
                    } else if (this.d == zhcVar.d) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
