package defpackage;

import java.nio.ByteBuffer;
public final class zw9 extends g2 {
    public static final lh3 n;
    public static final lh3 r;
    public static final lh3 s;
    public static final lh3 w;
    public long e;
    public long[] f;
    public int h;

    static {
        ma4 ma4Var = new ma4(zw9.class, "SampleSizeBox.java");
        n = ma4Var.e(ma4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ma4Var.e(ma4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        ma4Var.e(ma4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = ma4Var.e(ma4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ma4Var.e(ma4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = ma4Var.e(ma4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = i1i.g(byteBuffer);
        int a = j7h.a(i1i.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = i1i.g(byteBuffer);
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
        sca b = ma4.b(w, this, this);
        ng9.a().getClass();
        ng9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        vp1.q(ma4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        vp1.q(ma4.b(r, this, this));
        if (this.e > 0) {
            length = this.h;
        } else {
            length = this.f.length;
        }
        return zo6.r(sb, length, "]");
    }
}
