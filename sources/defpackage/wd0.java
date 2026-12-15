package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class wd0 extends z1 {
    public static final xl4 E;
    public static final xl4 b;
    public static final xl4 c;
    public static final xl4 d;
    public static final xl4 e;
    public static final xl4 f;
    public static final xl4 h;
    public static final xl4 n;
    public static final xl4 r;
    public static final xl4 s;
    public static final xl4 w;
    public static final xl4 x;
    public static final xl4 y;
    public xd0 a;

    static {
        rb4 rb4Var = new rb4(wd0.class, "AvcConfigurationBox.java");
        rb4Var.e(rb4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        rb4Var.e(rb4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = rb4Var.e(rb4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = rb4Var.e(rb4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = rb4Var.e(rb4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = rb4Var.e(rb4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        rb4Var.e(rb4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = rb4Var.e(rb4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        rb4Var.e(rb4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = rb4Var.e(rb4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        rb4Var.e(rb4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = rb4Var.e(rb4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        rb4Var.e(rb4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        rb4Var.e(rb4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        rb4Var.e(rb4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        rb4Var.e(rb4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        rb4Var.e(rb4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = rb4Var.e(rb4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = rb4Var.e(rb4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        rb4Var.e(rb4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        rb4Var.e(rb4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        rb4Var.e(rb4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = rb4Var.e(rb4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        rb4Var.e(rb4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        rb4Var.e(rb4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        rb4Var.e(rb4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        rb4Var.e(rb4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = rb4Var.e(rb4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = rb4Var.e(rb4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = rb4Var.e(rb4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        int i;
        ?? obj = new Object();
        obj.f = new ArrayList();
        obj.g = new ArrayList();
        obj.h = true;
        obj.i = 1;
        obj.j = 0;
        obj.k = 0;
        obj.l = new ArrayList();
        obj.m = 63;
        obj.n = 7;
        obj.o = 31;
        obj.p = 31;
        obj.q = 31;
        obj.a = g1f.i(byteBuffer);
        obj.b = g1f.a(byteBuffer.get());
        obj.c = g1f.a(byteBuffer.get());
        obj.d = g1f.a(byteBuffer.get());
        qz7 qz7Var = new qz7(byteBuffer, (byte) 1);
        obj.m = qz7Var.a(6);
        obj.e = qz7Var.a(2);
        obj.n = qz7Var.a(3);
        int a = qz7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[g1f.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = g1f.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[g1f.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            qz7 qz7Var2 = new qz7(byteBuffer, (byte) 1);
            obj.o = qz7Var2.a(6);
            obj.i = qz7Var2.a(2);
            obj.p = qz7Var2.a(5);
            obj.j = qz7Var2.a(3);
            obj.q = qz7Var2.a(5);
            obj.k = qz7Var2.a(3);
            long a3 = g1f.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[g1f.f(byteBuffer)];
                byteBuffer.get(bArr3);
                obj.l.add(bArr3);
            }
        } else {
            obj.i = -1;
            obj.j = -1;
            obj.k = -1;
        }
        this.a = obj;
    }

    public final void d(int i) {
        ds1.s(rb4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        ds1.s(rb4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        ds1.s(rb4.c(y, this, this, byteBuffer));
        xd0 xd0Var = this.a;
        h1f.f(xd0Var.a, byteBuffer);
        byteBuffer.put((byte) (xd0Var.b & 255));
        byteBuffer.put((byte) (xd0Var.c & 255));
        byteBuffer.put((byte) (xd0Var.d & 255));
        qz7 qz7Var = new qz7(byteBuffer, (byte) 2);
        qz7Var.c(xd0Var.m, 6);
        qz7Var.c(xd0Var.e, 2);
        qz7Var.c(xd0Var.n, 3);
        qz7Var.c(xd0Var.g.size(), 5);
        ArrayList arrayList = xd0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            h1f.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (xd0Var.g.size() & 255));
        ArrayList arrayList2 = xd0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            h1f.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (xd0Var.h) {
            int i4 = xd0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                qz7 qz7Var2 = new qz7(byteBuffer, (byte) 2);
                qz7Var2.c(xd0Var.o, 6);
                qz7Var2.c(xd0Var.i, 2);
                qz7Var2.c(xd0Var.p, 5);
                qz7Var2.c(xd0Var.j, 3);
                qz7Var2.c(xd0Var.q, 5);
                qz7Var2.c(xd0Var.k, 3);
                ArrayList arrayList3 = xd0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    h1f.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        ds1.s(rb4.b(x, this, this));
        xd0 xd0Var = this.a;
        ArrayList arrayList = xd0Var.f;
        int size = arrayList.size();
        long j = 6;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            j = j + 2 + ((byte[]) obj).length;
        }
        long j2 = j + 1;
        ArrayList arrayList2 = xd0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (xd0Var.h && ((i = xd0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            long j3 = j2 + 4;
            ArrayList arrayList3 = xd0Var.l;
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                j3 = j3 + 2 + ((byte[]) obj3).length;
            }
            return j3;
        }
        return j2;
    }

    public final String toString() {
        zha b2 = rb4.b(E, this, this);
        bl9.a().getClass();
        bl9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
