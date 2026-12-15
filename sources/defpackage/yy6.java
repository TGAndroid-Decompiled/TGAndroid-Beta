package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class yy6 extends h2 {
    public static final yl4 E;
    public static final yl4 F;
    public static final yl4 G;
    public static final yl4 H;
    public static final yl4 I;
    public static final yl4 J;
    public static final yl4 s;
    public static final yl4 w;
    public static final yl4 x;
    public static final yl4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        sb4 sb4Var = new sb4(yy6.class, "MediaHeaderBox.java");
        s = sb4Var.e(sb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = sb4Var.e(sb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = sb4Var.e(sb4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = sb4Var.e(sb4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = sb4Var.e(sb4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = sb4Var.e(sb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        sb4Var.e(sb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = sb4Var.e(sb4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = sb4Var.e(sb4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = sb4Var.e(sb4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = dte.b(k1f.h(byteBuffer));
            this.f = dte.b(k1f.h(byteBuffer));
            this.h = k1f.g(byteBuffer);
            this.n = k1f.h(byteBuffer);
        } else {
            this.e = dte.b(k1f.g(byteBuffer));
            this.f = dte.b(k1f.g(byteBuffer));
            this.h = k1f.g(byteBuffer);
            this.n = k1f.g(byteBuffer);
        }
        int f = k1f.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        k1f.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(dte.a(date));
            byteBuffer.putLong(dte.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) dte.a(date));
            byteBuffer.putInt((int) dte.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            l1f.d(i, byteBuffer);
            l1f.d(0, byteBuffer);
            return;
        }
        ji6.j(jo4.x("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        cia b = sb4.b(J, this, this);
        el9.a().getClass();
        el9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        ds1.s(sb4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        ds1.s(sb4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        ds1.s(sb4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        ds1.s(sb4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        ds1.s(sb4.b(E, this, this));
        return o40.l(sb, this.r, "]");
    }
}
