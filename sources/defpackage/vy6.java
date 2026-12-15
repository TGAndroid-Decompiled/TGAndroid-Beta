package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class vy6 extends h2 {
    public static final xl4 E;
    public static final xl4 F;
    public static final xl4 G;
    public static final xl4 H;
    public static final xl4 I;
    public static final xl4 J;
    public static final xl4 s;
    public static final xl4 w;
    public static final xl4 x;
    public static final xl4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        rb4 rb4Var = new rb4(vy6.class, "MediaHeaderBox.java");
        s = rb4Var.e(rb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = rb4Var.e(rb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = rb4Var.e(rb4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = rb4Var.e(rb4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = rb4Var.e(rb4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = rb4Var.e(rb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        rb4Var.e(rb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = rb4Var.e(rb4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = rb4Var.e(rb4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = rb4Var.e(rb4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = zse.b(g1f.h(byteBuffer));
            this.f = zse.b(g1f.h(byteBuffer));
            this.h = g1f.g(byteBuffer);
            this.n = g1f.h(byteBuffer);
        } else {
            this.e = zse.b(g1f.g(byteBuffer));
            this.f = zse.b(g1f.g(byteBuffer));
            this.h = g1f.g(byteBuffer);
            this.n = g1f.g(byteBuffer);
        }
        int f = g1f.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        g1f.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(zse.a(date));
            byteBuffer.putLong(zse.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) zse.a(date));
            byteBuffer.putInt((int) zse.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            h1f.d(i, byteBuffer);
            h1f.d(0, byteBuffer);
            return;
        }
        gi6.j(io4.x("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        zha b = rb4.b(J, this, this);
        bl9.a().getClass();
        bl9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        ds1.s(rb4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.s(rb4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        ds1.s(rb4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.s(rb4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        ds1.s(rb4.b(E, this, this));
        return o40.l(sb, this.r, "]");
    }
}
