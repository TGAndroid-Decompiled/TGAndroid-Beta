package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class wad implements cb4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final e3c b;
    public final wtf d;
    public final boolean e;
    public eb4 f;
    public int h;
    public final t68 c = new t68();
    public byte[] g = new byte[1024];

    public wad(String str, e3c e3cVar, wtf wtfVar, boolean z) {
        this.a = str;
        this.b = e3cVar;
        this.d = wtfVar;
        this.e = z;
    }

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
        String n;
        int length;
        this.f.getClass();
        int i2 = (int) ((yd3) db4Var).c;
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
        int read = ((yd3) db4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        t68 t68Var = new t68(this.g);
        xad.d(t68Var);
        String n2 = t68Var.n(StandardCharsets.UTF_8);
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
                            j3 = xad.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            long parseLong = Long.parseLong(group2);
                            String str = pmc.a;
                            j2 = pmc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
                        } else {
                            throw w68.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                        }
                    } else {
                        throw w68.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                    }
                }
                n2 = t68Var.n(StandardCharsets.UTF_8);
            } else {
                while (true) {
                    String n3 = t68Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    } else if (xad.a.matcher(n3).matches()) {
                        do {
                            n = t68Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher4 = vad.a.matcher(n3);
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
                long c = xad.c(group3);
                String str2 = pmc.a;
                long b = this.b.b(pmc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                fcc g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                t68 t68Var2 = this.c;
                t68Var2.L(i6, bArr2);
                g.e(this.h, t68Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
        }
    }

    @Override
    public final boolean c(db4 db4Var) {
        yd3 yd3Var = (yd3) db4Var;
        yd3Var.f(this.g, 0, 6, false);
        byte[] bArr = this.g;
        t68 t68Var = this.c;
        t68Var.L(6, bArr);
        if (xad.a(t68Var)) {
            return true;
        }
        yd3Var.f(this.g, 6, 3, false);
        t68Var.L(9, this.g);
        return xad.a(t68Var);
    }

    @Override
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        if (this.e) {
            eb4Var = new wl4(eb4Var, this.d);
        }
        this.f = eb4Var;
        eb4Var.w0(new zd0(-9223372036854775807L));
    }

    public final fcc g(long j2) {
        fcc m0 = this.f.m0(0, 3);
        hs4 hs4Var = new hs4();
        hs4Var.s = um7.n("text/vtt");
        hs4Var.d = this.a;
        hs4Var.x = j2;
        l4c.v(hs4Var, m0);
        this.f.C();
        return m0;
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
