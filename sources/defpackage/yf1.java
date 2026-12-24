package defpackage;

import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
public final class yf1 implements uz3 {
    public static final yf1 c = new yf1(new int[]{1, 2});
    public final byte a = 1;
    public final int[] b;

    public yf1(String str, Charset charset) {
        int i;
        int i2;
        tz3 tz3Var = new tz3(str, charset);
        CharsetEncoder[] charsetEncoderArr = tz3Var.a;
        int i3 = 0;
        int i4 = -1;
        if (charsetEncoderArr.length == 1) {
            this.b = new int[str.length()];
            while (i3 < this.b.length) {
                char charAt = str.charAt(i3);
                int[] iArr = this.b;
                if (charAt == 65535) {
                    charAt = 1000;
                }
                iArr[i3] = charAt;
                i3++;
            }
            return;
        }
        int length = str.length();
        au7[][] au7VarArr = (au7[][]) Array.newInstance(au7.class, length + 1, charsetEncoderArr.length);
        c(str, tz3Var, au7VarArr, 0, null);
        for (int i5 = 1; i5 <= length; i5++) {
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                au7 au7Var = au7VarArr[i5][i6];
                if (au7Var != null && i5 < length) {
                    c(str, tz3Var, au7VarArr, i5, au7Var);
                }
            }
            for (int i7 = 0; i7 < charsetEncoderArr.length; i7++) {
                au7VarArr[i5 - 1][i7] = null;
            }
        }
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < charsetEncoderArr.length; i9++) {
            au7 au7Var2 = au7VarArr[length][i9];
            if (au7Var2 != null && (i2 = au7Var2.d) < i8) {
                i4 = i9;
                i8 = i2;
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList();
            au7 au7Var3 = au7VarArr[length][i4];
            while (au7Var3 != null) {
                au7 au7Var4 = au7Var3.c;
                int i10 = au7Var3.b;
                char c2 = au7Var3.a;
                if (c2 == 1000) {
                    arrayList.add(0, 1000);
                } else {
                    byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i10].charset());
                    for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                        arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                    }
                }
                if (au7Var4 == null) {
                    i = 0;
                } else {
                    i = au7Var4.b;
                }
                if (i != i10) {
                    arrayList.add(0, Integer.valueOf(pn1.a(charsetEncoderArr[i10].charset()).a[0] + 256));
                }
                au7Var3 = au7Var4;
            }
            int size = arrayList.size();
            int[] iArr2 = new int[size];
            while (i3 < size) {
                iArr2[i3] = ((Integer) arrayList.get(i3)).intValue();
                i3++;
            }
            this.b = iArr2;
            return;
        }
        w5c.h(yz6.m("Failed to encode \"", str, "\""));
        throw null;
    }

    public static void c(String str, tz3 tz3Var, au7[][] au7VarArr, int i, au7 au7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = tz3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = tz3Var.b;
        if (i2 >= 0 && (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            length = i2 + 1;
        } else {
            i2 = 0;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                au7 au7Var2 = new au7(charAt, tz3Var, i2, au7Var);
                au7[] au7VarArr2 = au7VarArr[i + 1];
                au7 au7Var3 = au7VarArr2[i2];
                if (au7Var3 == null || au7Var3.d > au7Var2.d) {
                    au7VarArr2[i2] = au7Var2;
                }
            }
            i2++;
        }
    }

    @Override
    public final int a(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                if (b(i)) {
                    return iArr[i] - 256;
                }
                wo6.j(rl4.p(i, "value at ", " is not an ECI but a character"));
                return 0;
            }
        }
        hv3.e(String.valueOf(i));
        return 0;
    }

    @Override
    public final boolean b(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 > 255 && i2 <= 999) {
                    return true;
                }
                return false;
            }
        }
        hv3.e(String.valueOf(i));
        return false;
    }

    @Override
    public final char charAt(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                if (!b(i)) {
                    if (i >= 0 && i < iArr.length) {
                        int i2 = iArr[i];
                        if (i2 == 1000) {
                            return (char) 65535;
                        }
                        return (char) i2;
                    }
                    hv3.e(String.valueOf(i));
                    return (char) 0;
                }
                wo6.j(rl4.p(i, "value at ", " is not a character but an ECI"));
                return (char) 0;
            }
        }
        hv3.e(String.valueOf(i));
        return (char) 0;
    }

    public final void d(CarIcon carIcon) {
        if (carIcon != null && carIcon.getType() == 1) {
            IconCompat icon = carIcon.getIcon();
            if (icon != null) {
                int i = icon.i();
                for (int i2 : this.b) {
                    if (i == i2) {
                        if (i == 4 && !"content".equalsIgnoreCase(icon.j().getScheme())) {
                            wo6.i(icon, "Unsupported URI scheme for: ");
                            return;
                        }
                        return;
                    }
                }
                wo6.j(dg9.m(i, "Custom icon type is not allowed: "));
                return;
            }
            w5c.h("Custom icon does not have a backing IconCompat");
        }
    }

    @Override
    public final int length() {
        return this.b.length;
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= this.b.length) {
            StringBuilder sb = new StringBuilder();
            while (i < i2) {
                if (!b(i)) {
                    sb.append(charAt(i));
                    i++;
                } else {
                    wo6.j(rl4.p(i, "value at ", " is not a character but an ECI"));
                    return null;
                }
            }
            return sb;
        }
        hv3.e(String.valueOf(i));
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < this.b.length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (b(i)) {
                        sb.append("ECI(");
                        sb.append(a(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public yf1(int[] iArr) {
        this.b = iArr;
    }
}
