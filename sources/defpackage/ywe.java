package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;
public final class ywe extends g2 {
    public static final ae3 I;
    public static final ae3 J;
    public static final ae3 K;
    public static final ae3 L;
    public static final ae3 M;
    public static final ae3 N;
    public static final ae3 O;
    public static final ae3 P;
    public static final ae3 Q;
    public static final ae3 R;
    public static final ae3 S;
    public static final ae3 T;
    public static final ae3 U;
    public static final ae3 V;
    public static final ae3 W;
    public static final ae3 X;
    public static final ae3 Y;
    public static final ae3 Z;
    public static final ae3 a0;
    public static final ae3 b0;
    public static final ae3 c0;
    public static final ae3 d0;
    public static final ae3 e0;
    public static final ae3 f0;
    public double H;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public is6 x;
    public double y;

    static {
        mc4 mc4Var = new mc4(ywe.class, "TrackHeaderBox.java");
        I = mc4Var.e(mc4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        J = mc4Var.e(mc4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        R = mc4Var.e(mc4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        S = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        T = mc4Var.e(mc4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        U = mc4Var.e(mc4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        V = mc4Var.e(mc4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        W = mc4Var.e(mc4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        X = mc4Var.e(mc4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        Y = mc4Var.e(mc4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        Z = mc4Var.e(mc4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        a0 = mc4Var.e(mc4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        K = mc4Var.e(mc4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        b0 = mc4Var.e(mc4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        c0 = mc4Var.e(mc4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        mc4Var.e(mc4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        mc4Var.e(mc4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        mc4Var.e(mc4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        mc4Var.e(mc4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d0 = mc4Var.e(mc4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        e0 = mc4Var.e(mc4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        f0 = mc4Var.e(mc4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        mc4Var.e(mc4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        L = mc4Var.e(mc4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        M = mc4Var.e(mc4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        N = mc4Var.e(mc4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        O = mc4Var.e(mc4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        mc4Var.e(mc4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = mc4Var.e(mc4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        Q = mc4Var.e(mc4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = mgh.b(lph.h(byteBuffer));
            this.f = mgh.b(lph.h(byteBuffer));
            this.h = lph.g(byteBuffer);
            lph.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                fn4.g("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = mgh.b(lph.g(byteBuffer));
            this.f = mgh.b(lph.g(byteBuffer));
            this.h = lph.g(byteBuffer);
            lph.g(byteBuffer);
            this.n = lph.g(byteBuffer);
        }
        lph.g(byteBuffer);
        lph.g(byteBuffer);
        this.r = lph.f(byteBuffer);
        this.s = lph.f(byteBuffer);
        this.w = lph.e(byteBuffer);
        lph.f(byteBuffer);
        this.x = is6.a(byteBuffer);
        this.y = lph.d(byteBuffer);
        this.H = lph.d(byteBuffer);
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        fha c = mc4.c(R, this, this, byteBuffer);
        hk9.a().getClass();
        hk9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(mgh.a(date));
            byteBuffer.putLong(mgh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) mgh.a(date));
            byteBuffer.putInt((int) mgh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        mph.d(this.r, byteBuffer);
        mph.d(this.s, byteBuffer);
        mph.c(byteBuffer, this.w);
        mph.d(0, byteBuffer);
        this.x.b(byteBuffer);
        mph.b(byteBuffer, this.y);
        mph.b(byteBuffer, this.H);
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
        fha b = mc4.b(S, this, this);
        hk9.a().getClass();
        hk9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        mq1.q(mc4.b(I, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        mq1.q(mc4.b(J, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        mq1.q(mc4.b(K, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        mq1.q(mc4.b(L, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        mq1.q(mc4.b(M, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        mq1.q(mc4.b(N, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        mq1.q(mc4.b(O, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        mq1.q(mc4.b(P, this, this));
        sb.append(this.y);
        sb.append(";height=");
        mq1.q(mc4.b(Q, this, this));
        sb.append(this.H);
        sb.append("]");
        return sb.toString();
    }
}
