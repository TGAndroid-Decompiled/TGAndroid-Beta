package defpackage;

import java.nio.ByteBuffer;
public final class yob extends h2 {
    public static final fj4 f;
    public static final fj4 h;
    public long[] e;

    static {
        bb4 bb4Var = new bb4(yob.class, "SyncSampleBox.java");
        bb4Var.e(bb4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = bb4Var.e(bb4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = bb4Var.e(bb4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = l4e.a(cze.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = cze.g(byteBuffer);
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
        mga b = bb4.b(f, this, this);
        xj9.a().getClass();
        xj9.b(b);
        return gp9.l(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
