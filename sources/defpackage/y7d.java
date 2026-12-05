package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class y7d implements ea4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final h0c b;
    public final arf d;
    public final boolean e;
    public ga4 f;
    public int h;
    public final l48 c = new l48();
    public byte[] g = new byte[1024];

    public y7d(String str, h0c h0cVar, arf arfVar, boolean z) {
        this.a = str;
        this.b = h0cVar;
        this.d = arfVar;
        this.e = z;
    }

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((bd3) fa4Var).c;
        int i3 = this.h;
        byte[] bArr = this.g;
        if (i3 == bArr.length) {
            if (i2 != -1) {
                length = i2;
            } else {
                length = bArr.length;
            }
            bArr = Arrays.copyOf(bArr, (length * 3) / 2);
            this.g = bArr;
        }
        int i4 = this.h;
        int read = ((bd3) fa4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        l48 l48Var = new l48(this.g);
        z7d.d(l48Var);
        String n2 = l48Var.n(StandardCharsets.UTF_8);
        long j2 = 0;
        long j3 = 0;
        while (true) {
            Matcher matcher = null;
            if (!TextUtils.isEmpty(n2)) {
                if (n2.startsWith("X-TIMESTAMP-MAP")) {
                    Matcher matcher2 = i.matcher(n2);
                    if (matcher2.find()) {
                        Matcher matcher3 = j.matcher(n2);
                        if (matcher3.find()) {
                            String group = matcher2.group(1);
                            group.getClass();
                            j3 = z7d.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = wjc.a;
                            j2 = wjc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw o48.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw o48.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = l48Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = l48Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (z7d.a.matcher(n3).matches()) {
                        do {
                            n = l48Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = x7d.a.matcher(n3);
                        if (matcher4.matches()) {
                            matcher = matcher4;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    g(0L);
                    return -1;
                }
                String group3 = matcher.group(1);
                group3.getClass();
                long c = z7d.c(group3);
                String str2 = wjc.a;
                long b = this.b.b(wjc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                j9c g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                l48 l48Var2 = this.c;
                l48Var2.L(i6, bArr2);
                g.e(this.h, l48Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var = (bd3) fa4Var;
        bd3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        l48 l48Var = this.c;
        l48Var.L(6, bArr);
        if (z7d.a(l48Var)) {
            return true;
        }
        bd3Var.d(this.g, 6, 3, false);
        l48Var.L(9, this.g);
        return z7d.a(l48Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        if (this.e) {
            ga4Var = new bl4(ga4Var, this.d);
        }
        this.f = ga4Var;
        ga4Var.m0(new od0(-9223372036854775807L));
    }

    public final j9c g(long j2) {
        j9c e0 = this.f.e0(0, 3);
        lr4 lr4Var = new lr4();
        lr4Var.s = uk7.n("text/vtt");
        lr4Var.d = this.a;
        lr4Var.x = j2;
        wub.w(lr4Var, e0);
        this.f.B();
        return e0;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
