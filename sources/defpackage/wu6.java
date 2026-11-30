package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class wu6 extends h2 {
    public static final yj3 E;
    public static final yj3 F;
    public static final yj3 G;
    public static final yj3 H;
    public static final yj3 I;
    public static final yj3 J;
    public static final yj3 s;
    public static final yj3 w;
    public static final yj3 x;
    public static final yj3 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        f94 f94Var = new f94(wu6.class, "MediaHeaderBox.java");
        s = f94Var.e(f94Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = f94Var.e(f94Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = f94Var.e(f94Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = f94Var.e(f94Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = f94Var.e(f94Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = f94Var.e(f94Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = f94Var.e(f94Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        f94Var.e(f94Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = f94Var.e(f94Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = f94Var.e(f94Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = f94Var.e(f94Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = gme.b(tue.h(byteBuffer));
            this.f = gme.b(tue.h(byteBuffer));
            this.h = tue.g(byteBuffer);
            this.n = tue.h(byteBuffer);
        } else {
            this.e = gme.b(tue.g(byteBuffer));
            this.f = gme.b(tue.g(byteBuffer));
            this.h = tue.g(byteBuffer);
            this.n = tue.g(byteBuffer);
        }
        int f = tue.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        tue.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(gme.a(date));
            byteBuffer.putLong(gme.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) gme.a(date));
            byteBuffer.putInt((int) gme.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            uue.d(i, byteBuffer);
            uue.d(0, byteBuffer);
            return;
        }
        wd6.i(uv6.o("\"", str, "\" language string isn't exactly 3 characters long!"));
    }

    @Override
    public final long getContentSize() {
        long j;
        if (e() == 1) {
            j = 32;
        } else {
            j = 20;
        }
        return j + 4;
    }

    public final String toString() {
        a3d b = f94.b(J, this, this);
        qf9.a().getClass();
        qf9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        dp1.r(f94.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        dp1.r(f94.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        dp1.r(f94.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        dp1.r(f94.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        dp1.r(f94.b(E, this, this));
        return b00.k(sb, this.r, "]");
    }
}
