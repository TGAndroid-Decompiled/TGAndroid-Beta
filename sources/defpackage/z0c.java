package defpackage;

import java.nio.ByteBuffer;
public final class z0c extends g2 {
    public static final up4 f;
    public static final up4 h;
    public long[] e;

    static {
        jg4 jg4Var = new jg4(z0c.class, "SyncSampleBox.java");
        jg4Var.e(jg4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = jg4Var.e(jg4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = jg4Var.e(jg4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zje.a(qef.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = qef.g(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.length);
        for (long j : this.e) {
            byteBuffer.putInt((int) j);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.length << 2) + 8;
    }

    public final String toString() {
        qra b = jg4.b(f, this, this);
        st9.a().getClass();
        st9.b(b);
        return xyb.i(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
