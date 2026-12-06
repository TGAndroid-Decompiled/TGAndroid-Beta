package defpackage;

import java.nio.ByteBuffer;
public final class vva extends o3 {
    public static final xu4 f;
    public static final xu4 h;
    public float e;

    static {
        ya4 ya4Var = new ya4(vva.class, "SoundMediaHeaderBox.java");
        f = ya4Var.e(ya4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = pye.e(byteBuffer);
        pye.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        rye.c(byteBuffer, this.e);
        rye.d(0, byteBuffer);
    }

    public final String toString() {
        z6d b = ya4.b(h, this, this);
        bj9.a().getClass();
        bj9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        iq1.s(ya4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
