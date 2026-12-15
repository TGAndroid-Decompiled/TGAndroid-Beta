package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class x1a extends h2 {
    public static final vl4 f;
    public static final vl4 h;
    public static final vl4 n;
    public List e;

    static {
        pb4 pb4Var = new pb4(x1a.class, "SampleToChunkBox.java");
        f = pb4Var.e(pb4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = pb4Var.e(pb4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        pb4Var.e(pb4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = d6e.a(w0f.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new w1a(w0f.g(byteBuffer), w0f.g(byteBuffer), w0f.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (w1a w1aVar : this.e) {
            byteBuffer.putInt((int) w1aVar.a);
            byteBuffer.putInt((int) w1aVar.b);
            byteBuffer.putInt((int) w1aVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        wha b = pb4.b(n, this, this);
        yk9.a().getClass();
        yk9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
