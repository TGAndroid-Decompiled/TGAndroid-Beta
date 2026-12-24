package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class wd0 extends z1 {
    public static final gm3 E;
    public static final gm3 b;
    public static final gm3 c;
    public static final gm3 d;
    public static final gm3 e;
    public static final gm3 f;
    public static final gm3 h;
    public static final gm3 n;
    public static final gm3 r;
    public static final gm3 s;
    public static final gm3 w;
    public static final gm3 x;
    public static final gm3 y;
    public xd0 a;

    static {
        pb4 pb4Var = new pb4(wd0.class, "AvcConfigurationBox.java");
        pb4Var.e(pb4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        pb4Var.e(pb4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = pb4Var.e(pb4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = pb4Var.e(pb4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = pb4Var.e(pb4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = pb4Var.e(pb4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        pb4Var.e(pb4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = pb4Var.e(pb4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        pb4Var.e(pb4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = pb4Var.e(pb4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        pb4Var.e(pb4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = pb4Var.e(pb4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        pb4Var.e(pb4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        pb4Var.e(pb4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        pb4Var.e(pb4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        pb4Var.e(pb4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        pb4Var.e(pb4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = pb4Var.e(pb4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = pb4Var.e(pb4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        pb4Var.e(pb4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        pb4Var.e(pb4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        pb4Var.e(pb4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = pb4Var.e(pb4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        pb4Var.e(pb4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        pb4Var.e(pb4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        pb4Var.e(pb4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        pb4Var.e(pb4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = pb4Var.e(pb4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = pb4Var.e(pb4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = pb4Var.e(pb4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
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
        obj.a = p4f.i(byteBuffer);
        obj.b = p4f.a(byteBuffer.get());
        obj.c = p4f.a(byteBuffer.get());
        obj.d = p4f.a(byteBuffer.get());
        g18 g18Var = new g18(byteBuffer, (byte) 1);
        obj.m = g18Var.a(6);
        obj.e = g18Var.a(2);
        obj.n = g18Var.a(3);
        int a = g18Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[p4f.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = p4f.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[p4f.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            g18 g18Var2 = new g18(byteBuffer, (byte) 1);
            obj.o = g18Var2.a(6);
            obj.i = g18Var2.a(2);
            obj.p = g18Var2.a(5);
            obj.j = g18Var2.a(3);
            obj.q = g18Var2.a(5);
            obj.k = g18Var2.a(3);
            long a3 = p4f.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[p4f.f(byteBuffer)];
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
        xr1.s(pb4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        xr1.s(pb4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        xr1.s(pb4.c(y, this, this, byteBuffer));
        xd0 xd0Var = this.a;
        r4f.f(xd0Var.a, byteBuffer);
        byteBuffer.put((byte) (xd0Var.b & 255));
        byteBuffer.put((byte) (xd0Var.c & 255));
        byteBuffer.put((byte) (xd0Var.d & 255));
        g18 g18Var = new g18(byteBuffer, (byte) 2);
        g18Var.c(xd0Var.m, 6);
        g18Var.c(xd0Var.e, 2);
        g18Var.c(xd0Var.n, 3);
        g18Var.c(xd0Var.g.size(), 5);
        ArrayList arrayList = xd0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            r4f.d(bArr.length, byteBuffer);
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
            r4f.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (xd0Var.h) {
            int i4 = xd0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                g18 g18Var2 = new g18(byteBuffer, (byte) 2);
                g18Var2.c(xd0Var.o, 6);
                g18Var2.c(xd0Var.i, 2);
                g18Var2.c(xd0Var.p, 5);
                g18Var2.c(xd0Var.j, 3);
                g18Var2.c(xd0Var.q, 5);
                g18Var2.c(xd0Var.k, 3);
                ArrayList arrayList3 = xd0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    r4f.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        xr1.s(pb4.b(x, this, this));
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
        yja b2 = pb4.b(E, this, this);
        ym9.a().getClass();
        ym9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
