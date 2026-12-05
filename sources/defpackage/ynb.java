package defpackage;

import java.nio.ByteBuffer;
public final class ynb extends h2 {
    public static final qj4 f;
    public static final qj4 h;
    public long[] e;

    static {
        ua4 ua4Var = new ua4(ynb.class, "SyncSampleBox.java");
        ua4Var.e(ua4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = ua4Var.e(ua4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = u3e.a(lye.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = lye.g(byteBuffer);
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
        s6d b = ua4.b(f, this, this);
        qi9.a().getClass();
        qi9.b(b);
        return io9.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
