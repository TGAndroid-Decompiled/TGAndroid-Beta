package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.TLObject;
public final class wk {
    public final xk a;
    public final long b;

    public wk(long j, xk xkVar) {
        this.a = xkVar;
        this.b = j;
    }

    public static wk h(long j, xk xkVar) {
        if (xkVar == null) {
            return null;
        }
        return new wk(j * 1000000000, xkVar);
    }

    public static wk i(String str, xk xkVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), xkVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static wk j(long j, xk xkVar) {
        if (xkVar == null) {
            return null;
        }
        return new wk(j, xkVar);
    }

    public static wk k(double d, xk xkVar) {
        xk xkVar2 = xk.b;
        if (xkVar == xkVar2) {
            return new wk((long) ((d / gg7.w1(zhf.w0).r4.k.i) * 1.0E9d), xkVar2).o(2);
        }
        xk xkVar3 = xk.a;
        if (xkVar == xkVar3) {
            return new wk((long) (((d * 100000.0d) / gg7.w1(zhf.w0).r4.J3.i) * 1.0E9d), xkVar3).o(0);
        }
        return h(0L, xkVar);
    }

    public static wk m(xxc xxcVar) {
        if (xxcVar instanceof yxc) {
            return j((xxcVar.amount * 1000000000) + xxcVar.nanos, xk.a);
        }
        if (xxcVar instanceof zxc) {
            return j(xxcVar.amount, xk.b);
        }
        return null;
    }

    public static wk n(xxc xxcVar) {
        wk m = m(xxcVar);
        if (m != null) {
            return m;
        }
        return j(0L, xk.a);
    }

    public final long a() {
        return this.b / 1000000000;
    }

    public final String b() {
        BigDecimal stripTrailingZeros;
        BigDecimal divide = new BigDecimal(this.b).divide(BigDecimal.valueOf(1000000000L), MathContext.UNLIMITED);
        if (divide.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = divide.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public final double c() {
        return this.b / 1.0E9d;
    }

    public final String d() {
        StringBuilder sb = new StringBuilder(rf6.E(a(), ','));
        long j = this.b % 1000000000;
        if (j == 0) {
            return sb.toString();
        }
        sb.append('.');
        String l = Long.toString(j);
        int length = 9 - l.length();
        for (int i = 0; i < length; i++) {
            sb.append('0');
        }
        int length2 = l.length();
        while (length2 > 0 && l.charAt(length2 - 1) == '0') {
            length2--;
        }
        sb.append((CharSequence) l, 0, length2);
        return sb.toString();
    }

    public final wk e(xk xkVar) {
        if (this.a == xkVar) {
            return this;
        }
        return k(f(), xkVar);
    }

    public final boolean equals(Object obj) {
        wk wkVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof wk) && (this == (wkVar = (wk) obj) || (this.a == wkVar.a && this.b == wkVar.b))) {
            return true;
        }
        return false;
    }

    public final double f() {
        xk xkVar = this.a;
        if (xkVar == xk.a) {
            return ((c() / 1000.0d) * gg7.w1(zhf.w0).r4.J3.i) / 100.0d;
        }
        if (xkVar == xk.b) {
            return c() * gg7.w1(zhf.w0).r4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        int i = ((this.b % 1000000000) > 0L ? 1 : ((this.b % 1000000000) == 0L ? 0 : -1));
        xk xkVar = this.a;
        if (i == 0) {
            int ordinal = xkVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    return rf6.H(' ', "TonCount", (int) a());
                }
                return "";
            }
            return rf6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = xkVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return rf6.a0(null, null, 2131743461, b());
        }
        return rf6.a0(null, null, 2131744531, b());
    }

    public final boolean l() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final wk o(int i) {
        long j = 9 - i;
        if (j <= 0) {
            return this;
        }
        long j2 = 1;
        for (int i2 = 0; i2 < j; i2++) {
            j2 *= 10;
        }
        return j((this.b / j2) * j2, this.a);
    }

    public final wk p() {
        wk o = o(2);
        if (o.b == this.b) {
            return this;
        }
        long j = 1;
        for (int i = 0; i < 7; i++) {
            j *= 10;
        }
        return j(o.b + j, this.a);
    }

    public final xxc q() {
        xk xkVar = xk.a;
        long j = this.b;
        xk xkVar2 = this.a;
        if (xkVar2 == xkVar) {
            ?? tLObject = new TLObject();
            tLObject.amount = j / 1000000000;
            tLObject.nanos = (int) (j % 1000000000);
            return tLObject;
        } else if (xkVar2 == xk.b) {
            ?? tLObject2 = new TLObject();
            tLObject2.amount = j;
            return tLObject2;
        } else {
            return null;
        }
    }
}
