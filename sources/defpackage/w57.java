package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class w57 extends g2 {
    public static final zo4 H;
    public static final zo4 I;
    public static final zo4 J;
    public static final zo4 K;
    public static final zo4 L;
    public static final zo4 M;
    public static final zo4 s;
    public static final zo4 w;
    public static final zo4 x;
    public static final zo4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        cg4 cg4Var = new cg4(w57.class, "MediaHeaderBox.java");
        s = cg4Var.e(cg4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = cg4Var.e(cg4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        M = cg4Var.e(cg4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = cg4Var.e(cg4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = cg4Var.e(cg4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        H = cg4Var.e(cg4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        I = cg4Var.e(cg4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        cg4Var.e(cg4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        J = cg4Var.e(cg4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        K = cg4Var.e(cg4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        L = cg4Var.e(cg4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = spg.b(ayg.h(byteBuffer));
            this.f = spg.b(ayg.h(byteBuffer));
            this.h = ayg.g(byteBuffer);
            this.n = ayg.h(byteBuffer);
        } else {
            this.e = spg.b(ayg.g(byteBuffer));
            this.f = spg.b(ayg.g(byteBuffer));
            this.h = ayg.g(byteBuffer);
            this.n = ayg.g(byteBuffer);
        }
        int f = ayg.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        ayg.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(spg.a(date));
            byteBuffer.putLong(spg.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) spg.a(date));
            byteBuffer.putInt((int) spg.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            dyg.d(i, byteBuffer);
            dyg.d(0, byteBuffer);
            return;
        }
        po6.j(qz6.n("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        t5f b = cg4.b(M, this, this);
        lt9.a().getClass();
        lt9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        xr1.q(cg4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        xr1.q(cg4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        xr1.q(cg4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        xr1.q(cg4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        xr1.q(cg4.b(H, this, this));
        return w50.k(sb, this.r, "]");
    }
}
