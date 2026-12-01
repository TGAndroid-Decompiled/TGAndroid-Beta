package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class xc0 extends z1 {
    public static final mi4 E;
    public static final mi4 b;
    public static final mi4 c;
    public static final mi4 d;
    public static final mi4 e;
    public static final mi4 f;
    public static final mi4 h;
    public static final mi4 n;
    public static final mi4 r;
    public static final mi4 s;
    public static final mi4 w;
    public static final mi4 x;
    public static final mi4 y;
    public yc0 a;

    static {
        ba4 ba4Var = new ba4(xc0.class, "AvcConfigurationBox.java");
        ba4Var.e(ba4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ba4Var.e(ba4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = ba4Var.e(ba4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = ba4Var.e(ba4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = ba4Var.e(ba4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = ba4Var.e(ba4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        ba4Var.e(ba4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = ba4Var.e(ba4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        ba4Var.e(ba4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = ba4Var.e(ba4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        ba4Var.e(ba4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = ba4Var.e(ba4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        ba4Var.e(ba4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ba4Var.e(ba4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ba4Var.e(ba4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        ba4Var.e(ba4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        ba4Var.e(ba4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = ba4Var.e(ba4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = ba4Var.e(ba4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        ba4Var.e(ba4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ba4Var.e(ba4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ba4Var.e(ba4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = ba4Var.e(ba4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        ba4Var.e(ba4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ba4Var.e(ba4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ba4Var.e(ba4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ba4Var.e(ba4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = ba4Var.e(ba4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = ba4Var.e(ba4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = ba4Var.e(ba4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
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
        obj.a = wve.i(byteBuffer);
        obj.b = wve.a(byteBuffer.get());
        obj.c = wve.a(byteBuffer.get());
        obj.d = wve.a(byteBuffer.get());
        pv7 pv7Var = new pv7(byteBuffer, (byte) 1);
        obj.m = pv7Var.a(6);
        obj.e = pv7Var.a(2);
        obj.n = pv7Var.a(3);
        int a = pv7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[wve.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = wve.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[wve.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            pv7 pv7Var2 = new pv7(byteBuffer, (byte) 1);
            obj.o = pv7Var2.a(6);
            obj.i = pv7Var2.a(2);
            obj.p = pv7Var2.a(5);
            obj.j = pv7Var2.a(3);
            obj.q = pv7Var2.a(5);
            obj.k = pv7Var2.a(3);
            long a3 = wve.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[wve.f(byteBuffer)];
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
        pp1.r(ba4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        pp1.r(ba4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        pp1.r(ba4.c(y, this, this, byteBuffer));
        yc0 yc0Var = this.a;
        yve.f(yc0Var.a, byteBuffer);
        byteBuffer.put((byte) (yc0Var.b & 255));
        byteBuffer.put((byte) (yc0Var.c & 255));
        byteBuffer.put((byte) (yc0Var.d & 255));
        pv7 pv7Var = new pv7(byteBuffer, (byte) 2);
        pv7Var.c(yc0Var.m, 6);
        pv7Var.c(yc0Var.e, 2);
        pv7Var.c(yc0Var.n, 3);
        pv7Var.c(yc0Var.g.size(), 5);
        ArrayList arrayList = yc0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            yve.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (yc0Var.g.size() & 255));
        ArrayList arrayList2 = yc0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            yve.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (yc0Var.h) {
            int i4 = yc0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                pv7 pv7Var2 = new pv7(byteBuffer, (byte) 2);
                pv7Var2.c(yc0Var.o, 6);
                pv7Var2.c(yc0Var.i, 2);
                pv7Var2.c(yc0Var.p, 5);
                pv7Var2.c(yc0Var.j, 3);
                pv7Var2.c(yc0Var.q, 5);
                pv7Var2.c(yc0Var.k, 3);
                ArrayList arrayList3 = yc0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    yve.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        pp1.r(ba4.b(x, this, this));
        yc0 yc0Var = this.a;
        ArrayList arrayList = yc0Var.f;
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
        ArrayList arrayList2 = yc0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (yc0Var.h && ((i = yc0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            long j3 = j2 + 4;
            ArrayList arrayList3 = yc0Var.l;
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
        d4d b2 = ba4.b(E, this, this);
        ug9.a().getClass();
        ug9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
