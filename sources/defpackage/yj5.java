package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class yj5 extends y1 {
    public final byte a;
    public final ll0 b;
    public final Serializable c;

    public yj5() {
        this.a = (byte) 1;
        this.b = new pn6();
        this.c = new ArrayList();
    }

    @Override
    public final void a(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                ((ArrayList) this.c).add(charSequence);
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        int i;
        switch (this.a) {
            case 1:
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        CharSequence charSequence = (CharSequence) arrayList.get(size);
                        int length = charSequence.length();
                        int i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                char charAt = charSequence.charAt(i2);
                                if (charAt != ' ') {
                                    switch (charAt) {
                                    }
                                }
                                i2++;
                            } else {
                                i2 = -1;
                            }
                        }
                        if (i2 == -1) {
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                for (i = 0; i < size + 1; i++) {
                    sb.append((CharSequence) arrayList.get(i));
                    sb.append('\n');
                }
                ((tt5) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final ll0 e() {
        byte b = this.a;
        ll0 ll0Var = this.b;
        switch (b) {
            case 0:
                return (xj5) ll0Var;
            default:
                return (tt5) ll0Var;
        }
    }

    @Override
    public final void g(cu5 cu5Var) {
        switch (this.a) {
            case 0:
                cu5Var.a((String) this.c, (xj5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final lm2 h(tr3 tr3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (tr3Var.g >= 4) {
                    return new lm2(-1, tr3Var.c + 4, false);
                }
                if (!tr3Var.h) {
                    return null;
                }
                return lm2.a(tr3Var.e);
        }
    }

    public yj5(int i, String str) {
        this.a = (byte) 0;
        ?? pn6Var = new pn6();
        this.b = pn6Var;
        pn6Var.g = i;
        this.c = str;
    }
}
