package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class xx9 extends h2 {
    public static final li4 f;
    public static final li4 h;
    public static final li4 n;
    public List e;

    static {
        aa4 aa4Var = new aa4(xx9.class, "SampleToChunkBox.java");
        f = aa4Var.e(aa4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = aa4Var.e(aa4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        aa4Var.e(aa4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = f1e.a(xve.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new wx9(xve.g(byteBuffer), xve.g(byteBuffer), xve.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (wx9 wx9Var : this.e) {
            byteBuffer.putInt((int) wx9Var.a);
            byteBuffer.putInt((int) wx9Var.b);
            byteBuffer.putInt((int) wx9Var.c);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        e4d b = aa4.b(n, this, this);
        ug9.a().getClass();
        ug9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
