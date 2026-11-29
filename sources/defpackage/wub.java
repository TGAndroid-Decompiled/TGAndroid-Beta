package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
public final class wub extends h2 {
    public static final tk3 f;
    public static final tk3 h;
    public List e;

    static {
        x94 x94Var = new x94(wub.class, "TimeToSampleBox.java");
        x94Var.e(x94Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = x94Var.e(x94Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = syd.a(jte.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new vub(jte.g(byteBuffer), jte.g(byteBuffer)));
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (vub vubVar : this.e) {
            byteBuffer.putInt((int) vubVar.a);
            byteBuffer.putInt((int) vubVar.b);
        }
    }

    @Override
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        t1d b = x94.b(h, this, this);
        te9.a().getClass();
        te9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
