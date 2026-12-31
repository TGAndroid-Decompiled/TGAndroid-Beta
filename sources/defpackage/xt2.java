package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.Iterator;
public final class xt2 implements yu3 {
    public final byte a;
    public String b;

    public xt2(String str) {
        this.a = (byte) 2;
        str.getClass();
        this.b = str;
    }

    public static xt2 d(h48 h48Var) {
        String str;
        String str2;
        h48Var.O(2);
        int A = h48Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((h48Var.A() >> 3) & 31);
        if (i != 4 && i != 5 && i != 7 && i != 8) {
            if (i == 9) {
                str = "dvav";
            } else if (i == 10) {
                str = "dav1";
            } else {
                return null;
            }
        } else {
            str = "dvhe";
        }
        StringBuilder sb = new StringBuilder(str);
        String str3 = ".";
        if (i >= 10) {
            str2 = ".";
        } else {
            str2 = ".0";
        }
        sb.append(str2);
        sb.append(i);
        if (A2 < 10) {
            str3 = ".0";
        }
        sb.append(str3);
        sb.append(A2);
        return new xt2(sb.toString(), (byte) 1);
    }

    public static CharSequence e(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final int a(int i) {
        return -1;
    }

    @Override
    public final boolean b(int i) {
        return false;
    }

    public final void c(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(e(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(e(it.next()));
                }
            }
        } catch (IOException e) {
            xi7.j(e);
        }
    }

    @Override
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override
    public final int length() {
        return this.b.length();
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                return this.b;
            case 4:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }

    public xt2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
