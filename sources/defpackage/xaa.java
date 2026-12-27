package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class xaa extends g2 {
    public static final zo4 f;
    public static final zo4 h;
    public static final zo4 n;
    public List e;

    static {
        cg4 cg4Var = new cg4(xaa.class, "SampleToChunkBox.java");
        f = cg4Var.e(cg4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = cg4Var.e(cg4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = cg4Var.e(cg4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        cg4Var.e(cg4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = g3g.a(ayg.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new waa(ayg.g(byteBuffer), ayg.g(byteBuffer), ayg.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (waa waaVar : this.e) {
            byteBuffer.putInt((int) waaVar.a);
            byteBuffer.putInt((int) waaVar.b);
            byteBuffer.putInt((int) waaVar.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        t5f b = cg4.b(n, this, this);
        lt9.a().getClass();
        lt9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
