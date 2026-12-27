package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class x5e extends g2 {
    public static final zo4 I;
    public static final zo4 J;
    public static final zo4 K;
    public static final zo4 L;
    public static final zo4 M;
    public static final zo4 N;
    public static final zo4 O;
    public static final zo4 P;
    public static final zo4 Q;
    public static final zo4 R;
    public static final zo4 S;
    public static final zo4 T;
    public static final zo4 U;
    public static final zo4 V;
    public static final zo4 W;
    public static final zo4 X;
    public static final zo4 Y;
    public static final zo4 Z;
    public static final zo4 a0;
    public static final zo4 b0;
    public static final zo4 c0;
    public static final zo4 d0;
    public static final zo4 e0;
    public static final zo4 f0;
    public double H;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public gz6 x;
    public double y;

    static {
        cg4 cg4Var = new cg4(x5e.class, "TrackHeaderBox.java");
        I = cg4Var.e(cg4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        J = cg4Var.e(cg4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        R = cg4Var.e(cg4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        S = cg4Var.e(cg4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        T = cg4Var.e(cg4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        U = cg4Var.e(cg4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        V = cg4Var.e(cg4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        W = cg4Var.e(cg4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        X = cg4Var.e(cg4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        Y = cg4Var.e(cg4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        Z = cg4Var.e(cg4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        a0 = cg4Var.e(cg4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        K = cg4Var.e(cg4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        b0 = cg4Var.e(cg4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        c0 = cg4Var.e(cg4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        cg4Var.e(cg4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        cg4Var.e(cg4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        cg4Var.e(cg4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        cg4Var.e(cg4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d0 = cg4Var.e(cg4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        e0 = cg4Var.e(cg4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        f0 = cg4Var.e(cg4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        cg4Var.e(cg4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        L = cg4Var.e(cg4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        M = cg4Var.e(cg4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        N = cg4Var.e(cg4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        O = cg4Var.e(cg4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        cg4Var.e(cg4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = cg4Var.e(cg4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        Q = cg4Var.e(cg4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = spg.b(ayg.h(byteBuffer));
            this.f = spg.b(ayg.h(byteBuffer));
            this.h = ayg.g(byteBuffer);
            ayg.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                ar4.i("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = spg.b(ayg.g(byteBuffer));
            this.f = spg.b(ayg.g(byteBuffer));
            this.h = ayg.g(byteBuffer);
            ayg.g(byteBuffer);
            this.n = ayg.g(byteBuffer);
        }
        ayg.g(byteBuffer);
        ayg.g(byteBuffer);
        this.r = ayg.f(byteBuffer);
        this.s = ayg.f(byteBuffer);
        this.w = ayg.e(byteBuffer);
        ayg.f(byteBuffer);
        this.x = gz6.a(byteBuffer);
        this.y = ayg.d(byteBuffer);
        this.H = ayg.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        t5f c = cg4.c(R, this, this, byteBuffer);
        lt9.a().getClass();
        lt9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(spg.a(date));
            byteBuffer.putLong(spg.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) spg.a(date));
            byteBuffer.putInt((int) spg.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        dyg.d(this.r, byteBuffer);
        dyg.d(this.s, byteBuffer);
        dyg.c(byteBuffer, this.w);
        dyg.d(0, byteBuffer);
        this.x.b(byteBuffer);
        dyg.b(byteBuffer, this.y);
        dyg.b(byteBuffer, this.H);
    }

    @Override
    public final long getContentSize() {
        long j;
        if (e() == 1) {
            j = 36;
        } else {
            j = 24;
        }
        return j + 60;
    }

    public final String toString() {
        t5f b = cg4.b(S, this, this);
        lt9.a().getClass();
        lt9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        xr1.q(cg4.b(I, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        xr1.q(cg4.b(J, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        xr1.q(cg4.b(K, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        xr1.q(cg4.b(L, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        xr1.q(cg4.b(M, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        xr1.q(cg4.b(N, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        xr1.q(cg4.b(O, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        xr1.q(cg4.b(P, this, this));
        sb.append(this.y);
        sb.append(";height=");
        xr1.q(cg4.b(Q, this, this));
        sb.append(this.H);
        sb.append("]");
        return sb.toString();
    }
}
