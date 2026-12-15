package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class wl5 extends y1 {
    public final byte a;
    public final rl0 b;
    public final Serializable c;

    public wl5() {
        this.a = (byte) 1;
        this.b = new pp6();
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
                ((rv5) this.b).g = sb.toString();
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
                return (vl5) rl0Var;
            default:
                return (rv5) rl0Var;
        }
    }

    @Override
    public final void g(aw5 aw5Var) {
        switch (this.a) {
            case 0:
                aw5Var.a((String) this.c, (vl5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final cn2 h(js3 js3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (js3Var.g >= 4) {
                    return new cn2(-1, js3Var.c + 4, false);
                }
                if (!js3Var.h) {
                    return null;
                }
                return cn2.a(js3Var.e);
        }
    }

    public wl5(int i, String str) {
        this.a = (byte) 0;
        ?? pp6Var = new pp6();
        this.b = pp6Var;
        pp6Var.g = i;
        this.c = str;
    }
}
