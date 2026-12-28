package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class yy6 extends g2 {
    public static final ae3 H;
    public static final ae3 I;
    public static final ae3 J;
    public static final ae3 K;
    public static final ae3 L;
    public static final ae3 M;
    public static final ae3 s;
    public static final ae3 w;
    public static final ae3 x;
    public static final ae3 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        mc4 mc4Var = new mc4(yy6.class, "MediaHeaderBox.java");
        s = mc4Var.e(mc4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = mc4Var.e(mc4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        M = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = mc4Var.e(mc4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = mc4Var.e(mc4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        H = mc4Var.e(mc4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        I = mc4Var.e(mc4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        mc4Var.e(mc4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        J = mc4Var.e(mc4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        K = mc4Var.e(mc4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        L = mc4Var.e(mc4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = mgh.b(lph.h(byteBuffer));
            this.f = mgh.b(lph.h(byteBuffer));
            this.h = lph.g(byteBuffer);
            this.n = lph.h(byteBuffer);
        } else {
            this.e = mgh.b(lph.g(byteBuffer));
            this.f = mgh.b(lph.g(byteBuffer));
            this.h = lph.g(byteBuffer);
            this.n = lph.g(byteBuffer);
        }
        int f = lph.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        lph.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(mgh.a(date));
            byteBuffer.putLong(mgh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) mgh.a(date));
            byteBuffer.putInt((int) mgh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            mph.d(i, byteBuffer);
            mph.d(0, byteBuffer);
            return;
        }
        ji6.l(ss6.o("\"", str, "\" language string isn't exactly 3 characters long!"));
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
        fha b = mc4.b(M, this, this);
        hk9.a().getClass();
        hk9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        mq1.q(mc4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        mq1.q(mc4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        mq1.q(mc4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        mq1.q(mc4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        mq1.q(mc4.b(H, this, this));
        return h50.k(sb, this.r, "]");
    }
}
