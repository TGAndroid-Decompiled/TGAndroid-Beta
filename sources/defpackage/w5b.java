package defpackage;

import java.nio.ByteBuffer;
public final class w5b extends o3 {
    public static final br4 f;
    public static final br4 h;
    public float e;

    static {
        ff4 ff4Var = new ff4(w5b.class, "SoundMediaHeaderBox.java");
        f = ff4Var.e(ff4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = dcf.e(byteBuffer);
        dcf.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        hcf.c(byteBuffer, this.e);
        hcf.d(0, byteBuffer);
    }

    public final String toString() {
        zpa b = ff4.b(h, this, this);
        as9.a().getClass();
        as9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        fr1.q(ff4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
