package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class x8g implements w94 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final yze b;
    public final jri d;
    public final boolean e;
    public y94 f;
    public int h;
    public final h48 c = new h48();
    public byte[] g = new byte[1024];

    public x8g(String str, yze yzeVar, jri jriVar, boolean z) {
        this.a = str;
        this.b = yzeVar;
        this.d = jriVar;
        this.e = z;
    }

    @Override
    public final int b(x94 x94Var, d31 d31Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((ec3) x94Var).c;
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
        int read = ((ec3) x94Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        h48 h48Var = new h48(this.g);
        y8g.d(h48Var);
        String n2 = h48Var.n(StandardCharsets.UTF_8);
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
                            j3 = y8g.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = pjf.a;
                            j2 = pjf.g0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw k48.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw k48.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = h48Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = h48Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (y8g.a.matcher(n3).matches()) {
                        do {
                            n = h48Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = w8g.a.matcher(n3);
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
                long c = y8g.c(group3);
                String str2 = pjf.a;
                long b = this.b.b(pjf.g0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                m8f g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                h48 h48Var2 = this.c;
                h48Var2.L(i6, bArr2);
                g.e(this.h, h48Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(x94 x94Var) {
        ec3 ec3Var = (ec3) x94Var;
        ec3Var.f(this.g, 0, 6, false);
        byte[] bArr = this.g;
        h48 h48Var = this.c;
        h48Var.L(6, bArr);
        if (y8g.a(h48Var)) {
            return true;
        }
        ec3Var.f(this.g, 6, 3, false);
        h48Var.L(9, this.g);
        return y8g.a(h48Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        if (this.e) {
            y94Var = new gk4(y94Var, this.d);
        }
        this.f = y94Var;
        y94Var.S1(new ke0(-9223372036854775807L));
    }

    public final m8f g(long j2) {
        m8f D1 = this.f.D1(0, 3);
        pq4 pq4Var = new pq4();
        pq4Var.s = rj7.n("text/vtt");
        pq4Var.d = this.a;
        pq4Var.x = j2;
        loa.t(pq4Var, D1);
        this.f.O0();
        return D1;
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
