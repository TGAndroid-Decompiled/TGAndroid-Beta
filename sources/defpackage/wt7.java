package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class wt7 extends g2 {
    public static final br4 M;
    public static final br4 N;
    public static final br4 O;
    public static final br4 P;
    public static final br4 Q;
    public static final br4 R;
    public static final br4 S;
    public static final br4 T;
    public static final br4 U;
    public static final br4 V;
    public static final br4 W;
    public static final br4 X;
    public static final br4 Y;
    public static final br4 Z;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public double r;
    public float s;
    public dy6 w;
    public long x;
    public int y;

    static {
        ff4 ff4Var = new ff4(wt7.class, "MovieHeaderBox.java");
        M = ff4Var.e(ff4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        N = ff4Var.e(ff4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        V = ff4Var.e(ff4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        W = ff4Var.e(ff4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        X = ff4Var.e(ff4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        ff4Var.e(ff4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        ff4Var.e(ff4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        Y = ff4Var.e(ff4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        Z = ff4Var.e(ff4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        ff4Var.e(ff4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ff4Var.e(ff4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        ff4Var.e(ff4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        O = ff4Var.e(ff4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        ff4Var.e(ff4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        ff4Var.e(ff4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ff4Var.e(ff4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        ff4Var.e(ff4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ff4Var.e(ff4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        ff4Var.e(ff4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ff4Var.e(ff4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        ff4Var.e(ff4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        ff4Var.e(ff4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        P = ff4Var.e(ff4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = ff4Var.e(ff4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        R = ff4Var.e(ff4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        ff4Var.e(ff4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        S = ff4Var.e(ff4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        T = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        U = ff4Var.e(ff4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = t3f.b(dcf.h(byteBuffer));
            this.f = t3f.b(dcf.h(byteBuffer));
            this.h = dcf.g(byteBuffer);
            this.n = dcf.h(byteBuffer);
        } else {
            this.e = t3f.b(dcf.g(byteBuffer));
            this.f = t3f.b(dcf.g(byteBuffer));
            this.h = dcf.g(byteBuffer);
            this.n = dcf.g(byteBuffer);
        }
        this.r = dcf.d(byteBuffer);
        this.s = dcf.e(byteBuffer);
        dcf.f(byteBuffer);
        dcf.g(byteBuffer);
        dcf.g(byteBuffer);
        this.w = dy6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.J = byteBuffer.getInt();
        this.K = byteBuffer.getInt();
        this.L = byteBuffer.getInt();
        this.x = dcf.g(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(t3f.a(date));
            byteBuffer.putLong(t3f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) t3f.a(date));
            byteBuffer.putInt((int) t3f.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        hcf.b(byteBuffer, this.r);
        hcf.c(byteBuffer, this.s);
        hcf.d(0, byteBuffer);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        this.w.b(byteBuffer);
        byteBuffer.putInt(this.y);
        byteBuffer.putInt(this.H);
        byteBuffer.putInt(this.I);
        byteBuffer.putInt(this.J);
        byteBuffer.putInt(this.K);
        byteBuffer.putInt(this.L);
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
        zpa b = ff4.b(T, this, this);
        as9.a().getClass();
        as9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        fr1.q(ff4.b(M, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        fr1.q(ff4.b(N, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        fr1.q(ff4.b(O, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        fr1.q(ff4.b(P, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        fr1.q(ff4.b(Q, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        fr1.q(ff4.b(R, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        fr1.q(ff4.b(S, this, this));
        return ny6.p(sb, this.x, "]");
    }
}
