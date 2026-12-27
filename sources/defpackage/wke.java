package defpackage;

import java.nio.ByteBuffer;
public final class wke extends o3 {
    public static final zo4 h;
    public static final zo4 n;
    public static final zo4 r;
    public int e;
    public int[] f;

    static {
        cg4 cg4Var = new cg4(wke.class, "VideoMediaHeaderBox.java");
        h = cg4Var.e(cg4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = cg4Var.e(cg4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = cg4Var.e(cg4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        cg4Var.e(cg4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        cg4Var.e(cg4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = ayg.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = ayg.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        dyg.d(this.e, byteBuffer);
        for (int i : this.f) {
            dyg.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        t5f b = cg4.b(r, this, this);
        lt9.a().getClass();
        lt9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        xr1.q(cg4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        zo4 zo4Var = n;
        xr1.q(cg4.b(zo4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        xr1.q(cg4.b(zo4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        xr1.q(cg4.b(zo4Var, this, this));
        return ayb.j(sb, this.f[2], "]");
    }
}
