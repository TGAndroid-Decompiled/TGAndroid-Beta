package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class ykc extends na {
    public static int K = 10000;
    public static LongSparseArray L;
    public static HashMap M;
    public int A;
    public float B;
    public long C;
    public cqc D;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public cqc G;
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
    public jp2 l;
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

    public ykc(int i) {
        super(i, false);
        this.g = true;
        this.v = -1;
        this.J = true;
    }

    public static ykc A(int i, CharSequence charSequence) {
        ykc ykcVar = new ykc(35);
        ykcVar.d = i;
        ykcVar.m = charSequence;
        return ykcVar;
    }

    public static ykc B(String str, CharSequence charSequence, int i) {
        ykc ykcVar = new ykc(41);
        ykcVar.d = i;
        ykcVar.m = charSequence;
        ykcVar.p = str;
        return ykcVar;
    }

    public static ykc C(int i, int i2, String str, String str2) {
        ykc ykcVar = new ykc(43);
        ykcVar.d = i;
        ykcVar.k = i2;
        ykcVar.m = str;
        ykcVar.n = str2;
        return ykcVar;
    }

    public static ykc D(int i, CharSequence charSequence) {
        ykc ykcVar = new ykc(7);
        ykcVar.d = i;
        ykcVar.m = charSequence;
        return ykcVar;
    }

    public static ykc E(CharSequence charSequence) {
        ykc ykcVar = new ykc(7);
        ykcVar.m = charSequence;
        return ykcVar;
    }

    public static ykc F(int i) {
        ykc ykcVar = new ykc(28);
        ykcVar.A = i;
        return ykcVar;
    }

    public static ykc G(int i, int i2) {
        ykc ykcVar = new ykc(28);
        ykcVar.d = i;
        ykcVar.A = i2;
        return ykcVar;
    }

    public static ykc H(int i, String str) {
        ykc ykcVar = new ykc(39);
        ykcVar.d = i;
        ykcVar.m = str;
        ykcVar.A = 1;
        return ykcVar;
    }

    public static xkc I(int i) {
        LongSparseArray longSparseArray = L;
        if (longSparseArray == null) {
            return null;
        }
        return (xkc) longSparseArray.get(i);
    }

    public static ykc M(Class cls) {
        if (M == null) {
            M = new HashMap();
        }
        if (L == null) {
            L = new LongSparseArray();
        }
        xkc xkcVar = (xkc) M.get(cls);
        if (xkcVar != null) {
            return new ykc(xkcVar.a);
        }
        xhc.f(cls, "UItemFactory was not setuped: ");
        return null;
    }

    public static ykc b(String str) {
        ykc ykcVar = new ykc(1);
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc c(int i, int i2, String str) {
        ykc ykcVar = new ykc(3);
        ykcVar.d = i;
        ykcVar.k = i2;
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc d(int i, int i2, String str, String str2) {
        ykc ykcVar = new ykc(3);
        ykcVar.d = i;
        ykcVar.k = i2;
        ykcVar.m = str;
        ykcVar.o = str2;
        return ykcVar;
    }

    public static ykc e(int i, String str) {
        ykc ykcVar = new ykc(3);
        ykcVar.d = i;
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc f(String str, CharSequence charSequence, int i) {
        ykc ykcVar = new ykc(3);
        ykcVar.d = i;
        ykcVar.m = str;
        ykcVar.o = charSequence;
        return ykcVar;
    }

    public static ykc g(CharSequence charSequence) {
        ykc ykcVar = new ykc(7);
        ykcVar.m = charSequence;
        ykcVar.r = true;
        return ykcVar;
    }

    public static ykc h(int i, int i2, bdb bdbVar) {
        ykc ykcVar = new ykc(i + 18);
        ykcVar.A = i2;
        ykcVar.H = bdbVar;
        return ykcVar;
    }

    public static ykc i(int i, CharSequence charSequence) {
        ykc ykcVar = new ykc(4);
        ykcVar.d = i;
        ykcVar.m = charSequence;
        return ykcVar;
    }

    public static ykc j(int i, View view) {
        ykc ykcVar = new ykc(-1);
        ykcVar.d = i;
        ykcVar.c = view;
        ykcVar.A = -1;
        return ykcVar;
    }

    public static ykc k(View view) {
        ykc ykcVar = new ykc(-1);
        ykcVar.c = view;
        ykcVar.A = -1;
        return ykcVar;
    }

    public static ykc l(int i, View view) {
        ykc ykcVar = new ykc(-4);
        ykcVar.d = i;
        ykcVar.c = view;
        ykcVar.A = -1;
        return ykcVar;
    }

    public static ykc m(View view) {
        ykc ykcVar = new ykc(-4);
        ykcVar.c = view;
        ykcVar.A = -1;
        return ykcVar;
    }

    public static ykc n(View view, int i) {
        ykc ykcVar = new ykc(-4);
        ykcVar.c = view;
        ykcVar.A = i;
        return ykcVar;
    }

    public static ykc o(int i, String str, String str2) {
        ykc ykcVar = new ykc(40);
        ykcVar.d = i;
        ykcVar.m = str;
        ykcVar.p = str2;
        return ykcVar;
    }

    public static ykc p(int i) {
        ykc ykcVar = new ykc(34);
        ykcVar.A = i;
        return ykcVar;
    }

    public static ykc q(int i, int i2) {
        ykc ykcVar = new ykc(34);
        ykcVar.d = i;
        ykcVar.A = i2;
        return ykcVar;
    }

    public static ykc r(View view, boolean z) {
        ykc ykcVar = new ykc(-3);
        ykcVar.c = view;
        ykcVar.A = 0;
        ykcVar.z = z ? 1 : 0;
        return ykcVar;
    }

    public static ykc s(String str) {
        ykc ykcVar = new ykc(31);
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc t(String str, String str2, View.OnClickListener onClickListener) {
        ykc ykcVar = new ykc(31);
        ykcVar.m = str;
        ykcVar.n = str2;
        ykcVar.E = onClickListener;
        return ykcVar;
    }

    public static ykc u(int i, String str) {
        ykc ykcVar = new ykc(0);
        ykcVar.d = i;
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc v(String str) {
        ykc ykcVar = new ykc(0);
        ykcVar.m = str;
        return ykcVar;
    }

    public static ykc w(pk1 pk1Var) {
        ykc ykcVar = new ykc(24);
        ykcVar.H = pk1Var;
        return ykcVar;
    }

    public static ykc x(TLObject tLObject) {
        ykc ykcVar = new ykc(32);
        ykcVar.H = tLObject;
        return ykcVar;
    }

    public static ykc y(int i, CharSequence charSequence) {
        ykc ykcVar = new ykc(10);
        ykcVar.d = i;
        ykcVar.m = charSequence;
        return ykcVar;
    }

    public static ykc z(int i, String str, String str2) {
        ykc ykcVar = new ykc(44);
        ykcVar.d = i;
        ykcVar.m = str;
        ykcVar.o = str2;
        return ykcVar;
    }

    public final boolean J(Class cls) {
        HashMap hashMap;
        xkc xkcVar;
        if (this.a >= 10000 && (hashMap = M) != null && (xkcVar = (xkc) hashMap.get(cls)) != null && xkcVar.a == this.a) {
            return true;
        }
        return false;
    }

    public final boolean K(defpackage.ykc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ykc.K(ykc):boolean");
    }

    public final boolean L(ykc ykcVar) {
        if (this.d == ykcVar.d && this.i == ykcVar.i && this.y == ykcVar.y && this.k == ykcVar.k && this.j == ykcVar.j && this.t == ykcVar.t && this.s == ykcVar.s && this.u == ykcVar.u && this.r == ykcVar.r && this.c == ykcVar.c && TextUtils.equals(this.m, ykcVar.m) && TextUtils.equals(this.n, ykcVar.n) && TextUtils.equals(this.o, ykcVar.o) && this.c == ykcVar.c && this.A == ykcVar.A && Math.abs(this.B - ykcVar.B) < 0.01f && this.C == ykcVar.C && this.l == ykcVar.l && Objects.equals(this.H, ykcVar.H) && Objects.equals(this.I, ykcVar.I)) {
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
        xkc I;
        if (this != naVar) {
            if (ykc.class == naVar.getClass()) {
                ykc ykcVar = (ykc) naVar;
                int i = this.a;
                if (i == ykcVar.a) {
                    if (i == 31) {
                        if (TextUtils.equals(this.m, ykcVar.m) && TextUtils.equals(this.n, ykcVar.n)) {
                            return true;
                        }
                        return false;
                    } else if (i == 28) {
                        if (this.A == ykcVar.A) {
                            return true;
                        }
                        return false;
                    } else if (i != 35 && i != 37) {
                        if (i >= 10000 && (I = I(i)) != null) {
                            return I.c(this, ykcVar);
                        }
                        return K(ykcVar);
                    } else if (this.d == ykcVar.d && TextUtils.equals(this.m, ykcVar.m) && this.e == ykcVar.e) {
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
        xkc I;
        if (this != obj) {
            if (obj != null && ykc.class == obj.getClass()) {
                ykc ykcVar = (ykc) obj;
                int i = this.a;
                if (i == ykcVar.a) {
                    if (i != 36 && i != 35) {
                        if (i == 28) {
                            if (this.d == ykcVar.d) {
                                return true;
                            }
                            return false;
                        } else if (i == 31) {
                            return TextUtils.equals(this.m, ykcVar.m);
                        } else {
                            if (i >= 10000 && (I = I(i)) != null) {
                                return I.e(this, ykcVar);
                            }
                            return L(ykcVar);
                        }
                    } else if (this.d == ykcVar.d) {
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
