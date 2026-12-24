package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class w3a extends h2 {
    public static final gm3 f;
    public static final gm3 h;
    public static final gm3 n;
    public List e;

    static {
        pb4 pb4Var = new pb4(w3a.class, "SampleToChunkBox.java");
        f = pb4Var.e(pb4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = pb4Var.e(pb4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        pb4Var.e(pb4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = v9e.a(p4f.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new v3a(p4f.g(byteBuffer), p4f.g(byteBuffer), p4f.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (v3a v3aVar : this.e) {
            byteBuffer.putInt((int) v3aVar.a);
            byteBuffer.putInt((int) v3aVar.b);
            byteBuffer.putInt((int) v3aVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        yja b = pb4.b(n, this, this);
        ym9.a().getClass();
        ym9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
