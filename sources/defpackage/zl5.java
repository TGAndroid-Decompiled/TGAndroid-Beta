package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class zl5 extends y1 {
    public final byte a;
    public final rl0 b;
    public final Serializable c;

    public zl5() {
        this.a = (byte) 1;
        this.b = new sp6();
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
                ((uv5) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final rl0 e() {
        byte b = this.a;
        rl0 rl0Var = this.b;
        switch (b) {
            case 0:
                return (yl5) rl0Var;
            default:
                return (uv5) rl0Var;
        }
    }

    @Override
    public final void g(dw5 dw5Var) {
        switch (this.a) {
            case 0:
                dw5Var.a((String) this.c, (yl5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final cn2 h(ms3 ms3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (ms3Var.g >= 4) {
                    return new cn2(-1, ms3Var.c + 4, false);
                }
                if (!ms3Var.h) {
                    return null;
                }
                return cn2.a(ms3Var.e);
        }
    }

    public zl5(int i, String str) {
        this.a = (byte) 0;
        ?? sp6Var = new sp6();
        this.b = sp6Var;
        sp6Var.g = i;
        this.c = str;
    }
}
