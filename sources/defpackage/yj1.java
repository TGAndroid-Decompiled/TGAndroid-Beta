package defpackage;

import java.util.ArrayList;
public final class yj1 implements yx4 {
    public final jz2 a;
    public final int b;
    public final r21 c;
    public final byte d;
    public final Object e;

    public yj1(Object obj, jz2 jz2Var, int i, r21 r21Var, byte b) {
        this.d = b;
        this.a = jz2Var;
        this.b = i;
        this.c = r21Var;
        this.e = obj;
    }

    public final Object a(gr4 gr4Var, wy2 wy2Var) {
        Object b = pih.b(new wj1(gr4Var, this, null, (byte) 0), wy2Var);
        if (b == sz2.a) {
            return b;
        }
        return a8f.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        a64 a64Var = a64.a;
        jz2 jz2Var = this.a;
        if (jz2Var != a64Var) {
            arrayList.add("context=" + jz2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        r21 r21Var = r21.a;
        r21 r21Var2 = this.c;
        if (r21Var2 != r21Var) {
            arrayList.add("onBufferOverflow=" + r21Var2);
        }
        return getClass().getSimpleName() + '[' + nn2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override
    public final Object f(gr4 gr4Var, wy2 wy2Var) {
        Object a;
        jz2 a2;
        switch (this.d) {
            case 1:
                int i = this.b;
                sz2 sz2Var = sz2.a;
                a8f a8fVar = a8f.a;
                if (i == -3) {
                    jz2 context = wy2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    uo2 uo2Var = new uo2((byte) 2);
                    jz2 jz2Var = this.a;
                    if (!((Boolean) jz2Var.fold(bool, uo2Var)).booleanValue()) {
                        a2 = context.plus(jz2Var);
                    } else {
                        a2 = qhh.a(context, jz2Var, false);
                    }
                    if (vy5.a(a2, context)) {
                        a = ((fr4) this.e).f(gr4Var, wy2Var);
                        if (a != sz2Var) {
                            a = a8fVar;
                        }
                        if (a != sz2Var) {
                            return a8fVar;
                        }
                    } else {
                        fm5 fm5Var = fm5.b;
                        if (vy5.a(a2.get(fm5Var), context.get(fm5Var))) {
                            jz2 context2 = wy2Var.getContext();
                            if (!(gr4Var instanceof aia)) {
                                gr4Var = new rr4(gr4Var, context2);
                            }
                            a = gyg.a(a2, gr4Var, ojg.b(a2), new xj1(this, null, (byte) 1), wy2Var);
                            if (a != sz2Var) {
                                return a8fVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(gr4Var, wy2Var);
                if (a != sz2Var) {
                    return a8fVar;
                }
                return a;
            default:
                return a(gr4Var, wy2Var);
        }
    }

    @Override
    public final fr4 l(int i, r21 r21Var) {
        r21 r21Var2;
        jz2 jz2Var = this.a;
        jz2Var.getClass();
        r21 r21Var3 = r21.a;
        r21 r21Var4 = this.c;
        int i2 = this.b;
        if (r21Var != r21Var3) {
            r21Var2 = r21Var;
        } else {
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i = i2;
            }
            r21Var2 = r21Var4;
        }
        if (jz2Var.equals(jz2Var) && i == i2 && r21Var2 == r21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new yj1((ba3) obj, jz2Var, i, r21Var2, (byte) 0);
            default:
                return new yj1((fr4) obj, jz2Var, i, r21Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((ba3) obj) + "] -> " + b();
            default:
                return ((fr4) obj) + " -> " + b();
        }
    }
}
