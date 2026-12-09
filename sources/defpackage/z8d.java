package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class z8d implements ma4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final i1c b;
    public final zrf d;
    public final boolean e;
    public oa4 f;
    public int h;
    public final z58 c = new z58();
    public byte[] g = new byte[1024];

    public z8d(String str, i1c i1cVar, zrf zrfVar, boolean z) {
        this.a = str;
        this.b = i1cVar;
        this.d = zrfVar;
        this.e = z;
    }

    @Override
    public final int b(na4 na4Var, e31 e31Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((md3) na4Var).c;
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
        int read = ((md3) na4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        z58 z58Var = new z58(this.g);
        a9d.d(z58Var);
        String n2 = z58Var.n(StandardCharsets.UTF_8);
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
                            j3 = a9d.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = wkc.a;
                            j2 = wkc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw c68.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw c68.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = z58Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = z58Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (a9d.a.matcher(n3).matches()) {
                        do {
                            n = z58Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = y8d.a.matcher(n3);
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
                long c = a9d.c(group3);
                String str2 = wkc.a;
                long b = this.b.b(wkc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                jac g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                z58 z58Var2 = this.c;
                z58Var2.L(i6, bArr2);
                g.e(this.h, z58Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(na4 na4Var) {
        md3 md3Var = (md3) na4Var;
        md3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        z58 z58Var = this.c;
        z58Var.L(6, bArr);
        if (a9d.a(z58Var)) {
            return true;
        }
        md3Var.d(this.g, 6, 3, false);
        z58Var.L(9, this.g);
        return a9d.a(z58Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        if (this.e) {
            oa4Var = new hl4(oa4Var, this.d);
        }
        this.f = oa4Var;
        oa4Var.x0(new yd0(-9223372036854775807L));
    }

    public final jac g(long j2) {
        jac m0 = this.f.m0(0, 3);
        tr4 tr4Var = new tr4();
        tr4Var.s = gm7.n("text/vtt");
        tr4Var.d = this.a;
        tr4Var.x = j2;
        kwb.v(tr4Var, m0);
        this.f.A();
        return m0;
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
