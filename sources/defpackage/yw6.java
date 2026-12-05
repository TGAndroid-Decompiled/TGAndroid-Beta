package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class yw6 extends h2 {
    public static final qj4 E;
    public static final qj4 F;
    public static final qj4 G;
    public static final qj4 H;
    public static final qj4 I;
    public static final qj4 J;
    public static final qj4 s;
    public static final qj4 w;
    public static final qj4 x;
    public static final qj4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        ua4 ua4Var = new ua4(yw6.class, "MediaHeaderBox.java");
        s = ua4Var.e(ua4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = ua4Var.e(ua4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = ua4Var.e(ua4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = ua4Var.e(ua4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = ua4Var.e(ua4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = ua4Var.e(ua4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        ua4Var.e(ua4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = ua4Var.e(ua4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = ua4Var.e(ua4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = ua4Var.e(ua4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = fqe.b(lye.h(byteBuffer));
            this.f = fqe.b(lye.h(byteBuffer));
            this.h = lye.g(byteBuffer);
            this.n = lye.h(byteBuffer);
        } else {
            this.e = fqe.b(lye.g(byteBuffer));
            this.f = fqe.b(lye.g(byteBuffer));
            this.h = lye.g(byteBuffer);
            this.n = lye.g(byteBuffer);
        }
        int f = lye.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        lye.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(fqe.a(date));
            byteBuffer.putLong(fqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) fqe.a(date));
            byteBuffer.putInt((int) fqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            nye.d(i, byteBuffer);
            nye.d(0, byteBuffer);
            return;
        }
        zf6.i(wx6.o("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        s6d b = ua4.b(J, this, this);
        qi9.a().getClass();
        qi9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        cq1.s(ua4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        cq1.s(ua4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        cq1.s(ua4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        cq1.s(ua4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        cq1.s(ua4.b(E, this, this));
        return a10.k(sb, this.r, "]");
    }
}
