package defpackage;

import java.nio.ByteBuffer;
public final class xyb extends g2 {
    public static final br4 f;
    public static final br4 h;
    public long[] e;

    static {
        ff4 ff4Var = new ff4(xyb.class, "SyncSampleBox.java");
        ff4Var.e(ff4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = ff4Var.e(ff4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = jhe.a(dcf.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = dcf.g(byteBuffer);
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
        zpa b = ff4.b(f, this, this);
        as9.a().getClass();
        as9.b(b);
        return cyb.h(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
