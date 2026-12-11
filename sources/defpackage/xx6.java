package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class xx6 extends h2 {
    public static final fj4 E;
    public static final fj4 F;
    public static final fj4 G;
    public static final fj4 H;
    public static final fj4 I;
    public static final fj4 J;
    public static final fj4 s;
    public static final fj4 w;
    public static final fj4 x;
    public static final fj4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        bb4 bb4Var = new bb4(xx6.class, "MediaHeaderBox.java");
        s = bb4Var.e(bb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = bb4Var.e(bb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = bb4Var.e(bb4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = bb4Var.e(bb4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = bb4Var.e(bb4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = bb4Var.e(bb4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = bb4Var.e(bb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        bb4Var.e(bb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = bb4Var.e(bb4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = bb4Var.e(bb4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = bb4Var.e(bb4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = vqe.b(cze.h(byteBuffer));
            this.f = vqe.b(cze.h(byteBuffer));
            this.h = cze.g(byteBuffer);
            this.n = cze.h(byteBuffer);
        } else {
            this.e = vqe.b(cze.g(byteBuffer));
            this.f = vqe.b(cze.g(byteBuffer));
            this.h = cze.g(byteBuffer);
            this.n = cze.g(byteBuffer);
        }
        int f = cze.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        cze.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(vqe.a(date));
            byteBuffer.putLong(vqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) vqe.a(date));
            byteBuffer.putInt((int) vqe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            dze.d(i, byteBuffer);
            dze.d(0, byteBuffer);
            return;
        }
        ih6.i(ah4.y("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        mga b = bb4.b(J, this, this);
        xj9.a().getClass();
        xj9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        kq1.s(bb4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        kq1.s(bb4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        kq1.s(bb4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        kq1.s(bb4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        kq1.s(bb4.b(E, this, this));
        return j10.k(sb, this.r, "]");
    }
}
