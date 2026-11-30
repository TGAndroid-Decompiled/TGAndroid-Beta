package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class zi7 extends h2 {
    public static final ui4 J;
    public static final ui4 K;
    public static final ui4 L;
    public static final ui4 M;
    public static final ui4 N;
    public static final ui4 O;
    public static final ui4 P;
    public static final ui4 Q;
    public static final ui4 R;
    public static final ui4 S;
    public static final ui4 T;
    public static final ui4 U;
    public static final ui4 V;
    public static final ui4 W;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public double r;
    public float s;
    public tm6 w;
    public long x;
    public int y;

    static {
        d94 d94Var = new d94(zi7.class, "MovieHeaderBox.java");
        J = d94Var.e(d94Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        K = d94Var.e(d94Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        S = d94Var.e(d94Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        T = d94Var.e(d94Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        U = d94Var.e(d94Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        d94Var.e(d94Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        d94Var.e(d94Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        V = d94Var.e(d94Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        W = d94Var.e(d94Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        d94Var.e(d94Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        d94Var.e(d94Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        d94Var.e(d94Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        L = d94Var.e(d94Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        d94Var.e(d94Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        d94Var.e(d94Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        d94Var.e(d94Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        d94Var.e(d94Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        d94Var.e(d94Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        d94Var.e(d94Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        d94Var.e(d94Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        d94Var.e(d94Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        d94Var.e(d94Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        M = d94Var.e(d94Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        N = d94Var.e(d94Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        O = d94Var.e(d94Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        d94Var.e(d94Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = d94Var.e(d94Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        R = d94Var.e(d94Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = bke.b(wse.h(byteBuffer));
            this.f = bke.b(wse.h(byteBuffer));
            this.h = wse.g(byteBuffer);
            this.n = wse.h(byteBuffer);
        } else {
            this.e = bke.b(wse.g(byteBuffer));
            this.f = bke.b(wse.g(byteBuffer));
            this.h = wse.g(byteBuffer);
            this.n = wse.g(byteBuffer);
        }
        this.r = wse.d(byteBuffer);
        this.s = wse.e(byteBuffer);
        wse.f(byteBuffer);
        wse.g(byteBuffer);
        wse.g(byteBuffer);
        this.w = tm6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.E = byteBuffer.getInt();
        this.F = byteBuffer.getInt();
        this.G = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.x = wse.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(bke.a(date));
            byteBuffer.putLong(bke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) bke.a(date));
            byteBuffer.putInt((int) bke.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        xse.b(byteBuffer, this.r);
        xse.c(byteBuffer, this.s);
        xse.d(0, byteBuffer);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        this.w.b(byteBuffer);
        byteBuffer.putInt(this.y);
        byteBuffer.putInt(this.E);
        byteBuffer.putInt(this.F);
        byteBuffer.putInt(this.G);
        byteBuffer.putInt(this.H);
        byteBuffer.putInt(this.I);
        byteBuffer.putInt((int) this.x);
    }

    @Override
    public final long getContentSize() {
        long j;
        if (e() == 1) {
            j = 32;
        } else {
            j = 20;
        }
        return j + 80;
    }

    public final String toString() {
        i1d b = d94.b(Q, this, this);
        je9.a().getClass();
        je9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        dp1.r(d94.b(J, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        dp1.r(d94.b(K, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        dp1.r(d94.b(L, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        dp1.r(d94.b(M, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        dp1.r(d94.b(N, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        dp1.r(d94.b(O, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        dp1.r(d94.b(P, this, this));
        return uv6.p(sb, this.x, "]");
    }
}
