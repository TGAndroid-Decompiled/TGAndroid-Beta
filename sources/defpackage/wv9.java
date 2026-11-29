package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class wv9 extends h2 {
    public static final tk3 f;
    public static final tk3 h;
    public static final tk3 n;
    public List e;

    static {
        x94 x94Var = new x94(wv9.class, "SampleToChunkBox.java");
        f = x94Var.e(x94Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = x94Var.e(x94Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        x94Var.e(x94Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = syd.a(jte.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new vv9(jte.g(byteBuffer), jte.g(byteBuffer), jte.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (vv9 vv9Var : this.e) {
            byteBuffer.putInt((int) vv9Var.a);
            byteBuffer.putInt((int) vv9Var.b);
            byteBuffer.putInt((int) vv9Var.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        t1d b = x94.b(n, this, this);
        te9.a().getClass();
        te9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
