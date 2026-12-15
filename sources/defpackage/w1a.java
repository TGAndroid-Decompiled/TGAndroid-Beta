package defpackage;

import java.nio.ByteBuffer;
public final class w1a extends h2 {
    public static final xl4 n;
    public static final xl4 r;
    public static final xl4 s;
    public static final xl4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        rb4 rb4Var = new rb4(w1a.class, "SampleSizeBox.java");
        n = rb4Var.e(rb4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        rb4Var.e(rb4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        rb4Var.e(rb4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = rb4Var.e(rb4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        rb4Var.e(rb4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = rb4Var.e(rb4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = g1f.g(byteBuffer);
        int a = n6e.a(g1f.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = g1f.g(byteBuffer);
            }
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt((int) this.e);
        if (this.e == 0) {
            byteBuffer.putInt(this.f.length);
            long[] jArr = this.f;
            for (long j : jArr) {
                byteBuffer.putInt((int) j);
            }
            return;
        }
        byteBuffer.putInt(this.h);
    }

    @Override
    public final long getContentSize() {
        int i;
        if (this.e == 0) {
            i = this.f.length << 2;
        } else {
            i = 0;
        }
        return i + 12;
    }

    public final String toString() {
        int length;
        zha b = rb4.b(w, this, this);
        bl9.a().getClass();
        bl9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        ds1.s(rb4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        ds1.s(rb4.b(r, this, this));
        if (this.e > 0) {
            length = this.h;
        } else {
            length = this.f.length;
        }
        return d37.p(sb, length, "]");
    }
}
