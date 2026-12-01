package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class y6c extends h2 {
    public static final mi4 F;
    public static final mi4 G;
    public static final mi4 H;
    public static final mi4 I;
    public static final mi4 J;
    public static final mi4 K;
    public static final mi4 L;
    public static final mi4 M;
    public static final mi4 N;
    public static final mi4 O;
    public static final mi4 P;
    public static final mi4 Q;
    public static final mi4 R;
    public static final mi4 S;
    public static final mi4 T;
    public static final mi4 U;
    public static final mi4 V;
    public static final mi4 W;
    public static final mi4 X;
    public static final mi4 Y;
    public static final mi4 Z;
    public static final mi4 a0;
    public static final mi4 b0;
    public static final mi4 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public uo6 x;
    public double y;

    static {
        ba4 ba4Var = new ba4(y6c.class, "TrackHeaderBox.java");
        F = ba4Var.e(ba4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = ba4Var.e(ba4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = ba4Var.e(ba4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = ba4Var.e(ba4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = ba4Var.e(ba4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = ba4Var.e(ba4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = ba4Var.e(ba4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = ba4Var.e(ba4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = ba4Var.e(ba4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = ba4Var.e(ba4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = ba4Var.e(ba4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = ba4Var.e(ba4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = ba4Var.e(ba4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = ba4Var.e(ba4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        ba4Var.e(ba4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ba4Var.e(ba4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ba4Var.e(ba4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        ba4Var.e(ba4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = ba4Var.e(ba4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = ba4Var.e(ba4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = ba4Var.e(ba4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        ba4Var.e(ba4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = ba4Var.e(ba4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = ba4Var.e(ba4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = ba4Var.e(ba4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = ba4Var.e(ba4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        ba4Var.e(ba4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = ba4Var.e(ba4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = ba4Var.e(ba4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = qne.b(wve.h(byteBuffer));
            this.f = qne.b(wve.h(byteBuffer));
            this.h = wve.g(byteBuffer);
            wve.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                kk4.j("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = qne.b(wve.g(byteBuffer));
            this.f = qne.b(wve.g(byteBuffer));
            this.h = wve.g(byteBuffer);
            wve.g(byteBuffer);
            this.n = wve.g(byteBuffer);
        }
        wve.g(byteBuffer);
        wve.g(byteBuffer);
        this.r = wve.f(byteBuffer);
        this.s = wve.f(byteBuffer);
        this.w = wve.e(byteBuffer);
        wve.f(byteBuffer);
        this.x = uo6.a(byteBuffer);
        this.y = wve.d(byteBuffer);
        this.E = wve.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        d4d c = ba4.c(O, this, this, byteBuffer);
        ug9.a().getClass();
        ug9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(qne.a(date));
            byteBuffer.putLong(qne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) qne.a(date));
            byteBuffer.putInt((int) qne.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        yve.d(this.r, byteBuffer);
        yve.d(this.s, byteBuffer);
        yve.c(byteBuffer, this.w);
        yve.d(0, byteBuffer);
        this.x.b(byteBuffer);
        yve.b(byteBuffer, this.y);
        yve.b(byteBuffer, this.E);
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
        d4d b = ba4.b(P, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        pp1.r(ba4.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        pp1.r(ba4.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        pp1.r(ba4.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        pp1.r(ba4.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        pp1.r(ba4.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        pp1.r(ba4.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        pp1.r(ba4.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        pp1.r(ba4.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        pp1.r(ba4.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
