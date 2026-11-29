package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class w4c extends h2 {
    public static final tk3 F;
    public static final tk3 G;
    public static final tk3 H;
    public static final tk3 I;
    public static final tk3 J;
    public static final tk3 K;
    public static final tk3 L;
    public static final tk3 M;
    public static final tk3 N;
    public static final tk3 O;
    public static final tk3 P;
    public static final tk3 Q;
    public static final tk3 R;
    public static final tk3 S;
    public static final tk3 T;
    public static final tk3 U;
    public static final tk3 V;
    public static final tk3 W;
    public static final tk3 X;
    public static final tk3 Y;
    public static final tk3 Z;
    public static final tk3 a0;
    public static final tk3 b0;
    public static final tk3 c0;
    public double E;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public nn6 x;
    public double y;

    static {
        x94 x94Var = new x94(w4c.class, "TrackHeaderBox.java");
        F = x94Var.e(x94Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        G = x94Var.e(x94Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        O = x94Var.e(x94Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        P = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        Q = x94Var.e(x94Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        R = x94Var.e(x94Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        S = x94Var.e(x94Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        T = x94Var.e(x94Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        U = x94Var.e(x94Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        V = x94Var.e(x94Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        W = x94Var.e(x94Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        X = x94Var.e(x94Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        H = x94Var.e(x94Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        Y = x94Var.e(x94Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        Z = x94Var.e(x94Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        x94Var.e(x94Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        x94Var.e(x94Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        x94Var.e(x94Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        x94Var.e(x94Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        a0 = x94Var.e(x94Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        b0 = x94Var.e(x94Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        c0 = x94Var.e(x94Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        x94Var.e(x94Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        I = x94Var.e(x94Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        J = x94Var.e(x94Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        K = x94Var.e(x94Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        L = x94Var.e(x94Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        x94Var.e(x94Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        M = x94Var.e(x94Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        N = x94Var.e(x94Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = uke.b(jte.h(byteBuffer));
            this.f = uke.b(jte.h(byteBuffer));
            this.h = jte.g(byteBuffer);
            jte.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                qj4.k("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = uke.b(jte.g(byteBuffer));
            this.f = uke.b(jte.g(byteBuffer));
            this.h = jte.g(byteBuffer);
            jte.g(byteBuffer);
            this.n = jte.g(byteBuffer);
        }
        jte.g(byteBuffer);
        jte.g(byteBuffer);
        this.r = jte.f(byteBuffer);
        this.s = jte.f(byteBuffer);
        this.w = jte.e(byteBuffer);
        jte.f(byteBuffer);
        this.x = nn6.a(byteBuffer);
        this.y = jte.d(byteBuffer);
        this.E = jte.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        t1d c = x94.c(O, this, this, byteBuffer);
        te9.a().getClass();
        te9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(uke.a(date));
            byteBuffer.putLong(uke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) uke.a(date));
            byteBuffer.putInt((int) uke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        mte.d(this.r, byteBuffer);
        mte.d(this.s, byteBuffer);
        mte.c(byteBuffer, this.w);
        mte.d(0, byteBuffer);
        this.x.b(byteBuffer);
        mte.b(byteBuffer, this.y);
        mte.b(byteBuffer, this.E);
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
        t1d b = x94.b(P, this, this);
        te9.a().getClass();
        te9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        bq1.r(x94.b(F, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        bq1.r(x94.b(G, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        bq1.r(x94.b(H, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        bq1.r(x94.b(I, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        bq1.r(x94.b(J, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        bq1.r(x94.b(K, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        bq1.r(x94.b(L, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        bq1.r(x94.b(M, this, this));
        sb.append(this.y);
        sb.append(";height=");
        bq1.r(x94.b(N, this, this));
        sb.append(this.E);
        sb.append("]");
        return sb.toString();
    }
}
