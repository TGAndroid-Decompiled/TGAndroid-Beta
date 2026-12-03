package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;
public final class wj {
    public final xj a;
    public final long b;

    public wj(long j, xj xjVar) {
        this.a = xjVar;
        this.b = j;
    }

    public static wj h(long j, xj xjVar) {
        if (xjVar == null) {
            return null;
        }
        return new wj(j * 1000000000, xjVar);
    }

    public static wj i(String str, xj xjVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), xjVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static wj j(long j, xj xjVar) {
        if (xjVar == null) {
            return null;
        }
        return new wj(j, xjVar);
    }

    public static wj k(double d, xj xjVar) {
        xj xjVar2 = xj.b;
        if (xjVar == xjVar2) {
            return new wj((long) ((d / ah7.s1(ygc.t0).n4.k.i) * 1.0E9d), xjVar2).o(2);
        }
        xj xjVar3 = xj.a;
        if (xjVar == xjVar3) {
            return new wj((long) (((d * 100000.0d) / ah7.s1(ygc.t0).n4.B3.i) * 1.0E9d), xjVar3).o(0);
        }
        return h(0L, xjVar);
    }

    public static wj m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, xj.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, xj.b);
        }
        return null;
    }

    public static wj n(TL_stars.StarsAmount starsAmount) {
        wj m = m(starsAmount);
        if (m != null) {
            return m;
        }
        return j(0L, xj.a);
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
        StringBuilder sb = new StringBuilder(qf6.E(a(), ','));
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

    public final wj e(xj xjVar) {
        if (this.a == xjVar) {
            return this;
        }
        return k(f(), xjVar);
    }

    public final boolean equals(Object obj) {
        wj wjVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof wj) && (this == (wjVar = (wj) obj) || (this.a == wjVar.a && this.b == wjVar.b))) {
            return true;
        }
        return false;
    }

    public final double f() {
        xj xjVar = this.a;
        if (xjVar == xj.a) {
            return ((c() / 1000.0d) * ah7.s1(ygc.t0).n4.B3.i) / 100.0d;
        }
        if (xjVar == xj.b) {
            return c() * ah7.s1(ygc.t0).n4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        int i = ((this.b % 1000000000) > 0L ? 1 : ((this.b % 1000000000) == 0L ? 0 : -1));
        xj xjVar = this.a;
        if (i == 0) {
            int ordinal = xjVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    return qf6.H(' ', "TonCount", (int) a());
                }
                return "";
            }
            return qf6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = xjVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return qf6.a0(null, null, 2131743687, b());
        }
        return qf6.a0(null, null, 2131744754, b());
    }

    public final boolean l() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final wj o(int i) {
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

    public final wj p() {
        wj o = o(2);
        if (o.b == this.b) {
            return this;
        }
        long j = 1;
        for (int i = 0; i < 7; i++) {
            j *= 10;
        }
        return j(o.b + j, this.a);
    }

    public final TL_stars.StarsAmount q() {
        xj xjVar = xj.a;
        long j = this.b;
        xj xjVar2 = this.a;
        if (xjVar2 == xjVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        } else if (xjVar2 == xj.b) {
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            tL_starsTonAmount.amount = j;
            return tL_starsTonAmount;
        } else {
            return null;
        }
    }
}
