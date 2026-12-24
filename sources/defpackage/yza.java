package defpackage;

import java.nio.ByteBuffer;
public final class yza extends o3 {
    public static final gm3 f;
    public static final gm3 h;
    public float e;

    static {
        pb4 pb4Var = new pb4(yza.class, "SoundMediaHeaderBox.java");
        f = pb4Var.e(pb4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = p4f.e(byteBuffer);
        p4f.f(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        r4f.c(byteBuffer, this.e);
        r4f.d(0, byteBuffer);
    }

    public final String toString() {
        yja b = pb4.b(h, this, this);
        ym9.a().getClass();
        ym9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        xr1.s(pb4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
