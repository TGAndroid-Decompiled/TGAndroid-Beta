package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class wwb extends h2 {
    public static final mi4 f;
    public static final mi4 h;
    public List e;

    static {
        ba4 ba4Var = new ba4(wwb.class, "TimeToSampleBox.java");
        ba4Var.e(ba4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = ba4Var.e(ba4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = e1e.a(wve.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new vwb(wve.g(byteBuffer), wve.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (vwb vwbVar : this.e) {
            byteBuffer.putInt((int) vwbVar.a);
            byteBuffer.putInt((int) vwbVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        d4d b = ba4.b(h, this, this);
        ug9.a().getClass();
        ug9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
