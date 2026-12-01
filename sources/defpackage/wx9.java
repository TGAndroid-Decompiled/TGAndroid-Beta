package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class wx9 extends h2 {
    public static final mi4 f;
    public static final mi4 h;
    public static final mi4 n;
    public List e;

    static {
        ba4 ba4Var = new ba4(wx9.class, "SampleToChunkBox.java");
        f = ba4Var.e(ba4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = ba4Var.e(ba4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        ba4Var.e(ba4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = e1e.a(wve.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new vx9(wve.g(byteBuffer), wve.g(byteBuffer), wve.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (vx9 vx9Var : this.e) {
            byteBuffer.putInt((int) vx9Var.a);
            byteBuffer.putInt((int) vx9Var.b);
            byteBuffer.putInt((int) vx9Var.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        d4d b = ba4.b(n, this, this);
        ug9.a().getClass();
        ug9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
