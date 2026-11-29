package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class z2d implements h94 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final wvb b;
    public final dmf d;
    public final boolean e;
    public j94 f;
    public int h;
    public final n08 c = new n08();
    public byte[] g = new byte[1024];

    public z2d(String str, wvb wvbVar, dmf dmfVar, boolean z) {
        this.a = str;
        this.b = wvbVar;
        this.d = dmfVar;
        this.e = z;
    }

    @Override
    public final int b(i94 i94Var, v21 v21Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((kc3) i94Var).c;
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
        int read = ((kc3) i94Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        n08 n08Var = new n08(this.g);
        a3d.d(n08Var);
        String n2 = n08Var.n(StandardCharsets.UTF_8);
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
                            j3 = a3d.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = ifc.a;
                            j2 = ifc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw q08.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw q08.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = n08Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = n08Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (a3d.a.matcher(n3).matches()) {
                        do {
                            n = n08Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = y2d.a.matcher(n3);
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
                long c = a3d.c(group3);
                String str2 = ifc.a;
                long b = this.b.b(ifc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                y4c g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                n08 n08Var2 = this.c;
                n08Var2.L(i6, bArr2);
                g.e(this.h, n08Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(i94 i94Var) {
        kc3 kc3Var = (kc3) i94Var;
        kc3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        n08 n08Var = this.c;
        n08Var.L(6, bArr);
        if (a3d.a(n08Var)) {
            return true;
        }
        kc3Var.d(this.g, 6, 3, false);
        n08Var.L(9, this.g);
        return a3d.a(n08Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        if (this.e) {
            j94Var = new bj4(j94Var, this.d);
        }
        this.f = j94Var;
        j94Var.m0(new qd0(-9223372036854775807L));
    }

    public final y4c g(long j2) {
        y4c e0 = this.f.e0(0, 3);
        mp4 mp4Var = new mp4();
        mp4Var.s = hi7.n("text/vtt");
        mp4Var.d = this.a;
        mp4Var.x = j2;
        yqb.v(mp4Var, e0);
        this.f.B();
        return e0;
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
