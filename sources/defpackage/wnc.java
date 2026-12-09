package defpackage;

import java.nio.ByteBuffer;
public final class wnc extends o3 {
    public static final so4 h;
    public static final so4 n;
    public static final so4 r;
    public int e;
    public int[] f;

    static {
        cb4 cb4Var = new cb4(wnc.class, "VideoMediaHeaderBox.java");
        h = cb4Var.e(cb4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = cb4Var.e(cb4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        cb4Var.e(cb4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        cb4Var.e(cb4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = lze.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = lze.f(byteBuffer);
        }
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        mze.d(this.e, byteBuffer);
        for (int i : this.f) {
            mze.d(i, byteBuffer);
        }
    }

    @Override
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        uga b = cb4.b(r, this, this);
        gk9.a().getClass();
        gk9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        nq1.s(cb4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        so4 so4Var = n;
        nq1.s(cb4.b(so4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        nq1.s(cb4.b(so4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        nq1.s(cb4.b(so4Var, this, this));
        return op9.l(sb, this.f[2], "]");
    }
}
